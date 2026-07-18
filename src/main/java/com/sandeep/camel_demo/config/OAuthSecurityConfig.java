package com.sandeep.camel_demo.config;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.convert.converter.Converter;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
import org.springframework.security.web.SecurityFilterChain;


@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class OAuthSecurityConfig {


    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity, SecurityConfiguration securityConfiguration) throws Exception {
        String[] publicUri = securityConfiguration.getIgnoreUri().toArray(new String[0]);
        httpSecurity
            .authorizeHttpRequests(auth-> auth
                .requestMatchers(publicUri).permitAll()
                .anyRequest().authenticated())
            .oauth2ResourceServer(oauth2 -> oauth2
               .jwt(jwt -> jwt.jwtAuthenticationConverter(jwtAuthenticationConverter()))
            //    .jwt(Customizer.withDefaults()))
            //    .csrf(csrf -> csrf.ignoringRequestMatchers(publicUri)
            );
        
        return httpSecurity.build();
    }

    @Bean
    JwtAuthenticationConverter jwtAuthenticationConverter() {
        Converter<Jwt, Collection<GrantedAuthority>> authoritiesConverter = jwt -> {
            List<GrantedAuthority> authorities = new ArrayList<>();

            addClaimAuthorities(jwt, "roles", "ROLE_", authorities);
            addClaimAuthorities(jwt, "scp", "SCOPE_", authorities);

            return authorities;
        };

        JwtAuthenticationConverter jwtAuthenticationConverter = new JwtAuthenticationConverter();
        jwtAuthenticationConverter.setJwtGrantedAuthoritiesConverter(authoritiesConverter);
        return jwtAuthenticationConverter;
    }

    private void addClaimAuthorities(Jwt jwt, String claimName, String authorityPrefix, List<GrantedAuthority> authorities) {
        Object claimValue = jwt.getClaim(claimName);
        if (claimValue == null) {
            return;
        }

        if (claimValue instanceof String stringValue) {
            Arrays.stream(stringValue.split(" "))
                .filter(value -> !value.isBlank())
                .map(value -> new SimpleGrantedAuthority(authorityPrefix + value))
                .forEach(authorities::add);
        } else if (claimValue instanceof Collection<?> collection) {
            collection.stream()
                .filter(String.class::isInstance)
                .map(String.class::cast)
                .map(value -> new SimpleGrantedAuthority(authorityPrefix + value))
                .forEach(authorities::add);
        }
    }

}

// package com.sandeep.camel_demo.config;

// import javax.sql.DataSource;

// import org.springframework.context.annotation.Bean;
// import org.springframework.context.annotation.Configuration;
// import org.springframework.security.config.Customizer;
// import org.springframework.security.config.annotation.web.builders.HttpSecurity;
// import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
// import org.springframework.security.core.authority.mapping.GrantedAuthoritiesMapper;
// import org.springframework.security.core.authority.mapping.SimpleAuthorityMapper;
// import org.springframework.security.core.userdetails.User;
// import org.springframework.security.core.userdetails.UserDetails;
// import org.springframework.security.core.userdetails.UserDetailsService;
// import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
// import org.springframework.security.crypto.password.NoOpPasswordEncoder;
// import org.springframework.security.crypto.password.PasswordEncoder;
// import org.springframework.security.provisioning.InMemoryUserDetailsManager;
// import org.springframework.security.provisioning.JdbcUserDetailsManager;
// import org.springframework.security.web.SecurityFilterChain;

// @Configuration
// @EnableWebSecurity
// public class WebSecurityConfig {

//     @Bean
//     public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
//         http
//         .authorizeHttpRequests((requests) -> requests
//             // .requestMatchers("/home/**").permitAll()
//             .requestMatchers("/","/index").permitAll()
//             .requestMatchers("/customers").hasRole("USER")
//             .requestMatchers("/admin").hasRole("ADMIN")
//             .anyRequest().authenticated()
//         )
//         //.httpBasic(Customizer.withDefaults()
//         .formLogin(Customizer.withDefaults()
//         );
//         return http.build();
//     }

//     // @Bean
//     // public GrantedAuthoritiesMapper authoritiesMapper(){
//     //     SimpleAuthorityMapper authorityMapper = new SimpleAuthorityMapper();
//     //     authorityMapper.setConvertToUpperCase(true);
//     //     return authoritiesMapper();
//     // }

//     /**
    
//     //In memory authentication
//     @Bean
//     public UserDetailsService userDetailsService() {
//         UserDetails user = User.withDefaultPasswordEncoder()
//             .username("user")
//             .password("password")
//             .roles("USER")
//             .build();
//         return new InMemoryUserDetailsManager(user);
//     }
//     **/

//     @Bean
//     public UserDetailsService userDetailsService(DataSource dataSource){
//         return new JdbcUserDetailsManager(dataSource);
//     }

//     @Bean
//     public static PasswordEncoder getPasswordEncoder(){
//         return new BCryptPasswordEncoder();
//     }



    

// }

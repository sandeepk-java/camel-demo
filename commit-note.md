# main -> feature/security
1. Added Maven dependency to enable spring security
```code
    <dependency>
		<groupId>org.springframework.boot</groupId>
		<artifactId>spring-boot-starter-security</artifactId>
	</dependency>
	<dependency>
		<groupId>org.springframework.security</groupId>
		<artifactId>spring-security-test</artifactId>
		<scope>test</scope>
	</dependency>
```
2. Added WebSecurityConfig to demonstrate InMemory Authentication
 Refer WebSecurityConfig
3. Added SecuredHomeController.java, to demonstrate secured endpoint.
4. Added @EnableWebSecurity in CamelDemoApplication. But at this point it seems optional

# feature/security -> oauth-client-integration
## jdbcAuthentication
  1. Add Maven dependency for Bcrypt to hash the password
    ```code
    <dependency>
    		<groupId>org.springframework.security</groupId>
    		<artifactId>spring-security-crypto</artifactId>
		</dependency>
    ```
  2. Update WebSecurityConfig to use jdbcDataSource
  ```
  @Bean
    public UserDetailsService userDetailsService(DataSource dataSource){
        return new JdbcUserDetailsManager(dataSource);
    }

    @Bean
    public static PasswordEncoder getPasswordEncoder(){
        return new BCryptPasswordEncoder();
    }

  ```
## OAuth2.0 (GitHub, Azure): Generally OAuth Client is used for having the option like login with Button on the UI. And the credential in strored in session
1. Add Maven dependency for spring-oauth client
```code
	<dependency>
		<groupId>org.springframework.boot</groupId>
		<artifactId>spring-boot-starter-oauth2-client</artifactId>
	</dependency>

```
2. Register a new oauth App
	1.  GitHub:https://github.com/settings/applications/new
		Generate client-id, client-secret and redirect url
	2. Azure App Reistration:
	
		Generate client-id,client-secret and redirect url
3. Add oauth-client-properties
```
security:
    oauth2:
      client:
        registration:
          github:
            client-id: ${GITHUB.CLIENT_ID}
            client-secret: ${GITHUB.CLIENT_SECRET}
		  azure:
            client-id: ${AZURE.CLIENT_ID}
            client-secret: ${AZURE.CLIENT_SECRET}
            authorization-grant-type: authorization_code
            redirect-uri: "{baseUrl}/login/oauth2/code/{registrationId}"
            scope: 
              - openid
              - profile
              - email
              - offline_access
        provider:
          azure:
            issuer-uri: https://login.microsoftonline.com/${AZURE.TENANT_ID}/v2.0
```
4. OAuth2 Client gets configured automatically opens the dependency is added in classpath and properties are configured.
5. You need to comment the WebSecurityConfig in order to run it.

# feature/security -> feature/oauth-resource-server
1. Updated POM.XML
    Added oauth-resource-server dependency and removed oauth-client
2. OAuthSecurityConfig
    1. This is not required
    2. But If you need to skip authentication for any pattern you need to add it. Also You can configure your jet claims here.
3. SecurityConfiguration
  Just a configuration properties file to read ignore-uri path
4. GlobalExceptionHandler
  ErrorHandler File
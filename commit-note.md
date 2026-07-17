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
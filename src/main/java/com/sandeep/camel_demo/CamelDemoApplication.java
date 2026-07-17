package com.sandeep.camel_demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;

@SpringBootApplication
@EnableWebSecurity
public class CamelDemoApplication {

	public static void main(String[] args) {

		SpringApplication.run(CamelDemoApplication.class, args);
	}

}

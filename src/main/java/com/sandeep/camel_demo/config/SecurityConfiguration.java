package com.sandeep.camel_demo.config;

import java.util.List;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import lombok.Data;

@Configuration
@ConfigurationProperties(prefix = "app.security")
@Data
public class SecurityConfiguration {

    private List<String> ignoreUri;
    
}

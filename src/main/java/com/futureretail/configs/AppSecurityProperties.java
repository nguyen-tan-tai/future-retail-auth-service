package com.futureretail.configs;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties(prefix = "app.security")
@Data
public class AppSecurityProperties {
    private String issuer = "http://localhost:18081";
    private String keyPath = "classpath:keys/public.pem";
    private String privateKeyPath = "classpath:keys/private.pem";
}

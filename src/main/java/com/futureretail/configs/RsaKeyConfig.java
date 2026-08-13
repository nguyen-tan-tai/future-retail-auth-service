package com.futureretail.configs;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RsaKeyConfig {

    @Value("${app.security.key-path:classpath:keys/public.pem}")
    private String publicKeyPath;

    @Bean
    PublicKey rsaPublicKey() throws Exception {
        String keyContent = loadPemFile(publicKeyPath);
        keyContent = keyContent
                .replace("-----BEGIN PUBLIC KEY-----", "")
                .replace("-----END PUBLIC KEY-----", "")
                .replaceAll("\\s", "");
        byte[] decodedKey = Base64.getDecoder().decode(keyContent);
        X509EncodedKeySpec spec = new X509EncodedKeySpec(decodedKey);
        KeyFactory factory = KeyFactory.getInstance("RSA");
        return factory.generatePublic(spec);
    }

    private String loadPemFile(String path) throws IOException {
        if (path.startsWith("classpath:")) {
            String resourcePath = path.replace("classpath:", "");
            return new String(this.getClass().getClassLoader().getResourceAsStream(resourcePath).readAllBytes());
        } else {
            return new String(Files.readAllBytes(Paths.get(path)));
        }
    }
}

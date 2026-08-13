package com.futureretail.configs;

import com.auth0.jwt.algorithms.Algorithm;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.security.KeyFactory;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.PKCS8EncodedKeySpec;
import java.util.Base64;

@Configuration
public class JwtConfig {

    @Value("${app.security.private-key-path:classpath:keys/private.pem}")
    private String privateKeyPath;

    @Bean
    Algorithm jwtAlgorithm(PublicKey rsaPublicKey) throws Exception {
        PrivateKey privateKey = loadPrivateKey();
        return Algorithm.RSA256(
                (java.security.interfaces.RSAPublicKey) rsaPublicKey,
                (java.security.interfaces.RSAPrivateKey) privateKey
        );
    }

    private PrivateKey loadPrivateKey() throws Exception {
        String keyContent = loadPemFile(privateKeyPath);

        // Remove PEM headers and whitespace
        keyContent = keyContent
                .replace("-----BEGIN RSA PRIVATE KEY-----", "")
                .replace("-----BEGIN PRIVATE KEY-----", "")
                .replace("-----END RSA PRIVATE KEY-----", "")
                .replace("-----END PRIVATE KEY-----", "")
                .replaceAll("\\s", "");

        // Decode base64
        byte[] decodedKey = Base64.getDecoder().decode(keyContent);

        // Try PKCS8 format first
        try {
            PKCS8EncodedKeySpec spec = new PKCS8EncodedKeySpec(decodedKey);
            KeyFactory factory = KeyFactory.getInstance("RSA");
            return factory.generatePrivate(spec);
        } catch (Exception e) {
            // If PKCS8 fails, convert from PKCS1
            throw new RuntimeException("Failed to load private key", e);
        }
    }

    private String loadPemFile(String path) throws IOException {
        if (path.startsWith("classpath:")) {
            String resourcePath = path.replace("classpath:", "");
            return new String(
                    this.getClass().getClassLoader()
                            .getResourceAsStream(resourcePath)
                            .readAllBytes()
            );
        } else {
            return new String(Files.readAllBytes(Paths.get(path)));
        }
    }
}

package com.futureretail.configs;

import org.springframework.security.crypto.argon2.Argon2PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class PasswordEncoder {

    private final Argon2PasswordEncoder encoder;

    public PasswordEncoder() {
        this.encoder = Argon2PasswordEncoder.defaultsForSpringSecurity_v5_8();
    }

    public String encode(String rawPassword) {
        return encoder.encode(rawPassword);
    }

    public boolean compare(String rawPassword, String encodedPassword) {
        return encoder.matches(rawPassword, encodedPassword);
    }
}

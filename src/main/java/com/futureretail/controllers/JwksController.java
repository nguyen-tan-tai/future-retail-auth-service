package com.futureretail.controllers;

import com.nimbusds.jose.JWSAlgorithm;
import com.nimbusds.jose.jwk.JWKSet;
import com.nimbusds.jose.jwk.KeyUse;
import com.nimbusds.jose.jwk.RSAKey;
import java.security.PublicKey;
import java.security.interfaces.RSAPublicKey;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * JWKS (JSON Web Key Set) endpoint for other microservices to verify JWT tokens. Exposes public key in standard JWKS format (RFC 7517).
 */
@RestController
@RequestMapping("/oauth2")
public class JwksController {

    private final PublicKey publicKey;
    private final Map<String, Object> jwksCache;

    public JwksController(PublicKey publicKey) {
        this.publicKey = publicKey;
        this.jwksCache = buildJwks();
    }

    /**
     * GET /oauth2/jwks Returns public key in JWKS format for JWT verification
     */
    @GetMapping("/jwks")
    public Map<String, Object> getJwks() {
        return jwksCache;
    }

    /**
     * Build JWKSet from public key
     */
    private Map<String, Object> buildJwks() {
        RSAPublicKey rsaPublicKey = (RSAPublicKey) publicKey;

        RSAKey rsaKey = new RSAKey.Builder(rsaPublicKey)
                .keyUse(KeyUse.SIGNATURE)
                .algorithm(JWSAlgorithm.RS256)
                .keyID("future-retail-auth-key-1")
                .build();

        JWKSet jwkSet = new JWKSet(rsaKey);
        return jwkSet.toJSONObject();
    }
}

package com.futureretail.controllers;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.interfaces.DecodedJWT;
import com.auth0.jwt.interfaces.JWTVerifier;
import com.futureretail.configs.AppSecurityProperties;
import com.futureretail.configs.PasswordEncoder;
import com.futureretail.dto.event.LoginEvent;
import com.futureretail.exceptions.AuthenticationException;
import com.futureretail.exceptions.InvalidTokenException;
import com.futureretail.exceptions.UserNotActiveException;
import com.futureretail.models.entites.User;
import com.futureretail.models.repositories.UserRepository;
import com.futureretail.producers.LoginEventProducer;
import java.time.Duration;
import java.time.Instant;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private final PasswordEncoder passwordEncoder;
    private final Algorithm jwtAlgorithm;
    private final JWTVerifier verifier;
    private final LoginEventProducer loginEventProducer;
    private final UserRepository userRepository;
    private final AppSecurityProperties appSecurityProperties;

    public record TokenPair(String accessToken, String refreshToken) {
    }

    public AuthService(PasswordEncoder passwordEncoder, Algorithm jwtAlgorithm, LoginEventProducer loginEventProducer, UserRepository userRepository, AppSecurityProperties appSecurityProperties) {
        this.passwordEncoder = passwordEncoder;
        this.jwtAlgorithm = jwtAlgorithm;
        this.verifier = JWT.require(jwtAlgorithm).build();
        this.loginEventProducer = loginEventProducer;
        this.userRepository = userRepository;
        this.appSecurityProperties = appSecurityProperties;
    }

    /**
     * Authenticates user with username/password and logs login event
     */
    public User authenticate(String username, String password, String ip, String userAgent) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new AuthenticationException("Invalid username or password"));

        if (!passwordEncoder.compare(password, user.getPassword())) {
            throw new AuthenticationException("Invalid username or password");
        }

        if (user.getStatus() != User.USER_STATUS.ACTIVE) {
            throw new UserNotActiveException("User account is not active");
        }

        loginEventProducer.send(new LoginEvent(user.getId(), user.getUsername(), ip, userAgent));
        return user;
    }

    /**
     * Generates access token valid for 1 hour with user roles
     */
    public String generateAccessToken(User user) {
        Instant issueAt = Instant.now();
        String roles = user.getRoles().stream()
                .map(role -> role.getName())
                .collect(Collectors.joining(","));

        return JWT.create()
                .withIssuer(appSecurityProperties.getIssuer())
                .withSubject(user.getId().toString())
                .withClaim("username", user.getUsername())
                .withClaim("roles", roles)
                .withIssuedAt(issueAt)
                .withExpiresAt(issueAt.plus(Duration.ofHours(1)))
                .sign(jwtAlgorithm);
    }

    /**
     * Generates refresh token valid for 7 days
     */
    public String generateRefreshToken(User user) {
        Instant issueAt = Instant.now();
        return JWT.create()
                .withIssuer(appSecurityProperties.getIssuer())
                .withSubject(user.getId().toString())
                .withClaim("username", user.getUsername())
                .withIssuedAt(issueAt)
                .withExpiresAt(issueAt.plus(Duration.ofDays(7)))
                .sign(jwtAlgorithm);
    }

    /**
     * Returns both access and refresh tokens
     */
    public TokenPair generateToken(User user) {
        String accessToken = generateAccessToken(user);
        String refreshToken = generateRefreshToken(user);
        return new TokenPair(accessToken, refreshToken);
    }

    /**
     * Validates token signature and expiration
     */
    public boolean isTokenValid(String token) {
        try {
            verifier.verify(token);
            return true;
        } catch (Exception ex) {
            return false;
        }
    }

    /**
     * Extracts user ID from token subject
     */
    public String getUserIdFromToken(String token) {
        DecodedJWT jwt = verifier.verify(token);
        return jwt.getSubject();
    }

    /**
     * Issues new access token from valid refresh token
     */
    public String refreshAccessToken(String refreshToken) {
        if (!isTokenValid(refreshToken)) {
            throw new InvalidTokenException("Invalid or expired refresh token");
        }
        String userId = getUserIdFromToken(refreshToken);
        User user = userRepository.findById(Long.parseLong(userId))
                .orElseThrow(() -> new AuthenticationException("User not found"));
        if (user.getStatus() != User.USER_STATUS.ACTIVE) {
            throw new UserNotActiveException("User account is not active");
        }
        return generateAccessToken(user);
    }
}

package com.futureretail.controllers;

import com.futureretail.controllers.AuthService.TokenPair;
import com.futureretail.dto.LoginRequest;
import com.futureretail.models.entites.User;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    /**
     * Login endpoint - authenticates user and returns access/refresh tokens Throws AuthenticationException or UserNotActiveException handled globally
     */
    @PostMapping("/login")
    public ResponseEntity<TokenPair> login(@RequestBody LoginRequest loginRequest,
            @RequestHeader("User-Agent") String userAgent, HttpServletRequest request) {
        log.info("Login attempt for user: {} from IP: {} with User-Agent: {}", loginRequest.getUsername(), request.getRemoteAddr(), userAgent);
        User user = authService.authenticate(
                loginRequest.getUsername(),
                loginRequest.getPassword(),
                request.getRemoteAddr(),
                userAgent);
        return ResponseEntity.ok(authService.generateToken(user));
    }

    /**
     * Refresh token endpoint - issues new access token from refresh token Throws InvalidTokenException handled globally
     */
    @PostMapping("/refresh")
    public ResponseEntity<Object> refresh(@RequestBody RefreshTokenRequest request) {
        String newAccessToken = authService.refreshAccessToken(request.refreshToken());
        return ResponseEntity.ok(new AccessTokenResponse(newAccessToken));
    }

    public record AccessTokenResponse(String accessToken) {
    }
}

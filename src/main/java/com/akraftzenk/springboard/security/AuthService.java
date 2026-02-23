package com.akraftzenk.springboard.security;

import com.akraftzenk.springboard.dto.request.LoginRequest;
import com.akraftzenk.springboard.dto.response.LoginResponse;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;

import javax.crypto.SecretKey;
import java.time.Instant;
import java.util.Date;

public class AuthService {
    private final UserService userService;
    private final JwtService jwtService;

    public AuthService(JwtService jwtService, UserService userService) {
        this.jwtService = jwtService;
        this.userService = userService;
    }

    // Attempts to login given (a password) and (either a username or email)
    public ResponseEntity<LoginResponse> login(LoginRequest request) {
        String username = request.getUsername();

        if (username == null) {
            String email = request.getEmail();
            if (email == null) {
                throw new BadCredentialsException("An email or password is required to login.");
            }

            // get username from email
            username = userService.getUsernameFromEmail(email);
        }

        String token = jwtService.generateToken(username);

        return ResponseEntity.ok(new LoginResponse(token));
    }
}

package com.akraftzenk.springboard.controller;

import com.akraftzenk.springboard.dto.request.LoginRequest;
import com.akraftzenk.springboard.dto.response.LoginResponse;
import com.akraftzenk.springboard.security.AuthService;
import com.akraftzenk.springboard.security.JwtService;
import com.akraftzenk.springboard.service.BoardService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping("/login")
public class AuthController {
    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping
    public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest request) {
        return authService.login(request);
    }
}

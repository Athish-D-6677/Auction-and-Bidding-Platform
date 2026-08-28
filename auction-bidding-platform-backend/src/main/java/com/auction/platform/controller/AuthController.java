package com.auction.platform.controller;

import com.auction.platform.dto.AuthDTOs;
import com.auction.platform.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
@Tag(name = "Authentication", description = "User registration & JWT login APIs")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    @Operation(summary = "Register a new user account")
    public ResponseEntity<AuthDTOs.JwtAuthResponse> register(@Valid @RequestBody AuthDTOs.RegisterRequest request) {
        AuthDTOs.JwtAuthResponse response = authService.register(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PostMapping("/login")
    @Operation(summary = "Authenticate user and get JWT access token")
    public ResponseEntity<AuthDTOs.JwtAuthResponse> login(@Valid @RequestBody AuthDTOs.LoginRequest request) {
        AuthDTOs.JwtAuthResponse response = authService.login(request);
        return ResponseEntity.ok(response);
    }
}

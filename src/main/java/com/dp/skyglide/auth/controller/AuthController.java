package com.dp.skyglide.auth.controller;

import com.dp.skyglide.auth.dto.AuthResponse;
import com.dp.skyglide.auth.dto.LoginRequest;
import com.dp.skyglide.auth.dto.RegisterRequest;
import com.dp.skyglide.auth.service.AuthService;
import com.dp.skyglide.user.model.User;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest request) {
        return ResponseEntity.ok(authService.login(request));
    }

    @PostMapping("/register")
    public ResponseEntity<User> register(@Valid @RequestBody RegisterRequest request) {
        return ResponseEntity.ok(authService.register(request));
    }
}
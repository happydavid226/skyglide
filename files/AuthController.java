package com.dp.skyglide.auth.controller;

import com.dp.skyglide.auth.dto.AuthResponse;
import com.dp.skyglide.auth.dto.LoginRequest;
import com.dp.skyglide.auth.service.AuthService;
import org.springframework.web.bind.annotation.*;

/**
 * Authentication endpoints.
 */
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    /**
     * Login endpoint
     */
    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginRequest request) {
        return authService.login(request);
    }
}
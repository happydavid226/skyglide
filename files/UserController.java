package com.dp.skyglide.user.controller;

import com.dp.skyglide.user.model.User;
import com.dp.skyglide.user.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

/**
 * REST API for user operations.
 */
@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    /**
     * Register new user
     */
    @PostMapping("/register")
    public User register(@RequestBody User user) {
        System.out.println("\n>>> Controller reached <<< ");
        return userService.registerUser(user);
    }

    /**
     * Get all users
     */
    @GetMapping
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

    /**
     * Find user by email
     */
    @GetMapping("/email")
    public Optional<User> getByEmail(@RequestParam String email) {
        return userService.findByEmail(email);
    }
}
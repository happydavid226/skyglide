package com.dp.skyglide.user.service;

import com.dp.skyglide.user.model.User;
import com.dp.skyglide.user.repository.UserRepository;

import java.util.List;
import java.util.Optional;

/**
 * Handles business logic for users.
 */
public class UserService {
        private final UserRepository userRepository;
        public UserService(UserRepository userRepository) {
            this.userRepository = userRepository;
        }
    /**
     * Register a new user
     */
    public User registerUser(User user){
        return userRepository.save(user);
    }
    /**
     * find user by email
     */
    public Optional<User> findByEmail(String email){
        return userRepository.findByEmail(email);
    }
    /**
     * Get all users
     */
    public List<User> getAllUsers(){
        return userRepository.findAll();
    }
}

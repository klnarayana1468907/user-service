package com.company.ecommerce.user.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import com.company.ecommerce.user.dto.UserAuthResponse;
import com.company.ecommerce.user.dto.UserRequest;
import com.company.ecommerce.user.dto.UserResponse;
import com.company.ecommerce.user.entity.User;
import com.company.ecommerce.user.service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/internal/users")
public class UserController {

    private final UserService userService;

    // Constructor injection
    public UserController(UserService userService) {
        this.userService = userService;
    }

    // Register User
    @PostMapping
    public ResponseEntity<UserResponse> registerUser(
            @Valid @RequestBody UserRequest request) {

        UserResponse response = userService.registerUser(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    // Get User by ID
    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> getUserById(@PathVariable Long id) {
        UserResponse response = userService.getUserById(id);
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/by-email")
    public UserAuthResponse getUserByEmail(
            @RequestParam String email) {

        User user = userService.getUserByEmail(email)
                .orElseThrow(() -> new ResponseStatusException( HttpStatus.NOT_FOUND,
                        "User not found"));

            UserAuthResponse response = new UserAuthResponse();
            response.setId(user.getId());
            response.setEmail(user.getEmail());
            response.setPassword(user.getPassword()); // ✅ BCrypt hash
            response.setRole(user.getRole());

            return response;
    }
}

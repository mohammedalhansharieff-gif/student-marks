package com.college.marks.controller;

import com.college.marks.dto.AuthResponse;
import com.college.marks.dto.LoginRequest;
import com.college.marks.model.User;
import com.college.marks.repository.UserRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Optional;

/**
 * Admin login API:  POST /api/auth/login  { "username": "admin", "password": "admin123" }
 */
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserRepository userRepository;

    public AuthController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody LoginRequest request) {
        Optional<User> userOpt = userRepository.findByUsername(request.getUsername());
        if (userOpt.isEmpty() || !userOpt.get().getPassword().equals(request.getPassword())) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("message", "Invalid username or password"));
        }
        User user = userOpt.get();
        // Demo token. In production use Spring Security + JWT here.
        AuthResponse response = new AuthResponse("demo-token-" + user.getId(),
                user.getUsername(), user.getRole(), "Login successful");
        return ResponseEntity.ok(response);
    }
}

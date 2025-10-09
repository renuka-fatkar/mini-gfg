package com.minigfg.auth.auth_service.controller;

import com.minigfg.auth.auth_service.dto.AuthResponse;
import com.minigfg.auth.auth_service.dto.LoginRequest;
import com.minigfg.auth.auth_service.dto.RegisterRequest;
import com.minigfg.auth.auth_service.dto.UserDTO;
import com.minigfg.auth.auth_service.model.User;
import com.minigfg.auth.auth_service.services.UserService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody RegisterRequest request) {
        String result = userService.registerUser(request.getEmail(), request.getFullName(), request.getPassword());
        if ("Email already exists".equals(result)) {
            return ResponseEntity.badRequest().body(result);
        }
        return ResponseEntity.ok(result);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        AuthResponse authResponse = userService.loginUserAndReturnToken(request.getEmail(), request.getPassword());
        if (authResponse == null) {
            return ResponseEntity.status(401).body("Invalid credentials");
        }
        return ResponseEntity.ok(authResponse);
    }
    
    @GetMapping("/me")
    public ResponseEntity<?> getCurrentUser(@RequestHeader("Authorization") String authHeader) {
        try {
            String token = authHeader.substring(7); // remove Bearer prefix
            UserDTO user = userService.getCurrentUser(token);
            return ResponseEntity.ok(user);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Invalid or expired token");
        }
    }

    @GetMapping("/hello")
    public String hello() {
        return "Auth Service is running!";
    }
}

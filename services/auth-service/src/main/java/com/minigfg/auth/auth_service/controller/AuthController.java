package com.minigfg.auth.auth_service.controller;

import com.minigfg.auth.auth_service.services.UserService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public String register(@RequestParam String email,
                           @RequestParam String fullName,
                           @RequestParam String password) {
        return userService.registerUser(email, fullName, password);
    }

    @PostMapping("/login")
    public String login(@RequestParam String email,
                        @RequestParam String password) {
        return userService.loginUser(email, password);
    }

    @GetMapping("/hello")
    public String hello() {
        return "Auth Service is running!";
    }
}

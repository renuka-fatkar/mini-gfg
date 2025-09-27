package com.minigfg.auth.auth_service.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

	@GetMapping("/hello")
	public String hello() {
		return "Auth Service is running";
	}
}

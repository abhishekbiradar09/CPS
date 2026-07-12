package com.traincote.claimprocessingsystem.controller;

import com.traincote.claimprocessingsystem.dto.LoginRequest;
import com.traincote.claimprocessingsystem.dto.RegisterRequest;
import com.traincote.claimprocessingsystem.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@CrossOrigin("*")
public class AuthController {

    @Autowired
    private AuthService authService;

    @GetMapping("/login")
    public String loginInfo() {
        return "Use POST /auth/login with JSON: {\"email\":\"...\",\"password\":\"...\"}";
    }

    @PostMapping("/register")
    public String register(@RequestBody RegisterRequest request) {
        return authService.register(request);
    }

    @PostMapping("/login")
    public String login(@RequestBody LoginRequest request) {
        return authService.login(request);
    }
}

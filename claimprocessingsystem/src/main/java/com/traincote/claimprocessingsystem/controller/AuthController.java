package com.traincote.claimprocessingsystem.controller;

import com.traincote.claimprocessingsystem.dto.CurrentUserResponse;
import com.traincote.claimprocessingsystem.dto.LoginRequest;
import com.traincote.claimprocessingsystem.dto.RegisterRequest;
import com.traincote.claimprocessingsystem.entity.User;
import com.traincote.claimprocessingsystem.repo.UserRepository;
import com.traincote.claimprocessingsystem.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@CrossOrigin("*")
public class AuthController {

    @Autowired
    private AuthService authService;

    @Autowired
    private UserRepository userRepository;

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

    @GetMapping("/currentuser")
    public CurrentUserResponse currentUser(Authentication authentication) {
        String email = authentication.getName();
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        return new CurrentUserResponse(user.getId(), user.getName(), user.getEmail(), user.getRole().name());
    }
}

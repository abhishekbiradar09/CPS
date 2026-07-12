package com.traincote.claimprocessingsystem.service.implementation;


import com.traincote.claimprocessingsystem.dto.LoginRequest;
import com.traincote.claimprocessingsystem.dto.RegisterRequest;
import com.traincote.claimprocessingsystem.entity.User;
import com.traincote.claimprocessingsystem.repo.UserRepository;
import com.traincote.claimprocessingsystem.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public String register(RegisterRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            return "Email already exists";
        }

        User user = new User();

        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(request.getRole());

        userRepository.save(user);

        return "Registration Successful";
    }

    @Override
    public String login(LoginRequest request) {

        User user = userRepository.findByEmail(request.getEmail())
                .orElse(null);

        if (user == null) {
            return "User not found";
        }

        if (passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            return user.getRole().name();
        }

        return "Invalid Password";
    }
}
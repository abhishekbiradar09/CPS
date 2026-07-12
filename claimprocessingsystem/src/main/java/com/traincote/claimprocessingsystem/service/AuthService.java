package com.traincote.claimprocessingsystem.service;

import com.traincote.claimprocessingsystem.dto.LoginRequest;
import com.traincote.claimprocessingsystem.dto.RegisterRequest;

public interface AuthService {

    String register(RegisterRequest request);

    String login(LoginRequest request);

}

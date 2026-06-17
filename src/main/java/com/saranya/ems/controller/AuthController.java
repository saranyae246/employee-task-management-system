package com.saranya.ems.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.saranya.ems.dto.LoginRequest;
import com.saranya.ems.security.JwtUtil;
import com.saranya.ems.service.AuthService;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthService authService;
    
    @PostMapping("/register")
    public String register(@RequestBody LoginRequest request) {
        return authService.register(
                request.getUsername(),
                request.getPassword()
        );
    }
    
    @PostMapping("/login")
    public String login(@RequestBody LoginRequest request) {

        return authService.login(
                request.getUsername(),
                request.getPassword()
        );
    }
}
package com.saranya.ems.service.impl;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.saranya.ems.entity.Role;
import com.saranya.ems.entity.User;
import com.saranya.ems.repository.RoleRepository;
import com.saranya.ems.repository.UserRepository;
import com.saranya.ems.security.JwtUtil;
import com.saranya.ems.service.AuthService;

@Service
public class AuthServiceImpl implements AuthService {

    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private RoleRepository roleRepository;
    
    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // ✅ REGISTER
    @Override
    public String register(String username, String password) {

        // check if user already exists
        if (userRepository.findByUsername(username).isPresent()) {
            throw new RuntimeException("User already exists");
        }

        User user = new User();
        user.setUsername(username);

        // 🔐 ENCRYPT PASSWORD
        user.setPassword(passwordEncoder.encode(password));

        Role role = roleRepository.findById(2L)
                .orElseThrow(() -> new RuntimeException("Role not found"));

        user.setRole(role);


        userRepository.save(user);

        return "User registered successfully";
    }

    // ✅ LOGIN
    @Override
    public String login(String username, String password) {

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // 🔐 MATCH ENCRYPTED PASSWORD
        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new RuntimeException("Invalid password");
        }

        return jwtUtil.generateToken(user.getUsername());
    }
}
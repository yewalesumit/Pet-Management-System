package com.rushikesh.petproject.service;

import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.rushikesh.petproject.dto.LoginRequest;
import com.rushikesh.petproject.dto.RegisterRequest;
import com.rushikesh.petproject.entity.Role;
import com.rushikesh.petproject.entity.User;
import com.rushikesh.petproject.repository.UserRepository;
import com.rushikesh.petproject.security.JwtUtil;

@Service
public class UserService {

    @Autowired private UserRepository userRepository;
    @Autowired private PasswordEncoder passwordEncoder;
    @Autowired private JwtUtil jwtUtil;
    @Autowired private CustomUserDetailsService userDetailsService; // ADD THIS

    public String register(RegisterRequest request) {

        if (userRepository.findByUsername(request.username).isPresent()) {
            return "Username already exists";
        }

        User user = new User();
        user.setUsername(request.username);
        user.setEmail(request.email);
        user.setPassword(passwordEncoder.encode(request.password));

        if (request.getRoles() == null || request.getRoles().isEmpty()) {
            user.setRoles(Set.of(Role.ROLE_USER));  // default role
        } else {
            user.setRoles(request.getRoles());
        }

        userRepository.save(user);
        return "User registered successfully";
    }

    public String login(LoginRequest request) {

        User user = userRepository.findByUsername(request.username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }

        // Load full UserDetails (with roles)
        UserDetails userDetails = userDetailsService.loadUserByUsername(user.getUsername());

        // Generate token with roles
        return jwtUtil.generateToken(userDetails);
    }
}

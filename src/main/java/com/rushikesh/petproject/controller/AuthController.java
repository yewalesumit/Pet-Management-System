package com.rushikesh.petproject.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rushikesh.petproject.dto.LoginRequest;
import com.rushikesh.petproject.dto.RegisterRequest;
import com.rushikesh.petproject.service.UserService;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api")
public class AuthController {

	@Autowired
    private UserService userService;

    @PostMapping("/register")
    public String register(@RequestBody RegisterRequest request) {
        return userService.register(request);
    }

    @PostMapping("/login")
    public String login(@RequestBody LoginRequest request) {
        return userService.login(request);
    }
    
    @GetMapping("/admin")
    public String helloAdmin() {
    	return "Hello Admin..";
    }
    
    @GetMapping("/user")
    public String helloUser() {
    	return "Hello User..";
    }
}

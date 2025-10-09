package com.recat.controller;

import com.recat.dto.AuthRequest;
import com.recat.dto.AuthResponse;
import com.recat.dto.SignupRequest;
import com.recat.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/signup")
    public String signup(@RequestBody SignupRequest request) {
        return authService.registerUser(request);
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody AuthRequest request) {
        String token = authService.authenticateUser(request);
        return new AuthResponse(token);
    }
}

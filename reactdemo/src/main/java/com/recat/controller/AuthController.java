package com.recat.controller;

import com.recat.dto.AuthRequest;
import com.recat.dto.SignupRequest;
import com.recat.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/signup")
    public ResponseEntity<String> signup(@RequestBody SignupRequest request) {
        return ResponseEntity.ok(authService.registerUser(request));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AuthRequest request) {
        //  return the token
        String token = authService.authenticateUser(request);
        // Wrap token in JSON response in below
        return ResponseEntity.ok().body("{\"token\":\"" + token + "\"}");
    }
}

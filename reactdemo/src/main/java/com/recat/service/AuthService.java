package com.recat.service;


import com.recat.dto.AuthRequest;
import com.recat.dto.SignupRequest;
import com.recat.model.Role;
import com.recat.model.User;
import com.recat.repository.RoleRepository;
import com.recat.repository.UserRepository;
import com.recat.security.jwt.JwtProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
public class AuthService {

    @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
    private UserRepository userRepo;
    @Autowired
    private RoleRepository roleRepo;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private JwtProvider jwtProvider;

    public String registerUser(SignupRequest request) {
        if (userRepo.findByUsername(request.getUsername()).isPresent()) {
            return "User already exists!";
        }

        Role role = roleRepo.findByName("ROLE_" + request.getRole().toUpperCase())
                .orElseThrow(() -> new RuntimeException("Role not found"));

        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRoles(Set.of(role));

        userRepo.save(user);
        return "User registered successfully!";
    }

    public String authenticateUser(AuthRequest request) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
        );
        return jwtProvider.generateToken(authentication);
    }
}



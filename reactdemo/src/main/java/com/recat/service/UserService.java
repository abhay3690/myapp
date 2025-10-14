package com.recat.service;

import com.recat.model.Role;
import com.recat.model.User;
import com.recat.repository.RoleRepository;
import com.recat.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public User saveUser(User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return userRepository.save(user);
    }

    public Optional<User> findByUsername(String username) {
        return userRepository.findByUsername(username);
    }

    public boolean existsByUsername(String username) {
        return userRepository.existsByUsername(username);
    }

    public User createWithRoles(String username, String rawPassword, List<String> roleNames) {
        User user = new User();
        user.setUsername(username);
        user.setPassword(rawPassword);
        Set<Role> roles = new HashSet<>();
        for (String rn : roleNames) {
            roleRepository.findByName(rn).ifPresent(roles::add);
        }
        user.setRoles(roles);
        return saveUser(user);
    }
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
    public void deleteUserById(Long id) {
        if (userRepository.existsById(id)) {
            userRepository.deleteById(id);
        } else {
            throw new RuntimeException("User not found with ID: " + id);
        }
    }
}


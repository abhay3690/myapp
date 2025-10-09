package com.recat.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {
    @GetMapping("/profile")
    public String userData() {
        return "User Profile Accessed!";
    }
}

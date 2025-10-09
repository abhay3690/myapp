package com.recat.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin")
public class AdminController {
    @GetMapping("/dashboard")
    public String adminData() {
        return "Admin Dashboard Accessed!";
    }
}

package com.proaim.controller;

import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/test")
public class TestController {
    
    @GetMapping("/public")
    public String publicAccess() {
        return "Public Content.";
    }
    
    @GetMapping("/user")
    public String userAccess() {
        return "User Content.";
    }
    
    @GetMapping("/admin")
    public String adminAccess() {
        return "Admin Content.";
    }
}

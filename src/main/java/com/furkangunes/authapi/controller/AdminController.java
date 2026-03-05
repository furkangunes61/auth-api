package com.furkangunes.authapi.controller;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/admin")
public class AdminController {

    @GetMapping("/dashboard")
    public Map<String, String> dashboard(@AuthenticationPrincipal UserDetails userDetails) {
        return Map.of(
                "message", "Admin paneline hoş geldin!",
                "user", userDetails.getUsername(),
                "role", userDetails.getAuthorities().toString());
    }
}

package com.furkangunes.authapi.controller;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/user")
public class UserController {

    @GetMapping("/profile")
    public Map<String, String> profile(@AuthenticationPrincipal UserDetails userDetails) {
        return Map.of(
                "message", "Profil sayfasına hoş geldin!",
                "user", userDetails.getUsername(),
                "role", userDetails.getAuthorities().toString());
    }
}

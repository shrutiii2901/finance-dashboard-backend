package com.example.financeDashboard.controller;

import com.example.financeDashboard.dto.LoginRequestDTO;
import com.example.financeDashboard.dto.RegisterDTO;
import com.example.financeDashboard.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    // ------------------ REGISTER ------------------
    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody RegisterDTO dto) {
        String result = authService.register(dto);
        return ResponseEntity.ok(result);
    }

    // ------------------ LOGIN ------------------
    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody LoginRequestDTO dto) {
        String token = authService.login(dto);
        return ResponseEntity.ok(token);
    }
}
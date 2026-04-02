package com.example.financeDashboard.service;

import com.example.financeDashboard.dto.*;
import com.example.financeDashboard.entity.*;
import com.example.financeDashboard.repository.*;
import com.example.financeDashboard.security.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.Set;

@Service
public class AuthService {

    @Autowired private UserRepository userRepo;
    @Autowired private RoleRepository roleRepo;
    @Autowired private PasswordEncoder encoder;
    @Autowired private JwtUtil jwtUtil;

    public String register(RegisterDTO dto) {

        Role role = roleRepo.findByName("ROLE_VIEWER")
                .orElseGet(() -> roleRepo.save(new Role(null, "ROLE_VIEWER")));

        User user = new User();
        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setPassword(encoder.encode(dto.getPassword()));
        user.setStatus("ACTIVE");
        user.setRoles(Set.of(role));

        userRepo.save(user);

        return "User Registered";
    }

    public String login(LoginRequestDTO dto) {

        User user = userRepo.findByEmail(dto.getEmail()).orElseThrow();

        if (!encoder.matches(dto.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid Credentials");
        }

        return jwtUtil.generateToken(user.getEmail());
    }
}
package com.example.financeDashboard.dto;

import lombok.Data;

@Data
public class LoginRequestDTO {
    private String email;
    private String password;
}
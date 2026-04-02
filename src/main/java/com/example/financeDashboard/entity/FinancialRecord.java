package com.example.financeDashboard.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class FinancialRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    private Double amount;

    private String type; // INCOME / EXPENSE

    private LocalDate date;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User createdBy;
}
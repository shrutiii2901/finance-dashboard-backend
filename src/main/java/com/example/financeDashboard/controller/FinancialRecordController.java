package com.example.financeDashboard.controller;

import com.example.financeDashboard.entity.FinancialRecord;
import com.example.financeDashboard.service.FinancialRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/financial-records")
public class FinancialRecordController {

    @Autowired
    private FinancialRecordService service;

    @PostMapping
    public FinancialRecord add(@RequestBody FinancialRecord record) {
        return service.save(record);
    }

    @GetMapping
    public List<FinancialRecord> getAll() {
        return service.getAll();
    }

    @GetMapping("/type/{type}")
    public List<FinancialRecord> getByType(@PathVariable String type) {
        return service.getByType(type);
    }

    @GetMapping("/total-income")
    public Double totalIncome() {
        return service.getTotalIncome();
    }

    @GetMapping("/total-expense")
    public Double totalExpense() {
        return service.getTotalExpense();
    }
}
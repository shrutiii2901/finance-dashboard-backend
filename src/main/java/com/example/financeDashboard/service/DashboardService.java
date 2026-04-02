package com.example.financeDashboard.service;

import com.example.financeDashboard.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class DashboardService {

    @Autowired
    private FinancialRecordRepository repo;

    public Map<String, Double> getSummary() {

        Double income = Optional.ofNullable(repo.totalIncome()).orElse(0.0);
        Double expense = Optional.ofNullable(repo.totalExpense()).orElse(0.0);

        Map<String, Double> map = new HashMap<>();
        map.put("income", income);
        map.put("expense", expense);
        map.put("balance", income - expense);

        return map;
    }
}
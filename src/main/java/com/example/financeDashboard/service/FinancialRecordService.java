package com.example.financeDashboard.service;

import com.example.financeDashboard.entity.FinancialRecord;
import com.example.financeDashboard.repository.FinancialRecordRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FinancialRecordService {

    @Autowired
    private FinancialRecordRepository repo;

    public FinancialRecord save(FinancialRecord record) {
        return repo.save(record);
    }

    public List<FinancialRecord> getAll() {
        return repo.findAll();
    }

    public List<FinancialRecord> getByType(String type) {
        return repo.findByType(type);
    }

    public Double getTotalIncome() {
        return repo.totalIncome() == null ? 0 : repo.totalIncome();
    }

    public Double getTotalExpense() {
        return repo.totalExpense() == null ? 0 : repo.totalExpense();
    }
}
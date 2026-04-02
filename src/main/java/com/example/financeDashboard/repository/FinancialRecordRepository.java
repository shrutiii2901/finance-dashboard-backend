package com.example.financeDashboard.repository;

import com.example.financeDashboard.entity.FinancialRecord;
import org.springframework.data.jpa.repository.*;
import java.util.List;

public interface FinancialRecordRepository extends JpaRepository<FinancialRecord, Long> {

    List<FinancialRecord> findByType(String type);

    @Query("SELECT SUM(f.amount) FROM FinancialRecord f WHERE f.type='INCOME'")
    Double totalIncome();

    @Query("SELECT SUM(f.amount) FROM FinancialRecord f WHERE f.type='EXPENSE'")
    Double totalExpense();
}
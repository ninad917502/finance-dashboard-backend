package com.ninad_project.finance.service;

import com.ninad_project.finance.entity.FinancialRecord;
import com.ninad_project.finance.entity.Type;
import com.ninad_project.finance.repository.FinancialRecordRepository;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class DashboardService {

    private final FinancialRecordRepository repo;

    public DashboardService(FinancialRecordRepository repo) {
        this.repo = repo;
    }

    public Map<String, Double> summary() {
        List<FinancialRecord> records = repo.findAll();

        double income = records.stream()
                .filter(r -> r.getType() == Type.INCOME)
                .mapToDouble(FinancialRecord::getAmount)
                .sum();

        double expense = records.stream()
                .filter(r -> r.getType() == Type.EXPENSE)
                .mapToDouble(FinancialRecord::getAmount)
                .sum();

        Map<String, Double> result = new HashMap<>();
        result.put("totalIncome", income);
        result.put("totalExpense", expense);
        result.put("netBalance", income - expense);

        return result;
    }

    public Map<String, Double> categoryWise() {
        return repo.findAll().stream()
                .collect(Collectors.groupingBy(
                        FinancialRecord::getCategory,
                        Collectors.summingDouble(FinancialRecord::getAmount)
                ));
    }
}

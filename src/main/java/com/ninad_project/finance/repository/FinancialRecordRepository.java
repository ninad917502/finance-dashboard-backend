package com.ninad_project.finance.repository;


import com.ninad_project.finance.entity.FinancialRecord;
import com.ninad_project.finance.entity.Type;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FinancialRecordRepository extends JpaRepository<FinancialRecord, Long> {
    List<FinancialRecord> findByType(Type type);
    List<FinancialRecord> findByCategory(String category);
}

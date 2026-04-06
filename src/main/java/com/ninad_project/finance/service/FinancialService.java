package com.ninad_project.finance.service;



import com.ninad_project.finance.entity.FinancialRecord;
import com.ninad_project.finance.entity.Role;
import com.ninad_project.finance.entity.User;
import com.ninad_project.finance.exception.ResourceNotFoundException;
import com.ninad_project.finance.exception.UnauthorizedException;
import com.ninad_project.finance.repository.FinancialRecordRepository;
import com.ninad_project.finance.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FinancialService {

    private final FinancialRecordRepository repo;
    private final UserRepository userRepo;

    public FinancialService(FinancialRecordRepository repo, UserRepository userRepo) {
        this.repo = repo;
        this.userRepo = userRepo;
    }

    private void checkAccess(Long userId, boolean write) {
        User user = userRepo.findById(userId).orElseThrow(() -> new ResourceNotFoundException("User not found"));

        if (user.getRole() == Role.VIEWER && write) {
            throw new UnauthorizedException("Viewer cannot modify data");
        }
    }

    public FinancialRecord create(FinancialRecord record) {
        checkAccess(record.getUserId(), true);
        return repo.save(record);
    }

    public List<FinancialRecord> getAll(Long userId) {
        checkAccess(userId, false);
        return repo.findAll();
    }

    public FinancialRecord update(Long id, FinancialRecord record) {
        checkAccess(record.getUserId(), true);
        FinancialRecord existing = repo.findById(id).orElseThrow();
        existing.setAmount(record.getAmount());
        existing.setCategory(record.getCategory());
        return repo.save(existing);
    }

    public void delete(Long id, Long userId) {
        checkAccess(userId, true);
        repo.deleteById(id);
    }
}

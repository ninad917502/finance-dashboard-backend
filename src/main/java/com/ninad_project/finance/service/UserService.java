package com.ninad_project.finance.service;



import com.ninad_project.finance.entity.User;
import com.ninad_project.finance.exception.ResourceNotFoundException;
import com.ninad_project.finance.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository repo;

    public UserService(UserRepository repo) {
        this.repo = repo;
    }

    public User create(User user) {
        return repo.save(user);
    }

    public List<User> getAll() {
        return repo.findAll();
    }

    public User updateRole(Long id, User updated) {
        User user = repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Record not found with id: " + id));
        user.setRole(updated.getRole());
        return repo.save(user);
    }
}

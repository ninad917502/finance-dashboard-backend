package com.ninad_project.finance.repository;


import com.ninad_project.finance.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}

package com.mybank.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.mybank.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByEmail(String email);
}
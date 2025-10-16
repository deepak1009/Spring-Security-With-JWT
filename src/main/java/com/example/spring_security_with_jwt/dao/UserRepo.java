package com.example.spring_security_with_jwt.dao;

import com.example.spring_security_with_jwt.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepo extends JpaRepository<User, Integer> {
    User findByUsername(String username);
}

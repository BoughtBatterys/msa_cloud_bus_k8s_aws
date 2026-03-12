package com.example.user.dao;


import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.user.domain.entity.User;



public interface UserRepository extends JpaRepository<User, String> {
    public Optional<User> findByEmailAndPassword(String email, String password);
    
}
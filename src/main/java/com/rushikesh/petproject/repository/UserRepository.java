package com.rushikesh.petproject.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.rushikesh.petproject.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
    Optional<User> findByEmail(String email);
}
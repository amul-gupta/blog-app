package com.blogapp.BlogApp.repository;

import com.blogapp.BlogApp.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}
package com.tulesko.spring_sec_demo.a.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tulesko.spring_sec_demo.a.model.User;
public interface UserRepo extends JpaRepository<User,Integer> {
    User findByUsername(String username);
}

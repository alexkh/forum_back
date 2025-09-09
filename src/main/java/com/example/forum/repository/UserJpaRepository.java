package com.example.forum.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.forum.model.User;

public interface UserJpaRepository extends JpaRepository<User, Long> {
    User findByUname(String uname);

}

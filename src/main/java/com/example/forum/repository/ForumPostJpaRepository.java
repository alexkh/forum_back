package com.example.forum.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.forum.model.ForumPost;

public interface ForumPostJpaRepository extends JpaRepository<ForumPost, Long> {
    List<ForumPost> findByPtid(Long threadId);
}

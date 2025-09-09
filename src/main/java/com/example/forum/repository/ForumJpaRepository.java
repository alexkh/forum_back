package com.example.forum.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.forum.model.ForumThread;

public interface ForumJpaRepository extends JpaRepository<ForumThread, Long> {
    List<ForumThread> findByTtitleContaining(String title);

    @Modifying
    @Query(value = "delete from post where ptid = :threadId", nativeQuery = true)
    void deletePostsNative(@Param("threadId") Long threadId);

    @Modifying
    @Query(value = "delete from thread where tid = :threadId", nativeQuery = true)
    void deleteThreadNative(@Param("threadId") Long threadId);
}

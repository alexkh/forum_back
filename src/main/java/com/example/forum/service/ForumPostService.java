package com.example.forum.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.forum.model.ForumPost;
import com.example.forum.repository.ForumPostJpaRepository;

import jakarta.transaction.Transactional;
import lombok.NonNull;

@Service
public class ForumPostService {
    private final ForumPostJpaRepository repository;

    public ForumPostService(ForumPostJpaRepository repository) {
        this.repository = repository;
    }

    public List<ForumPost> getPostsByThread(Long threadId) {
        return repository.findByPtid(threadId);
    }

    public void createPost(@NonNull String text, @NonNull Long userId, @NonNull Long threadId) {
        repository.save(new ForumPost(text, userId, threadId));
    }

    @Transactional
    public void updatePost(Long postId, @NonNull String text, @NonNull Long userId,
        @NonNull Long threadId) {
        ForumPost forumPost = repository.findById(postId)
            .orElseThrow(()->new IllegalArgumentException("post is not found"));
        forumPost.setPtext(text);
        forumPost.setPuid(userId);
        forumPost.setPtid(threadId);
        repository.save(forumPost);
    }
}

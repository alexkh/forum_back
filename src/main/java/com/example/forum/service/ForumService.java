package com.example.forum.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.forum.model.ForumThread;
import com.example.forum.repository.ForumJpaRepository;

import jakarta.transaction.Transactional;
import lombok.NonNull;

@Service
public class ForumService {
    private final ForumJpaRepository repository;

    public ForumService(ForumJpaRepository repository) {
        this.repository = repository;
    }

    public List<ForumThread> getThreads() {
        return repository.findAll();
    }

    public List<ForumThread> getThreadsByTitle(String title) {
        return repository.findByTtitleContaining(title);
    }

    public Optional<ForumThread> getThread(Long threadId) {
        return repository.findById(threadId);
    }

    public void createThread(@NonNull String title, @NonNull Long userId) {
        repository.save(new ForumThread(title, userId));
    }

    @Transactional
    public void updateThread(Long threadId, @NonNull String title, @NonNull Long userId) {
        ForumThread forumThread = repository.findById(threadId)
            .orElseThrow(()->new IllegalArgumentException("thread is not found"));
        forumThread.setTtitle(title);
        forumThread.setTuid(userId);
        repository.save(forumThread);
    }

    @Transactional
    public void deleteThread(Long threadId) {
        ForumThread forumThread = repository.findById(threadId)
            .orElseThrow(()->new IllegalArgumentException("thread to be deleted is not found"));
        repository.deletePostsNative(threadId);
        repository.deleteThreadNative(threadId);
    }
}

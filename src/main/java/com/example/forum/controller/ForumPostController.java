package com.example.forum.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.example.forum.controller.request.ForumPostRequest;
import com.example.forum.controller.response.ForumPostResponse;
import com.example.forum.service.CurrentUserService;
import com.example.forum.service.ForumPostService;

import jakarta.validation.Valid;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
@RequestMapping("/api/forum")
public class ForumPostController {
    private final ForumPostService forumPostService;
    private final CurrentUserService currentUserService;

    public ForumPostController(ForumPostService forumPostService,
            CurrentUserService currentUserService) {
        this.forumPostService = forumPostService;
        this.currentUserService = currentUserService;
    }

    @GetMapping("/uid")
    public String getUid() {
        return currentUserService.getCurrentUser().getUid().toString();
    }

    @GetMapping("/posts/{threadId}")
    public ResponseEntity<List<ForumPostResponse>> getPostsByThread(
        @PathVariable long threadId) {
            return ResponseEntity.ok(forumPostService.getPostsByThread(threadId)
            .stream()
            .map(ForumPostResponse::toResponse).toList());
        }

    @PostMapping("/post")
    @ResponseStatus(HttpStatus.CREATED)
    public void createPost(@RequestBody @Valid ForumPostRequest forumPostRequest) {
        forumPostService.createPost(forumPostRequest.getText(),
            currentUserService.getCurrentUser().getUid(),
            forumPostRequest.getThreadId());
    }

    @PutMapping("/post/{postId}")
    @ResponseStatus(HttpStatus.OK)
    public void updateThread(@PathVariable Long postId,
        @RequestBody @Valid ForumPostRequest forumPostRequest) {
        forumPostService.updatePost(postId, forumPostRequest.getText(),
            currentUserService.getCurrentUser().getUid(),
            forumPostRequest.getThreadId());
    }
}

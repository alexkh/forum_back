package com.example.forum.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.example.forum.controller.request.ForumThreadRequest;
import com.example.forum.controller.response.ForumThreadResponse;
import com.example.forum.service.ForumService;

import jakarta.validation.Valid;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
@RequestMapping("/api/forum")
public class ForumController {
    private final ForumService forumService;

    public ForumController(ForumService forumService) {
        this.forumService = forumService;
    }

    @GetMapping("/threads")
    public ResponseEntity<List<ForumThreadResponse>> getThreads(
            @RequestParam(name="title", required=false) String title) {
        if(title == null || title.isBlank()) {
            return ResponseEntity.ok(forumService.getThreads()
            .stream().map(ForumThreadResponse::toResponse).toList());
        }

        return ResponseEntity.ok(forumService.getThreadsByTitle(title)
            .stream().map(ForumThreadResponse::toResponse).toList());
    }

    @GetMapping("/threads/{threadId}")
    public ResponseEntity<ForumThreadResponse> getThread(
            @PathVariable long threadId) {
        return ResponseEntity.ok(forumService.getThread(threadId)
            .map(ForumThreadResponse::toResponse)
            .orElse(null));
    }

    @PostMapping("/thread")
    @ResponseStatus(HttpStatus.CREATED)
    public void createThread(@RequestBody @Valid ForumThreadRequest forumThreadRequest) {
        forumService.createThread(forumThreadRequest.getTitle(),
            forumThreadRequest.getUserId());
    }

    @PutMapping("/thread/{threadId}")
    @ResponseStatus(HttpStatus.OK)
    public void updateThread(@PathVariable Long threadId,
        @RequestBody @Valid ForumThreadRequest forumThreadRequest) {
        forumService.updateThread(threadId, forumThreadRequest.getTitle(),
            forumThreadRequest.getUserId());
    }

    @DeleteMapping("/thread/{threadId}")
    @ResponseStatus(HttpStatus.OK)
    public void deleteThread(@PathVariable Long threadId) {
        forumService.deleteThread(threadId);
    }

}

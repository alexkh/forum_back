package com.example.forum.controller.response;

import com.example.forum.model.ForumThread;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@Getter
@AllArgsConstructor
public class ForumThreadResponse {
    private Long id;
    private Long uid;
    private String title;

    public static ForumThreadResponse toResponse(ForumThread forumThread) {
        return new ForumThreadResponse(forumThread.getTid(),
            forumThread.getTuid(), forumThread.getTtitle());
    }
}

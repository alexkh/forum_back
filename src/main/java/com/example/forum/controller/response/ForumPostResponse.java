package com.example.forum.controller.response;

import com.example.forum.model.ForumPost;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@Getter
@AllArgsConstructor
public class ForumPostResponse {
    private Long id;
    private String text;

    public static ForumPostResponse toResponse(ForumPost forumPost) {
        return new ForumPostResponse(forumPost.getPid(), forumPost.getPtext());
    }

}

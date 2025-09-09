package com.example.forum.controller.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class ForumThreadRequest {
    // @NotBlank(groups = {CreateGroup.class, UpdateGroup.class})
    @NotBlank
    @Size(min = 3, max = 250, message = "title must be between 3 and 250 letters")
    private String title;
    private Long userId;
}

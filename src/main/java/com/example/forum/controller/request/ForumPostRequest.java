package com.example.forum.controller.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class ForumPostRequest {
    @NotBlank
    @Size(min = 3, max = 100000, message = "message must be between 3 and 100000 letters")
    private String text;
    private Long threadId;
}

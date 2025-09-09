package com.example.forum.controller.response;

import com.example.forum.model.User;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserResponse {
    Long userId;
    String name;
    String email;

    public static UserResponse toResponse(User user) {
        return new UserResponse(user.getUid(),
            user.getUname(),
            user.getUemail());
    }
}

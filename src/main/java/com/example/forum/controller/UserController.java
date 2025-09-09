package com.example.forum.controller;
// import io.swagger.v3.oas.annotations.tags.Tag;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.forum.controller.request.LoginRequest;
import com.example.forum.controller.response.UserResponse;
import com.example.forum.service.UserService;


//@Tag(name = "Users", description = "User management APIs")
@CrossOrigin(origins = "http://localhost:3000")
@RestController
public class UserController {
    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @GetMapping("/api/users")
    public ResponseEntity<List<UserResponse>> getAllUsers() {
        return ResponseEntity.ok(
            service.findAllUsers()
                .stream()
                .map(UserResponse::toResponse)
                .toList()
        );
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody LoginRequest user) {
        return ResponseEntity.ok(service.login(user.getUsername(), user.getPassword()));
    }
}

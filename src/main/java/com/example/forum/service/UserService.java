package com.example.forum.service;

import java.util.List;
import java.util.Optional;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import com.example.forum.model.User;
import com.example.forum.repository.UserJpaRepository;

@Service
public class UserService {
    private final UserJpaRepository repository;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public UserService(AuthenticationManager authenticationManager, JwtService jwtService, UserJpaRepository repository) {
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
        this.repository = repository;
    }

    public List<User> findAllUsers() {
        return repository.findAll();
    }

    public Optional<User> findUserByUid(Long uid) {
        return repository.findById(uid);
    }

    public String login(String username, String password) {
        Authentication authentication =
            authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(
                username, password));
        
        if(authentication.isAuthenticated()) {
            return jwtService.generateToken(username);
        }

        return "";
    }
}

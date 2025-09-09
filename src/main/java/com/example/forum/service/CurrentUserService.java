package com.example.forum.service;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.example.forum.model.User;
import com.example.forum.model.UserAuth;
import com.example.forum.repository.UserJpaRepository;

@Service
public class CurrentUserService {
    private final UserJpaRepository userJpaRepository;

    public CurrentUserService(UserJpaRepository userJpaRepository) {
        this.userJpaRepository = userJpaRepository;
    }

    public User getCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext()
            .getAuthentication();

        if(authentication != null && authentication.getPrincipal()
                instanceof UserAuth user) {
            return userJpaRepository.findByUname(user.getUsername());
        }

        return null;
    }

}

package com.example.forum.service;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.example.forum.model.User;
import com.example.forum.model.UserAuth;
import com.example.forum.repository.UserJpaRepository;

@Service
public class UserAuthService implements UserDetailsService {
    private final UserJpaRepository userJpaRepository;

    public UserAuthService(UserJpaRepository userJpaRepository) {
        this.userJpaRepository = userJpaRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userJpaRepository.findByUname(username);
        if (user == null) {
            throw new UsernameNotFoundException("Login failed");
        }
        return new UserAuth(user);        
    }
}

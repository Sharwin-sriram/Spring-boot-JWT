package com.JWT.example.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import com.JWT.example.dto.RegisterRequest;
import com.JWT.example.entity.User;
import com.JWT.example.repository.AuthRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final AuthRepository authRepository;
    private final PasswordEncoder passwordEncoder;
    public User register(RegisterRequest request) {
        User user = User.builder()
                .username(request.getUserName())
                .password(passwordEncoder.encode(request.getPassword()))
                .role("ROLE_USER").build();
        authRepository.save(user);
        return user;
    }
}

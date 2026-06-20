package com.JWT.example.controller;

import com.JWT.example.dto.RegisterRequest;
import com.JWT.example.entity.User;
import com.JWT.example.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("api/v1")
@RequiredArgsConstructor
public class AuthController {
    private AuthService userService;
    @PostMapping("/register")
    public User register(@RequestBody RegisterRequest request) {
        return userService.register(request);
//        return "User Created";

    }
}

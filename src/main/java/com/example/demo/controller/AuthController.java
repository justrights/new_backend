package com.example.demo.controller;


import com.example.demo.dto.*;
import com.example.demo.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {
    private final AuthService authService;

    public AuthController(AuthService authService){
        this.authService = authService;
    }

    @PostMapping("/register")
    public String register(@Valid @RequestBody RegisterRequest request){
        authService.register(request);
        return "注册成功";
    }

    @PostMapping("/login")
    public LoginResponse login(@Valid @RequestBody LoginRequest request){
        return authService.login(request);
    }

    @GetMapping("/me")
    public UserResponse me(){
        return authService.getCurrentUser();
    }

    @GetMapping("/profile")
    public ProfileResponse profileResponse(){
        return authService.getProfile();
    }

    @PostMapping("/upload")
    public Map<String,String> uploadAvatar (@RequestParam("file") MultipartFile file){
        return authService.uploadAvatar(file);
    }

}

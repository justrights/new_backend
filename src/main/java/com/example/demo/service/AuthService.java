package com.example.demo.service;


import com.example.demo.dto.*;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;


public interface AuthService {
    //注册
    public void register(RegisterRequest request);

    //登录
    public LoginResponse login(LoginRequest request);

    //获取当前登录对象
    public UserResponse getCurrentUser();

    //获取个人资料
    public ProfileResponse getProfile();

    //上传头像
    public Map<String,String> uploadAvatar (@RequestParam("file") MultipartFile file);
}

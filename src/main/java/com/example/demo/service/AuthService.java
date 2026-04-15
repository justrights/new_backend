package com.example.demo.service;


import com.example.demo.dto.LoginRequest;
import com.example.demo.dto.LoginResponse;
import com.example.demo.dto.RegisterRequest;
import com.example.demo.dto.UserResponse;




public interface AuthService {
    //注册
    public void register(RegisterRequest request);

    //登录
    public LoginResponse login(LoginRequest request);

    //获取当前登录对象
    public UserResponse getCurrentUser();

}

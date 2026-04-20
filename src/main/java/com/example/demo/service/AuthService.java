package com.example.demo.service;


import com.example.demo.dto.*;
import com.example.demo.entity.UserAddress;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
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

    //更新个人资料
    public ProfileResponse updateProfile(UpdateRequest updateRequest);

    //获取当前地址
    public List<AddressResponse> getAddress();

    //更新地址
    public AddressResponse updateAddress(Long id ,AddressRequest request);

    //增加地址
    public AddressResponse createAddress(AddressRequest request);

    //删除地址
    public void deleteAddress(Long id);

    //地址设为默认
    public void setDefault(Long id);

    //判断是否和旧密码一致
    public boolean verifyOldPassword(OldPasswordRequest oldPassword);

    //修改密码
    public void changePassword(NewPasswordRequest newPasswordRequest);
}

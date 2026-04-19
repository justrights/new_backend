package com.example.demo.controller;


import com.example.demo.dto.*;
import com.example.demo.entity.UserAddress;
import com.example.demo.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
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

    @PostMapping("/upload/avatar")
    public Map<String,String> uploadAvatar (@RequestParam("file") MultipartFile file){
        return authService.uploadAvatar(file);
    }

    @PutMapping("/profile/update")
    public ProfileResponse updateProfile(@RequestBody UpdateRequest updateRequest){
        return authService.updateProfile(updateRequest);
    }

    //获取当前地址
    @GetMapping("/address")
    public List<AddressResponse> getAddress(){
        return authService.getAddress();
    }

    //更新地址
    @PutMapping("/address/update")
    public AddressResponse updateAddress(@PathVariable Long id ,@RequestBody AddressRequest request){
        return authService.updateAddress(id,request);
    }

    //增加地址
    @PostMapping("/address/create")
    public AddressResponse createAddress(@RequestBody AddressRequest request){
        return authService.createAddress(request);
    }

    //删除地址
    @DeleteMapping("/address/delete")
    public void deleteAddress(Long id){
        authService.deleteAddress(id);
    }


}

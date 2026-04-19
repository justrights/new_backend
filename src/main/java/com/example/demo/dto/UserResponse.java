package com.example.demo.dto;

import com.example.demo.entity.Role;
import com.example.demo.repository.UserRepository;
import org.apache.juli.logging.Log;

public class UserResponse {//传输用户信息响应后返回的数据
    private Long id;
    private String username;
    private String phone;
    private String email;
    private String name;
    private String role;
    private String avatarUrl;


    public UserResponse(){}

    public UserResponse(Long id, String name,String username, String phone, String role) {
        this.id = id;
        this.name = name;
        this.username = username;
        this.phone = phone;
        this.role = role;
    }

    //Getting and Setting


    public Long getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getAvatarUrl() {
        return avatarUrl;
    }

    public void setAvatarUrl(String avatarUrl) {
        this.avatarUrl = avatarUrl;
    }
}

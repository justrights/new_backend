package com.example.demo.dto;

import com.example.demo.entity.Role;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;


public class RegisterRequest {//传输注册数据
    @NotBlank(message = "用户名不能为空")
    @Size(min = 3,max = 50,message = "用户名在3位到50位之间")
    private String username;

    @NotBlank(message = "密码不能为空")
    @Size(min = 6,max = 20,message = "密码应该在6位到20位之间")
    private String password;

    @NotBlank(message = "手机号不能为空")
    private String phone;





    //Getting and Setting


    public @NotBlank(message = "用户名不能为空") @Size(min = 3, max = 50, message = "用户名在3位到50位之间") String getUsername() {
        return username;
    }

    public void setUsername(@NotBlank(message = "用户名不能为空") @Size(min = 3, max = 50, message = "用户名在3位到50位之间") String username) {
        this.username = username;
    }

    public @NotBlank(message = "密码不能为空") @Size(min = 6, max = 20, message = "密码应该在6位到20位之间") String getPassword() {
        return password;
    }

    public void setPassword(@NotBlank(message = "密码不能为空") @Size(min = 6, max = 20, message = "密码应该在6位到20位之间") String password) {
        this.password = password;
    }

    public @NotBlank(message = "手机号不能为空") String getPhone() {
        return phone;
    }

    public void setPhone(@NotBlank(message = "手机号不能为空") String phone) {
        this.phone = phone;
    }

}

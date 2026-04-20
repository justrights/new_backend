package com.example.demo.dto;

import jakarta.validation.constraints.NotBlank;

public class NewPasswordRequest {
    @NotBlank(message = "密码不能为空")
    private String newPassword;

    //Getting and Setting

    public @NotBlank(message = "密码不能为空") String getNewPassword() {
        return newPassword;
    }

    public void setNewPassword(@NotBlank(message = "密码不能为空") String newPassword) {
        this.newPassword = newPassword;
    }
}

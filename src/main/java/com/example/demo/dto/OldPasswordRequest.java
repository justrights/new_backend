package com.example.demo.dto;

import jakarta.validation.constraints.NotBlank;

public class OldPasswordRequest {
    @NotBlank(message = "原密码不能为空")
    private String oldPassword;

    //Getting and Setting


    public @NotBlank(message = "原密码不能为空") String getOldPassword() {
        return oldPassword;
    }

    public void setOldPassword(@NotBlank(message = "原密码不能为空") String oldPassword) {
        this.oldPassword = oldPassword;
    }
}

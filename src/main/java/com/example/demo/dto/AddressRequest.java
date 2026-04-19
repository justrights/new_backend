package com.example.demo.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class AddressRequest {

    @NotBlank(message = "收件人手机号不能为空")
    private String receiverPhone;

    @NotBlank(message = "收件人姓名不能为空")
    private String receiverName;

    @NotBlank(message = "详细地址不能为空")
    private String detail;

    private String tag;


//Getting and Setting


    public @NotBlank(message = "收件人手机号不能为空") String getReceiverPhone() {
        return receiverPhone;
    }

    public void setReceiverPhone(@NotBlank(message = "收件人手机号不能为空") String receiverPhone) {
        this.receiverPhone = receiverPhone;
    }

    public @NotBlank(message = "收件人姓名不能为空") String getReceiverName() {
        return receiverName;
    }

    public void setReceiverName(@NotBlank(message = "收件人姓名不能为空") String receiverName) {
        this.receiverName = receiverName;
    }

    public @NotBlank(message = "详细地址不能为空") String getDetail() {
        return detail;
    }

    public void setDetail(@NotBlank(message = "详细地址不能为空") String detail) {
        this.detail = detail;
    }

    public String getTag() {
        return tag;
    }

    public void setTag(String tag) {
        this.tag = tag;
    }

}

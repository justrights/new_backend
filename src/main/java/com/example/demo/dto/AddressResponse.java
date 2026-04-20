package com.example.demo.dto;

public class AddressResponse {
    private Long id;
    private String receiverName;
    private String receiverPhone;
    private String tag;
    private String detail;
    private boolean isDefault;

    public AddressResponse(){}
    public AddressResponse(Long id,
                           String receiverName,
                           String receiverPhone,
                           String tag,
                           String detail,
                           boolean isDefault){
        this.id = id;
        this.receiverName = receiverName;
        this.receiverPhone = receiverPhone;
        this.tag = tag;
        this.detail = detail;
        this.isDefault = isDefault;
    }

    //Getting and Setting

    public Long getId() {
        return id;
    }

    public String getReceiverName() {
        return receiverName;
    }

    public void setReceiverName(String receiverName) {
        this.receiverName = receiverName;
    }

    public String getReceiverPhone() {
        return receiverPhone;
    }

    public void setReceiverPhone(String receiverPhone) {
        this.receiverPhone = receiverPhone;
    }

    public String getTag() {
        return tag;
    }

    public void setTag(String tag) {
        this.tag = tag;
    }

    public String getDetail() {
        return detail;
    }

    public void setDetail(String detail) {
        this.detail = detail;
    }

    public boolean isDefault() {
        return isDefault;
    }

    public void setDefault(boolean aDefault) {
        isDefault = aDefault;
    }
}

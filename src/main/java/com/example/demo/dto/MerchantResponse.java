package com.example.demo.dto;

import jakarta.persistence.Column;

public class MerchantResponse {
    private String storeName;//店铺名称
    private String storeAddress;//店铺地址
    private String storePhone;//店铺电话
    private String storeUrl;//店铺头像
    private String bannerUrl;//店铺横幅
    private String shopDescription;//店铺简介
    private boolean open=true;//是否营业

    public MerchantResponse(){}
    public MerchantResponse(String storeName,
                            String storeAddress,
                            String storePhone,
                            String storeUrl,
                            String bannerUrl,
                            String shopDescription,
                            boolean open) {
        this.storeName = storeName;
        this.storeAddress = storeAddress;
        this.storePhone = storePhone;
        this.storeUrl = storeUrl;
        this.bannerUrl = bannerUrl;
        this.shopDescription = shopDescription;
        this.open = open;
    }

    //Getting and Setting

    public String getStoreName() {
        return storeName;
    }

    public void setStoreName(String storeName) {
        this.storeName = storeName;
    }

    public String getStoreAddress() {
        return storeAddress;
    }

    public void setStoreAddress(String storeAddress) {
        this.storeAddress = storeAddress;
    }

    public String getStorePhone() {
        return storePhone;
    }

    public void setStorePhone(String storePhone) {
        this.storePhone = storePhone;
    }

    public String getStoreUrl() {
        return storeUrl;
    }

    public void setStoreUrl(String storeUrl) {
        this.storeUrl = storeUrl;
    }

    public String getBannerUrl() {
        return bannerUrl;
    }

    public void setBannerUrl(String bannerUrl) {
        this.bannerUrl = bannerUrl;
    }

    public String getShopDescription() {
        return shopDescription;
    }

    public void setShopDescription(String shopDescription) {
        this.shopDescription = shopDescription;
    }

    public boolean isOpen() {
        return open;
    }

    public void setOpen(boolean open) {
        this.open = open;
    }
}

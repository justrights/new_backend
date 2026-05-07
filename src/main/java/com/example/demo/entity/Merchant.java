package com.example.demo.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "merchants")
public class Merchant {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false,length = 100)
    private String storeName;//店铺名称

    @Column(nullable = false)
    private String storeAddress;//店铺地址

    @Column(nullable = false)
    private String storePhone;//店铺电话

    @Column(nullable = false)
    private String storeUrl;//店铺头像

    @Column(nullable = false)
    private String bannerUrl;//店铺横幅

    private String shopDescription;//店铺简介

    @Column(nullable = false)
    private boolean open=true;//是否营业

    @OneToOne
    @JoinColumn(name = "user_id",nullable = false,unique = true)
    private User user;//对应的用户身份

    public Merchant(){}
    public Merchant( String storeName,
                     String storeAddress,
                     String storePhone,
                     String storeUrl,
                     String bannerUrl,
                     String shopDescription,
                     User user) {
        this.storeName = storeName;
        this.storeAddress = storeAddress;
        this.storePhone = storePhone;
        this.storeUrl = storeUrl;
        this.bannerUrl = bannerUrl;
        this.shopDescription = shopDescription;
        this.user = user;
    }

    //Getting and Setting

    public Long getId() {
        return id;
    }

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

    public String getShopDescription() {
        return shopDescription;
    }

    public void setShopDescription(String shopDescription) {
        this.shopDescription = shopDescription;
    }

    public void setBannerUrl(String bannerUrl) {
        this.bannerUrl = bannerUrl;
    }

    public boolean isOpen() {
        return open;
    }

    public void setOpen(boolean open) {
        this.open = open;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}

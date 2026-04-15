package com.example.demo.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "user_address")
public class UserAddress {//用户可以有多个地址，所以新开个地址类
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false , length = 20)
    private String receiverName;//收件人姓名

    @Column(nullable = false , length = 20)
    private String receiverPhone;//收件人电话

    @Column
    private String tag;//标签

    @Column(nullable = false)
    private String detail;//详细地址

    @Column(nullable = false)
    private boolean isDefault;//是否默认

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;//地址对应用户

    public UserAddress() {}
    public UserAddress(String receiverName, String receiverPhone, String tag, String detail, boolean isDefault) {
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

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}

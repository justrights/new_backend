package com.example.demo.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "products")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 20)
    private String name;//商品名称

    @Column(nullable = false, length = 20)
    private Double price;//商品价格

    @Column(length = 200)
    private String description;//商品描述

    @Column(nullable = false)
    private boolean available;//商品是否上架

    @Column(length = 500)
    private String imageUrl;//商品图片URL

    @Column(nullable = false)
    private String category = "未分类";//商品类别

    @ManyToOne
    @JoinColumn(name = "merchant_id", nullable = false)
    private User merchant;//商家

    public Product(){}

    public Product(String name, Double price, String description, boolean available, String imageUrl, String category) {
        this.name = name;
        this.price = price;
        this.description = description;
        this.available = available;
        this.imageUrl = imageUrl;
        this.category = category;
    }

    //Getting and Setting

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public User getMerchant() {
        return merchant;
    }

    public void setMerchant(User merchant) {
        this.merchant = merchant;
    }
}

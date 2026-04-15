package com.example.demo.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "applications")
public class Application {
    public enum Type{//申请类型
        MERCHANT,//商家
        RIDER//骑手
    }

    public enum Status{
        PENDING,//待审核
        APPROVED,//已通过
        REJECTED//已驳回
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Type type;//申请类型

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Status status;//申请状态

    @Column(nullable = false)
    private String payload;//申请资料

    @Column(name = "reject_reason")
    private String rejectReason;//驳回原因

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;//申请人

    @ManyToOne
    @JoinColumn(name = "reviewer_id", nullable = false)
    private User review;//审核人

    private LocalDateTime createAt;//创建时间
    private LocalDateTime updateAt;//更新时间，可能用户更新
    private LocalDateTime reviewedAt;//审核时间

    public Application() {}

    public Application(Type type, Status status, String payload) {
        this.type = type;
        this.status = status;
        this.payload = payload;
    }

    @PrePersist
    public void prePersist(){//自动配置时间
        this.createAt = LocalDateTime.now();
        this.updateAt = LocalDateTime.now();
    }

    @PreUpdate
    public void PreUpdate(){
        this.updateAt = LocalDateTime.now();
    }


    //Getting and Setting


    public Long getId() {
        return id;
    }

    public Type getType() {
        return type;
    }

    public void setType(Type type) {
        this.type = type;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public String getPayload() {
        return payload;
    }

    public void setPayload(String payload) {
        this.payload = payload;
    }

    public String getRejectReason() {
        return rejectReason;
    }

    public void setRejectReason(String rejectReason) {
        this.rejectReason = rejectReason;
    }

    public LocalDateTime getCreateAt() {
        return createAt;
    }

    public void setCreateAt(LocalDateTime createAt) {
        this.createAt = createAt;
    }

    public LocalDateTime getUpdateAt() {
        return updateAt;
    }

    public void setUpdateAt(LocalDateTime updateAt) {
        this.updateAt = updateAt;
    }

    public LocalDateTime getReviewedAt() {
        return reviewedAt;
    }

    public void setReviewedAt(LocalDateTime reviewedAt) {
        this.reviewedAt = reviewedAt;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public User getReview() {
        return review;
    }

    public void setReview(User review) {
        this.review = review;
    }
}

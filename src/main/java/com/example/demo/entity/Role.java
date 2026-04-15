package com.example.demo.entity;

import jakarta.persistence.*;

@Entity
@Table(
        name = "roles",
        uniqueConstraints = {@UniqueConstraint(name = "uk_roles_roleName",columnNames = "roleName")}
)
public class Role {

    public enum UserRole{
        CUSTOMER,//普通用户
        MERCHANT,//商家
        ADMIN,//管理员
        RIDER//骑手
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false , length = 50)
    private UserRole roleName;//身份

    public Role() {}

    public Role(UserRole roleName) {
        this.roleName = roleName;
    }


    //Getting and Setting
    public Long getId() {
        return id;
    }

    public UserRole getRoleName() {
        return roleName;
    }

    public void setRoleName(UserRole roleName) {
        this.roleName = roleName;
    }
}

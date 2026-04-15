package com.example.demo.security;

import com.example.demo.entity.Role;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import java.util.Collection;
import java.util.List;

public class LoginUser {//和Jwt里一样，要保持前后端一致
    private Long id;
    private String username;
    private String role;

    public LoginUser(Long id ,String username ,String role){
        this.id = id;
        this.username = username;
        this.role = role;
    }

    public Collection<? extends GrantedAuthority> getAuthorities(){//Spring Security 必须要的格式
        return List.of(new SimpleGrantedAuthority("ROLE_"+role));
    }




    //Getting

    public Long getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getRole() {
        return role;
    }
}

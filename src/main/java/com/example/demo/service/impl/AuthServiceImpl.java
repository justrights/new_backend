package com.example.demo.service.impl;

import com.example.demo.dto.LoginRequest;
import com.example.demo.dto.LoginResponse;
import com.example.demo.dto.RegisterRequest;
import com.example.demo.dto.UserResponse;
import com.example.demo.entity.Role;
import com.example.demo.entity.User;
import com.example.demo.repository.RoleRepository;
import com.example.demo.repository.UserRepository;
import com.example.demo.security.JwtUtil;
import com.example.demo.service.AuthService;
import jakarta.transaction.Transactional;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


@Service
public class AuthServiceImpl implements AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    private final RoleRepository roleRepository;

    public AuthServiceImpl(UserRepository userRepository,
                       PasswordEncoder passwordEncoder,
                       JwtUtil jwtUtil,
                       RoleRepository roleRepository){
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
        this.roleRepository = roleRepository;
    }

    public void register(RegisterRequest request){//注册功能
        if (userRepository.existsByUsername(request.getUsername()))
            throw new RuntimeException("用户名已存在");
        if (userRepository.existsByPhone(request.getPhone()))
            throw new RuntimeException("手机号已存在");

        Role customerRole = roleRepository.findByRoleName(Role.UserRole.CUSTOMER)
                .orElseThrow(()->new RuntimeException("CUSTOMER 角色不存在"));//获取CUSTOMER角色类型

        User user = new User(
                request.getUsername(),
                passwordEncoder.encode(request.getPassword()),
                request.getPhone(),
                customerRole
        );

        userRepository.save(user);
    }

    @Transactional
    public LoginResponse login(LoginRequest request){//登录方法，登录成功返回token
        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(()->new RuntimeException("用户名错误"));

        if (!passwordEncoder.matches(request.getPassword(),user.getPassword())){
            throw new RuntimeException("密码错误");
        }

        String token = jwtUtil.generateToken(
                user.getId(),
                user.getUsername(),
                user.getRole().getRoleName().toString()
        );

        return new LoginResponse(token);
    }

    public UserResponse getCurrentUser(){
        Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();//从 Spring 安全上下文里，拿到当前登录人的身份信息

        if (!(principal instanceof  LoginRequest loginRequest)){//如果当前请求没有登录，principal 就不是 LoginUser 类型
            throw new RuntimeException("未登录");
        }

        User user = userRepository.findById(loginRequest.getId())
                .orElseThrow(()->new RuntimeException("用户不存在"));

        return new UserResponse(user.getId(), user.getUsername(),user.getPhone(),user.getName(),user.getRole());


    }

}

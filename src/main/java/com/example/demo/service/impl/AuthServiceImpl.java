package com.example.demo.service.impl;

import com.example.demo.dto.*;
import com.example.demo.entity.Role;
import com.example.demo.entity.User;
import com.example.demo.repository.RoleRepository;
import com.example.demo.repository.UserRepository;
import com.example.demo.security.JwtUtil;
import com.example.demo.security.LoginUser;
import com.example.demo.service.AuthService;
import jakarta.transaction.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.Map;
import java.util.UUID;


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
    @Transactional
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
                user.getRole().getRoleName().name()
        );

        return new LoginResponse(token);
    }
    @Transactional
    public UserResponse getCurrentUser(){
        Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();//从 Spring 安全上下文里，拿到当前登录人的身份信息

        if (!(principal instanceof  LoginUser loginUser)){//如果当前请求没有登录，principal 就不是 LoginUser 类型
            throw new RuntimeException("未登录");
        }

        User user = userRepository.findById(loginUser.getId())
                .orElseThrow(()->new RuntimeException("用户不存在"));

        return new UserResponse(user.getId(), user.getUsername(),user.getPhone(),user.getRole().getRoleName().name());


    }

    @Transactional
    public ProfileResponse getProfile(){
        Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();//从 Spring 安全上下文里，拿到当前登录人的身份信息

        if (!(principal instanceof  LoginUser loginUser)){//如果当前请求没有登录，principal 就不是 LoginUser 类型
            throw new RuntimeException("未登录");
        }

        User user = userRepository.findById(loginUser.getId())
                .orElseThrow(()->new RuntimeException("用户不存在"));

        return new ProfileResponse(
                user.getId(),
                user.getUsername(),
                user.getName(),
                user.getPhone(),
                user.getEmail(),
                user.getAddress(),
                user.getAvatarUrl(),
                user.getRole().getRoleName().name()
                );
    }


    public ProfileResponse updataProfile(UpdataRequest updataRequest){
        Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();//从 Spring 安全上下文里，拿到当前登录人的身份信息

        if (!(principal instanceof  LoginUser loginUser)){//如果当前请求没有登录，principal 就不是 LoginUser 类型
            throw new RuntimeException("未登录");
        }

        User user = userRepository.findById(loginUser.getId())
                .orElseThrow(()->new RuntimeException("用户不存在"));

        user.setName(updataRequest.getName());
        user.setEmail(updataRequest.getEmail());
        user.setPhone(updataRequest.getPhone());
        user.setAvatarUrl(updataRequest.getAvatarUrl());

        User savedUser = userRepository.save(user);
        //清理商家缓存
        boolean isMerchant = savedUser.getRole().getRoleName().name().equals("MERCHANT");

        if (isMerchant){

        }

    }


    public Map<String,String> uploadAvatar (@RequestParam("file")MultipartFile file){
        if (file.isEmpty()){//判断文件是否为空
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"请选择头像文件");
        }
        String contentType = file.getContentType();//获取文件类型
        if (contentType == null || !contentType.toLowerCase().startsWith("image/")){//转换为小写判断是否以image开头
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"只支持图片文件");
        }
        String original = file.getOriginalFilename();
        String ext = ".jpg";

        if (original!=null){
            int i = original.lastIndexOf(".");//查找文件名中最后一个点的位置
            if (i>=0 && i<original.length() -1){//判断这个点是不是一个“有效后缀分隔符”
                ext = original.substring(i).toLowerCase();
            }
        }
        String fileName = UUID.randomUUID() + ext;//生成唯一文件名
        Path dir = Paths.get(System.getProperty("user.dir"),"uploads","avatars").toAbsolutePath();//构造保存目录和目标路径
        Path target = dir.resolve(fileName);

        try {
            Files.createDirectories(dir);
            try (InputStream in = file.getInputStream()){
                Files.copy(in,target, StandardCopyOption.REPLACE_EXISTING);//把上传的头像写入磁盘
            }
        }catch (IOException e){
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR,"头像上传失败");
        }
        return Map.of("imaggUrl","/uploads/avatars/"+ fileName);

    }
}

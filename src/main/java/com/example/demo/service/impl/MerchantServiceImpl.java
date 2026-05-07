package com.example.demo.service.impl;

import com.example.demo.dto.MerchantRequest;
import com.example.demo.dto.MerchantResponse;
import com.example.demo.entity.Merchant;
import com.example.demo.repository.MerchantRepository;
import com.example.demo.repository.UserRepository;
import com.example.demo.security.LoginUser;
import com.example.demo.service.MerchantService;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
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
public class MerchantServiceImpl implements MerchantService {
    private final UserRepository userRepository;
    private final MerchantRepository merchantRepository;

    public MerchantServiceImpl(UserRepository userRepository,
                               MerchantRepository merchantRepository) {
        this.userRepository = userRepository;
        this.merchantRepository = merchantRepository;
    }


    //获取商家资料
    public MerchantResponse getMerchant() {
        Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        if (!(principal instanceof LoginUser loginUser)){
            throw new RuntimeException("未登录");
        }

        Merchant merchant = merchantRepository.findByUserId(loginUser.getId())
                .orElseThrow(()->new RuntimeException("商家不存在"));

        return new MerchantResponse(merchant.getStoreName(),
                merchant.getStoreAddress(),
                merchant.getStorePhone(),
                merchant.getStoreUrl(),
                merchant.getBannerUrl(),
                merchant.getShopDescription(),
                merchant.isOpen());
    }

    //更新商家资料
    public MerchantResponse updateMerchant(MerchantRequest merchantRequest){
        Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        if (!(principal instanceof LoginUser loginUser)){
            throw new RuntimeException("未登录");
        }

        Merchant merchant = merchantRepository.findByUserId(loginUser.getId())
                .orElseThrow(()->new RuntimeException("商家不存在"));

        merchant.setStoreName(merchantRequest.getStoreName());
        merchant.setStoreAddress(merchantRequest.getStoreAddress());
        merchant.setStorePhone(merchantRequest.getStorePhone());
        merchant.setStoreUrl(merchantRequest.getStoreUrl());
        merchant.setBannerUrl(merchantRequest.getBannerUrl());
        merchant.setShopDescription(merchantRequest.getShopDescription());
        merchant.setOpen(merchantRequest.isOpen());

        merchant = merchantRepository.save(merchant);

        return new MerchantResponse(merchant.getStoreName(),
                merchant.getStoreAddress(),
                merchant.getStorePhone(),
                merchant.getStoreUrl(),
                merchant.getBannerUrl(),
                merchant.getShopDescription(),
                merchant.isOpen()
                );
    }

    public Map<String,String> uploadUrl(@RequestParam("file") MultipartFile file){
        if (file.isEmpty()){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"请选择头像文件");
        }
        String contentType = file.getContentType();
        if (contentType == null || !contentType.toLowerCase().startsWith("image/")){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"只支持图片文件");
        }
        String original = file.getOriginalFilename();
        String ext = ".jpg";

        if (original!=null){
            int i = original.lastIndexOf(".");
            if (i>0&& i<original.length()-1){
                ext = original.substring(i).toLowerCase();
            }
        }
        String fileName = UUID.randomUUID() + ext;
        Path dir = Paths.get(System.getProperty("user.dir"),"uploads","merchant").toAbsolutePath();
        Path target = dir.resolve(fileName);

        try {
            Files.createDirectories(dir);
            try (InputStream in = file.getInputStream()){
                Files.copy(in,target, StandardCopyOption.REPLACE_EXISTING);//把上传的头像写入磁盘
            }
        }catch (IOException e){
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR,"头像上传失败");
        }
        return Map.of("imageUrl","/uploads/avatars/"+ fileName);

    }


}

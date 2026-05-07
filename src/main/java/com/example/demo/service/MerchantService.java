package com.example.demo.service;


import com.example.demo.dto.MerchantRequest;
import com.example.demo.dto.MerchantResponse;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

public interface MerchantService {
    //获取商家资料
    public MerchantResponse getMerchant();

    //更新商家资料
    public MerchantResponse updateMerchant(MerchantRequest merchantRequest);

    //更新商家头像||横幅
    public Map<String,String> uploadUrl(MultipartFile file);



}

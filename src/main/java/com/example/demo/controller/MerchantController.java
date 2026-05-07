package com.example.demo.controller;

import com.example.demo.dto.MerchantRequest;
import com.example.demo.dto.MerchantResponse;
import com.example.demo.service.MerchantService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

@RestController
@RequestMapping("/merchant")
public class MerchantController {
    private final MerchantService merchantService;

    public MerchantController(MerchantService merchantService){
        this.merchantService = merchantService;
    }

    @GetMapping("/get")
    public MerchantResponse getMerchant(){
        return merchantService.getMerchant();
    }

    @PutMapping("/update")
    public MerchantResponse updateMerchant(@RequestBody MerchantRequest merchantRequest){
        return merchantService.updateMerchant(merchantRequest);
    }

    @PostMapping("/upload/url")
    public Map<String,String> updateUrl(@RequestParam("file") MultipartFile file){
        return merchantService.uploadUrl(file);
    }
}

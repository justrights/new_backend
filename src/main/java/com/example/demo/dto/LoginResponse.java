package com.example.demo.dto;

public class LoginResponse {//传输登录响应后返回的数据
    private String token;
    private String tokenType= "Bearer";

    public LoginResponse(){}

    public LoginResponse(String token){
        this.token = token;
    }



    //Getting and Setting

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getTokenType() {
        return tokenType;
    }

    public void setTokenType(String tokenType) {
        this.tokenType = tokenType;
    }
}

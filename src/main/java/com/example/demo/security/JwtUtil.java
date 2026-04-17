package com.example.demo.security;

import com.example.demo.entity.Role;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;

@Component
public class JwtUtil {
    @Value("${jwt.secret}")
    private String secret;//设置的字符串密钥

    @Value("${jwt.expiration}")
    private String expiration;//设置的过期时间

    private SecretKey getSignKey(){//将设置的字符串密钥转换为jwt能用的密钥
        byte[] keyBytes = secret.getBytes();
        return Keys.hmacShaKeyFor(keyBytes);
    }

    public String generateToken(Long userId, String username, String role) {//生成Token,这三个数据就能完成后面的功能

        Date now = new Date();
        Date expireDate = new Date(now.getTime()+Long.parseLong(expiration));

        return Jwts.builder()
                .subject(username)
                .claim("userId",userId)
                .claim("role",role)
                .expiration(expireDate)
                .issuedAt(now)
                .signWith(getSignKey())
                .compact();
    }

    public Claims parseToken(String token) {//解析Token
        return Jwts.parser()
                .verifyWith(getSignKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    public String getUsername(String token) {
        return parseToken(token).getSubject();
    }

    public Long getUserId(String token) {
        Object userId = parseToken(token).get("userId");
        return Long.valueOf(String.valueOf(userId));
    }

    public String getRole(String token) {
        Object role = parseToken(token).get("role");
        return String.valueOf(role);
    }

    public boolean isTokenValid(String token){//判断token是否有效
        try {
            Claims claims = parseToken(token);
            return claims.getExpiration().after(new Date());
        }catch (Exception e){
            return false;
        }
    }


}

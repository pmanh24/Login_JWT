package com.pm.login_register.jwt;


import com.pm.login_register.security.CustomUserDetail;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;

@Service
public class JwtService {
    @Value("${jwt.token}")
    private String SECRET_KEY;
//    private final String SECRET_KEY = "s9kY0cQk8z4B9mKZqFZpXK7mP8sR1ZC0zQe0cZs0GkM=\n";

    private Key getSignKey(){
        return Keys.hmacShaKeyFor((SECRET_KEY.getBytes(StandardCharsets.UTF_8)));
    }

    public String generateToken(CustomUserDetail userDetails){
        return Jwts.builder()
                .setSubject(userDetails.getUsername()) //sub
                .claim("roles",userDetails.getAuthorities())
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 1000*60*60)) //1h
                .signWith(getSignKey(), SignatureAlgorithm.HS256)
                .compact();
    }

    //Lấy username/email từ token
    public String extractUser(String token){
        return extractClaims(token).getSubject();
    }

    //Validate token
    public boolean isTokenValid(String token, CustomUserDetail userDetails){
        String user = extractUser(token);
        return user.equals(userDetails.getUsername())
                && !isTokenExpired(token);
    }

    //Ham kiem tra con han expired
    private boolean isTokenExpired(String token){
        return extractClaims(token)
                .getExpiration()
                .before(new Date());
    }

    //Ham de extract ra cac element
    private Claims extractClaims(String token){
        return Jwts.parserBuilder()
                .setSigningKey(getSignKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }
}

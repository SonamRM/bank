package com.banking.bank.Utils;

import com.banking.bank.repository.BankRepository;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.Date;

@Component
public class JwtTokenUtil {

    private final String secretKey;

    public JwtTokenUtil(@Value("${jwt.secret}") String secretKey) {
        this.secretKey = secretKey;
    }

    private static final long EXPIRATION_TIME = 30000000;


    public String generateToken(String userId, String password) {
        Claims claims = Jwts.claims().setSubject(userId);
        claims.put("user_id", userId);
        return Jwts.builder()
                .setClaims(claims)
                .signWith(SignatureAlgorithm.HS256, secretKey)
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME)).compact();

    }

    public  boolean verify(String authorization, BankRepository bankRepository, int accountNo) throws Exception {
        try {
            Claims claims = Jwts.parser().setSigningKey(secretKey).parseClaimsJws(authorization).getBody();
            Integer count = bankRepository.findByAccountNoAndUserId(claims.get("user_id").toString(), accountNo);
            // If the user exists, return true
            if(count > 0){
                return true;
            }else {
                return false;
            }
        } catch (Exception e) {
            // Exception occurred, return false or handle it accordingly
            throw new Exception(e);
        }
    }
}
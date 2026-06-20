package com.WorldcupEmailSender.Utils;

import io.jsonwebtoken.Jwts;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.security.Key;
import java.util.Date;

@Component
public class JwtService {
    private final SecretKey SECRET_KEY = Jwts.SIG.HS256.key().build();

    public String generateToken(String userName){
        return Jwts.builder().subject(userName).issuedAt(new Date()).expiration(new Date(System.currentTimeMillis() +1000*60))
                .signWith(SECRET_KEY).compact();
    }

    public String getUserName(String token){
        return Jwts.parser()
                .verifyWith(SECRET_KEY)
                .build()
                .parseSignedClaims(token)
                .getPayload()
                .getSubject();
    }

    public Boolean verifyToken(String token){
        try{
            Jwts.parser().verifyWith(SECRET_KEY).build().parseSignedClaims(token);
            return true;
        }
        catch(Exception r){
            return false;
        }
    }
}

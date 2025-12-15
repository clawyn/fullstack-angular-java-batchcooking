package com.clawyn.demomeal.il.utils;

import com.clawyn.demomeal.dl.entities.User;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtBuilder;
import io.jsonwebtoken.JwtParser;
import io.jsonwebtoken.Jwts;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.util.Date;

@Component
public class JwtUtil {

    private final byte[] secret = "yabadabadoooooooooooooooooooooooooooooo".getBytes();
    private final JwtBuilder builder;
    private final JwtParser parser;

    public JwtUtil() {
        this.builder = Jwts.builder().signWith(this.getSecretKey());
        this.parser = Jwts.parserBuilder().setSigningKey(this.getSecretKey()).build();
    }

    private SecretKey getSecretKey() {
        return new SecretKeySpec(secret, "HmacSHA256");
    }

    public String generateToken(User user) {
        long expireAfter = 96 * 60 * 60 * 1000L;
        return this.builder
                .setSubject(user.getUsername())
                .claim("id", user.getId())
                .claim("role", user.getUserRole())
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + expireAfter))
                .compact();
    }

    private Claims getClaims(String token) {
        return this.parser.parseClaimsJws(token).getBody();
    }

    public String getUsername(String token) {
        return this.getClaims(token).getSubject();
    }

    public Long getUserId(String token) {
        return this.getClaims(token).get("id", Long.class);
    }

    public String getRole(String token) {
        return this.getClaims(token).get("role", String.class);
    }

    public boolean isValid(String token) {
        Claims claims = getClaims(token);
        Date now = new Date();
        return now.after(claims.getIssuedAt()) && now.before(claims.getExpiration());
    }
}
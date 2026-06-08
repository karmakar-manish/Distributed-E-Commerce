package com.ecommerce.api_gateway.util;

import java.security.Key;
import java.util.Date;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

public class JwtUtil {
    private static final String SECRET = "mysecretKeywhichisSecretmysecretKey123";

    // converted into a cryptographic key
    //creates a secure cryptographic key from your secret string.
    private static final Key key = Keys.hmacShaKeyFor(SECRET.getBytes());

    public static String generateToken(String email, String role)
    {
        return Jwts.builder()
                .setSubject(email)
                .claim("role", role)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 1000*60*60))
                .signWith(key)  //Signs the token using your secret key
                .compact(); //Converts everything into a final string (JWT)
    }

    public static Claims validateToken(String token)
    {
        return Jwts.parserBuilder()
                    .setSigningKey(key)
                    .build()
                    .parseClaimsJws(token)  //token is not tampered, signature matches your secret
                    .getBody();
                    //Extracts the username
    }
}

package com.sami.jobportal_demo.security.util;

import com.sami.jobportal_demo.constants.ApplicationConstants;
import com.sami.jobportal_demo.user.entity.JobPortalUser;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import lombok.RequiredArgsConstructor;
import org.springframework.core.env.Environment;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class JwtUtil {

    private final Environment env;

    public String generateJwtToken(Authentication authentication){
        String jwtToken;

        String secret = env.getProperty(
                ApplicationConstants.JWT_SECRET_KEY,
                ApplicationConstants.JWT_SECRET_DEFAULT_VALUE
        );

        SecretKey secretKey = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));

        var fetchedUser = (JobPortalUser) authentication.getPrincipal();

        jwtToken = Jwts
                .builder()
                .issuer("Job Portal")       // يمثل الجهة التي أصدرت الـ Token
                .subject("JWT Token")       // يمثل موضوع الـ Token
                .claim("name", fetchedUser.getName())
                .claim("email", fetchedUser.getEmail())
                .claim("mobileNumber", fetchedUser.getMobileNumber())
                .claim(
                        "roles",
                        authentication
                                .getAuthorities()
                                .stream()
                                .map(GrantedAuthority::getAuthority)
                                .collect(Collectors.joining(","))
                )
                .issuedAt(new java.util.Date())       // وقت إنشاء التوكن
                .expiration(new java.util.Date((new java.util.Date()).getTime() + 24 * 60 * 60 * 1000))   // 24 hours وقت انتهاء التوكن
                .signWith(secretKey)       // إنشاء Signature
                .compact();                // إنشاء JWT النهائي

        return jwtToken;
    }
}

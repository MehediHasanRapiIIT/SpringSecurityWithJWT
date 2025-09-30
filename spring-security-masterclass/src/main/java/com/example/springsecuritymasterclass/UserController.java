package com.example.springsecuritymasterclass;


import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;
import java.util.Date;
import java.util.Map;

@RestController
@RequestMapping()
public class UserController {

    final private UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/signin")
    public ResponseEntity<Map<String, String>> signInUser(Map<String, String> user) {

        String username = user.get("username");
        //String username = "Mehedi";
        String jwttoken = generateWebToken(username);

        return  ResponseEntity.ok(Map.of("token", jwttoken));
    }

    private String generateWebToken(String username){
        ;
        return Jwts.builder()
                .setSubject(username)
                .setIssuedAt(new Date())
                .expiration(Date.from(Instant.now().plusSeconds(3600)))
                .signWith(Keys.hmacShaKeyFor("mySecretKey12345678901234567890123456789".getBytes()))
                .compact();
    }
}

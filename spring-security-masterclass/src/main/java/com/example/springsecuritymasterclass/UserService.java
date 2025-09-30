package com.example.springsecuritymasterclass;


import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class UserService {

    private Map<String, User> users;

    @PostConstruct
    public void init(){
        users = new HashMap<>(Map.of("gdhgfdhgf",User.builder()
                .username("Mehedi")
                .password("1234")
                .email("hasanrafi@gmail.com")
                .build()));
    }

    public Map<String,User> getUsers(){
        return users;
    }
}

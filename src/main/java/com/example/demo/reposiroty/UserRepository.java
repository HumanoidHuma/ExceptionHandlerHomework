package com.example.demo.reposiroty;

import com.example.demo.model.Authorities;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class UserRepository {
    private ConcurrentHashMap<String, String> userAccount = new ConcurrentHashMap();
    private ConcurrentHashMap<String, List<Authorities>> userAuthorities = new ConcurrentHashMap<>();

    public List<Authorities> getUserAuthorities(String user, String password) {
        if (!password.equals(userAccount.get(user))) {
            return new ArrayList<>();
        }

        return userAuthorities.getOrDefault(user + " " + password, new ArrayList<>());
    }

    public void setAuthorities(String name, String password, List<Authorities> authorities) {
        userAccount.put(name, password);

        userAuthorities.put(name + " " + password, authorities);

        System.out.println("AUTHORITIES ADDED");
    }
}
package com.example.demo.controller;

import com.example.demo.model.Authorities;
import org.springframework.web.bind.annotation.*;
import com.example.demo.service.AuthorizationService;

import java.util.List;

@RestController
@RequestMapping("/")
public class AuthorizationController {
    AuthorizationService service;

    public AuthorizationController(AuthorizationService service) {
        this.service = service;
    }

    @GetMapping("/authorize")
    public List<Authorities> getAuthorities(@RequestParam("user") String user, @RequestParam("password") String password) {
        return service.getAuthorities(user, password);
    }

    @PostMapping("/set/authorize")
    public void setAuthorizeIn(@RequestParam("user") String user, @RequestParam("password") String password, @RequestBody List<Authorities> authorities) {
        service.setAuthorities(user, password, authorities);
    }

}
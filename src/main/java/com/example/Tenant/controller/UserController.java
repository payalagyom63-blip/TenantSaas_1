package com.example.Tenant.controller;

import com.example.Tenant.Entity.User;
import com.example.Tenant.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/users")
    public ResponseEntity saveUser(@Valid @RequestBody User user){
        return ResponseEntity.ok(userService.saveUser(user));
    }
}

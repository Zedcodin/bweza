package com.example.Bweza.controller;

import com.example.Bweza.modal.LoginRequestBody;
import com.example.Bweza.modal.User;
import com.example.Bweza.service.auth.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("api/auth")
@RestController
public class Auth {

    @Autowired
    AuthService authService;

    @PostMapping("/login")
    public User login(@RequestBody LoginRequestBody loginRequestBody){

        User authUser = authService.authenticateUser(loginRequestBody);



        System.out.println(authUser);

        return authUser;
    }

    @PostMapping("/createAcount")
    public  User createUser(@RequestBody User user){

        User newUser = authService.createuser(user);
        return  newUser;
    }
}

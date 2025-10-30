package com.example.RolesAdmin.controller;



import com.example.RolesAdmin.entities.User;

import com.example.RolesAdmin.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/home")
public class HomeController {
    @Autowired
    private UserService userService;
    @GetMapping("/user")
    public List<User> getUser(){
        System.out.println("User printer");
        return userService.getUsers();
        /* User user = new User("id", "mohan", "asfd@gmail.com");

        String userId = user.getUserId();

        System.out.println("usersId :" + userId);

        return user; */
    }
    @GetMapping("/currentuser")
    public String getloggedinuser(Principal principal){
        System.out.println("current user");
        return principal.getName();


    }



}

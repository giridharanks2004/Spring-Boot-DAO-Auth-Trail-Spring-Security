package com.sectrail.sectrail.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sectrail.sectrail.Model.UserEntity;
import com.sectrail.sectrail.Service.UserService;

@RestController
@RequestMapping("/api")
public class UserController {
    
    @Autowired
    UserService userService;

    @GetMapping("/users/{username}")
    public UserEntity getUserByUsername(@PathVariable String username){
        return userService.getUserByUsername(username);
    }

    @PostMapping("/register")
    public UserEntity createUser(@RequestBody UserEntity user){
        return userService.createUser(user);
    }

    @GetMapping("/welcome")
    public String welcome(){
        return "welcome home";
    }


    
}

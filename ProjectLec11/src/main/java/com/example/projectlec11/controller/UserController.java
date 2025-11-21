package com.example.projectlec11.controller;

import com.example.projectlec11.dto.PostDto;
import com.example.projectlec11.dto.UserDto;
import com.example.projectlec11.services.impl.UserServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.awt.*;
import java.security.PublicKey;
import java.util.List;

@RestController
public class UserController {
    private UserServiceImpl userService;
    @Autowired
    public UserController(UserServiceImpl userService) {
        this.userService = userService;
    }


    @GetMapping("/users")
    public List<UserDto> getAllUsers(){
       return userService.getAllUsers();
    }
    @GetMapping("/users/posts")
    public List<UserDto> getAllUsersWithPosts(){
        return userService.getAllUsersWithPosts();
    }
    @GetMapping("/get/user/{id}")
    public UserDto getUserById(@PathVariable Long id){

        return userService.getUserById(id);
    }

    @PostMapping("/add/user")
    public UserDto createUser(@RequestBody UserDto userDto) {

        return userService.createUser(userDto) ;
    }

    @PutMapping("/update/user")
    public UserDto updateUser(@RequestBody UserDto userDto){
         return userService.updateUser(userDto);
    }

    @DeleteMapping("/delete/user/{id}")
    public void removeUser(@PathVariable Long id){
        userService.deleteUser(id);
    }

}

package com.sprbt.controllers;

import com.sprbt.entity.UserEntity;
import com.sprbt.services.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/saveUser")
    public UserEntity saveUser(@RequestBody UserEntity user){
        return userService.saveUser(user);
    }
    @GetMapping("/getUsers")
    public List<UserEntity> getUsers(){
        return userService.getUsers();
    }
    @DeleteMapping("/deleteUser/{id}")
    public String deleteUser(@PathVariable Integer id){
        return userService.deleteUser(id);
    }
}

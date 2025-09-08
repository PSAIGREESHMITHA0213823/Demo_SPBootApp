package com.basic.demo_spbootapp.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.basic.demo_spbootapp.model.User;
import com.basic.demo_spbootapp.service.UserService;

@RestController
@RequestMapping("/api/user")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping  // Used for saving user
    public User saveUser(@RequestBody User model) {
        return userService.saveUser(model);
    }

    @GetMapping
    public List<User> getAll() {
        return userService.getAll();
    }

    @GetMapping("/{id}")
    public User getUserById(@PathVariable Long id) {
        return userService.getUserById(id);
    }
}

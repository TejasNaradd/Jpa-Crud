package com.jpa.jpademo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {
    private UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public UserClassSpringBoot createUser(@RequestBody UserClassSpringBoot user) {
        return userService.createUser(user);
    }

    @GetMapping
    public List<UserClassSpringBoot> findAll() {
        return userService.getAllUsers();
    }

    @GetMapping("/{id}")
    public UserClassSpringBoot findById(@PathVariable Long id) {
        return userService.getUserbyId(id);
    }

    @PutMapping("/{id}")
    public UserClassSpringBoot updateUser(@PathVariable Long id, @RequestBody UserClassSpringBoot user) {
        return userService.updateUser(id,user);
    }

    @DeleteMapping("/{id}")
    public String deleteUserById(@PathVariable Long id) {
        return userService.deleteUserById(id);
    }
}

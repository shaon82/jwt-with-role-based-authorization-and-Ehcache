package com.shaon.e_commerce.controller;


import com.shaon.e_commerce.model.Users;
import com.shaon.e_commerce.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {

    private final UserService userService;


    public UserController(UserService userService) {
        this.userService = userService;
    }


    @GetMapping("/all")
    @PreAuthorize("hasRole('ADMIN')")
    public List<Users> getAllUsers() {
        return userService.getAllUsers();
    }

    @PostMapping("/register-user")
    public ResponseEntity<Users> registerUser(@RequestBody Users users) {
        return userService.registerUser(users);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public Users getUserById(Long id) {
        return userService.getUserById(id);
    }

    @DeleteMapping("/delete/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public void deleteUser(Long id) {
        userService.deleteUser(id);
    }

    @PutMapping("/update/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public Users updateUser(@PathVariable Long id,
                            @RequestBody Users users) {
        return userService.updateUser(id, users);
    }
}

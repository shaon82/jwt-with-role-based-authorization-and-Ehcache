package com.shaon.e_commerce.service;


import com.shaon.e_commerce.model.Role;
import com.shaon.e_commerce.model.Users;
import com.shaon.e_commerce.repository.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;

    private final BCryptPasswordEncoder passwordEncoder;

    private final RoleService roleService;

    public UserService(UserRepository userRepository, BCryptPasswordEncoder passwordEncoder, RoleService roleService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.roleService = roleService;
    }


    public List<Users> getAllUsers() {
        return userRepository.findAll();
    }

    public ResponseEntity<Users> registerUser(Users users){
        Role customerRole = roleService.findByRoleName("CUSTOMER");
        if (customerRole != null) {
            users.setRoles(List.of(customerRole));
        } else {
            throw new RuntimeException("Role 'CUSTOMER' not found");
        }
        users.setPassword(passwordEncoder.encode(users.getPassword()));
        return ResponseEntity.ok(userRepository.save(users));
    }


    public Users getUserById(Long id) {
        return userRepository.findById(id).orElse(null);
    }

    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }

    public Users updateUser(Long id, Users users) {
        if (userRepository.existsById(id)) {
            users.setId(id);
            return userRepository.save(users);
        }
        return null;
    }


}

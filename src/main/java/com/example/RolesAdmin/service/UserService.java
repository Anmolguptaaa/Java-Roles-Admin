package com.example.RolesAdmin.service;


import com.example.RolesAdmin.entities.Role;
import com.example.RolesAdmin.entities.User;
import com.example.RolesAdmin.repositories.RoleRepo;
import com.example.RolesAdmin.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

//@Component
@Service
public class UserService {

    @Autowired
    private RoleRepo roleRepo;
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public List<User> getUsers(){
        System.out.println(" get something");
        return userRepository.findAll();
    }
    /* public User createUser(User user){
        // 1. Fetch role entity from DB by name
        Role role = roleRepo.findByName(user.getRole().getName())
                .orElseThrow(() -> new RuntimeException("Role not found"));

        // 2. Assign role to user
        user.setRole(role);

        // 3. Encode password
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        // 4. Save user
        return userRepository.save(user);
    } */


    public User createUser(User user){
        // Fetch role from DB
        if (user.getRole() != null && user.getRole().getName() != null) {
            Role role = roleRepo.findByName(user.getRole().getName())
                    .orElseThrow(() -> new RuntimeException("Role not found"));
            user.setRole(role);
        } else {
            // Default role (optional)
            Role defaultRole = roleRepo.findByName("user")
                    .orElseThrow(() -> new RuntimeException("Default Role not found"));
            user.setRole(defaultRole);
        }

        // Encode password
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return userRepository.save(user);
    }

}

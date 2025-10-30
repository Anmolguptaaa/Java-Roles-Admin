package com.example.RolesAdmin.service;

import com.example.RolesAdmin.entities.Role;
import com.example.RolesAdmin.entities.User;
import com.example.RolesAdmin.repositories.RoleRepo;
import com.example.RolesAdmin.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RoleService {
    @Autowired
    private RoleRepo roleRepo;
    @Autowired
    private UserRepository userRepository;

    public Role createrole(Role role){
        return roleRepo.save(role);
    }
    public User assignroletouser(Long id,Long user_id){
        User user= userRepository.findById(user_id).orElseThrow(() -> new RuntimeException("User not found"));
        Role role = roleRepo.findById(id).orElseThrow(() -> new RuntimeException("Role not found"));
        user.setRole(role);
        return userRepository.save(user);
    }
}

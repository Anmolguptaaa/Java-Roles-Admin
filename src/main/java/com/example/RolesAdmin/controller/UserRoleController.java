package com.example.RolesAdmin.controller;

import com.example.RolesAdmin.dto.UserRoleDTO;
import com.example.RolesAdmin.entities.Role;
import com.example.RolesAdmin.entities.User;
import com.example.RolesAdmin.service.RoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/app")
public class UserRoleController {
    @Autowired
    private RoleService roleService;
    @PostMapping("/create-role")
    public Role createRole(@RequestBody Role role){
        System.out.println("api called");
        return roleService.createrole(role);
    }
    @PutMapping("/update-role")
    public User updateRole(@RequestBody UserRoleDTO userRoleDTO){
         System.out.println("Update api called");
         return roleService.assignroletouser(userRoleDTO.getId(),userRoleDTO.getUser_id());
     }
}

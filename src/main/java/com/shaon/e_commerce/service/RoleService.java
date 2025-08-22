package com.shaon.e_commerce.service;


import com.shaon.e_commerce.model.Role;
import com.shaon.e_commerce.repository.RoleRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoleService {

    private final RoleRepository roleService;

    public RoleService(RoleRepository roleService) {
        this.roleService = roleService;
    }


    public List<Role> getAllRoles() {
        return roleService.findAll();
    }


    public Role saveRole(Role role) {
        return roleService.save(role);
    }

    public Role getRoleById(Long id) {
        return roleService.findById(id).orElse(null);
    }

    public void deleteRole(Long id) {
        roleService.deleteById(id);
    }

    public Role updateRole(Long id, Role role) {
        if (roleService.existsById(id)) {
            role.setId(id);
            return roleService.save(role);
        }
        return null;
    }

    public Role findByRoleName(String customer) {
        return roleService.findAll().stream()
                .filter(role -> role.getRoleName().equalsIgnoreCase(customer))
                .findFirst()
                .orElse(null);
    }
}

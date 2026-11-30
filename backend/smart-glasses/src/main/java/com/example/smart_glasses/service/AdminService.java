package com.example.smart_glasses.service;

import com.example.smart_glasses.ResourceNotFoundException;
import com.example.smart_glasses.DuplicateResourceException;
import com.example.smart_glasses.entity.Admin;
import com.example.smart_glasses.repository.AdminRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AdminService {

    private final AdminRepository adminRepository;
    private final PasswordEncoder passwordEncoder;

    public AdminService(
            AdminRepository adminRepository,
            PasswordEncoder passwordEncoder) {

        this.adminRepository = adminRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public List<Admin> getAllAdmins() {
        return adminRepository.findAll();
    }

    public Optional<Admin> getAdminById(Integer id) {
        return adminRepository.findById(id);
    }

    public Optional<Admin> getAdminByUsername(String username) {
        return adminRepository.findByUsername(username);
    }

    public Admin saveAdmin(Admin admin) {

        if (adminRepository.existsByUsername(admin.getUsername())) {
            throw new DuplicateResourceException("Username is already in use.");
        }

        // Encode the password once before saving it.
        admin.setPasswordHash(
                passwordEncoder.encode(admin.getPasswordHash()));

        // The client cannot choose the admin role.
        admin.setRole("ADMIN");

        return adminRepository.save(admin);
    }

    public void deleteAdmin(Integer id) {

        if (!adminRepository.existsById(id)) {
            throw new ResourceNotFoundException(
                    "Admin not found with id: " + id);
        }

        adminRepository.deleteById(id);
    }
}
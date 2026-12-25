package com.techmasters.student.Mgntsys.services;

import com.techmasters.student.Mgntsys.models.Admin;
import com.techmasters.student.Mgntsys.repositories.AdminRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AdminService {

    private final AdminRepository adminRepository;

    public AdminService(AdminRepository adminRepository) {
        this.adminRepository = adminRepository;
    }

    // CREATE ADMIN
    public Admin createAdmin(Admin admin) {
        if (adminRepository.existsByEmail(admin.getEmail())) {
            throw new RuntimeException("Admin email already exists: " + admin.getEmail());
        }
        return adminRepository.save(admin);
    }

    // GET ADMIN BY ID
    public Admin getAdminById(Long id) {
        Optional<Admin> admin = adminRepository.findById(id);
        if (admin.isEmpty()) {
            throw new RuntimeException("Admin not found with ID: " + id);
        }
        return admin.get();
    }

    // GET ALL ADMINS
    public List<Admin> getAllAdmins() {
        return adminRepository.findAll();
    }

    // UPDATE
    public Admin updateAdmin(Long id, Admin updated) {
        Admin existing = getAdminById(id);

        existing.setFullName(updated.getFullName());
        existing.setEmail(updated.getEmail());
        existing.setPhone(updated.getPhone());
        existing.setActive(updated.getActive());

        return adminRepository.save(existing);
    }

    // SOFT DELETE
    public void deleteAdmin(Long id) {
        Admin admin = getAdminById(id);
        admin.setActive(false);
        adminRepository.save(admin);
    }
}

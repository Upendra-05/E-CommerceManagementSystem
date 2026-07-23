package mypackage.service;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import mypackage.entity.Admin;
import mypackage.repo.AdminRepo;

@Service
public class AdminService {

    @Autowired
    private AdminRepo adminRepo;

    public Admin saveAdmin(Admin admin) 
    {
        return adminRepo.save(admin);
    }

    public List<Admin> getAllAdmins() 
    {
        return adminRepo.findAll();
    }

    public Admin getAdminById(Long id) 
    {
        return adminRepo.findById(id).orElse(null);
    }

    public Admin login(String email) 
    {
        return adminRepo.findByEmail(email);
    }
}
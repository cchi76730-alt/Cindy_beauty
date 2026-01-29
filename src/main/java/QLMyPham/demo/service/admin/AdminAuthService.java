package QLMyPham.demo.service.admin;

import QLMyPham.demo.entity.Admin;
import QLMyPham.demo.repository.AdminRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AdminAuthService {

    @Autowired
    private AdminRepository adminRepository;

    public Admin login(String username, String password) {
        Admin admin = adminRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Admin not found"));

        if (!admin.getPassword().equals(password)) {
            throw new RuntimeException("Wrong password");
        }

        if (admin.getActive() == null || !admin.getActive()) {
    throw new RuntimeException("Admin is disabled");
}


        return admin;
    }
}

package QLMyPham.demo.controller.admin;

import QLMyPham.demo.dto.admin.AdminLoginRequest;
import QLMyPham.demo.dto.admin.AdminLoginResponse;
import QLMyPham.demo.entity.Admin;
import QLMyPham.demo.service.admin.AdminAuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/admin/auth")
public class AdminAuthController {

    @Autowired
    private AdminAuthService adminAuthService;

    @PostMapping("/login")
public ResponseEntity<?> login(@RequestBody AdminLoginRequest request) {

    Admin admin = adminAuthService.login(
            request.getUsername(),
            request.getPassword()
    );

    AdminLoginResponse response =
            new AdminLoginResponse(admin.getId(), admin.getUsername());

    return ResponseEntity.ok(response);
}

}

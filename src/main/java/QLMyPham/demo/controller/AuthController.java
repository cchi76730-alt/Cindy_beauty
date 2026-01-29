package QLMyPham.demo.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.beans.factory.annotation.Autowired;

import QLMyPham.demo.service.UserService;
import QLMyPham.demo.dto.*;
import QLMyPham.demo.entity.User;

@RestController
@RequestMapping("/api/auth")

public class AuthController {

    @Autowired
    private UserService service;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest req) {
        User u = service.register(req);
        if (u == null)
            return ResponseEntity.badRequest().body("Username đã tồn tại");
        return ResponseEntity.ok(u);
    }

    @PostMapping("/login")
public ResponseEntity<?> login(@RequestBody LoginRequest req) {
    User u = service.login(req);
    if (u == null) {
        return ResponseEntity
            .status(HttpStatus.UNAUTHORIZED)
            .body("Sai tài khoản hoặc mật khẩu");
    }
    return ResponseEntity.ok(u);
}

}

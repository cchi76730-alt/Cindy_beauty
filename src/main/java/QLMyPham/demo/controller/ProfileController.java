package QLMyPham.demo.controller;

import QLMyPham.demo.dto.ChangePasswordRequest;
import QLMyPham.demo.entity.User;
import QLMyPham.demo.repository.UserRepository;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/profile")
@CrossOrigin  // ✅ THÊM CORS
public class ProfileController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public ProfileController(UserRepository userRepository,
                             PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/change-password")
    public ResponseEntity<?> changePassword(
            @Valid @RequestBody ChangePasswordRequest request
    ) {
        try {
            // ✅ Kiểm tra userId không null
            if (request.getUserId() == null) {
                Map<String, String> error = new HashMap<>();
                error.put("message", "userId không được để trống");
                return ResponseEntity.badRequest().body(error);
            }

            // ✅ Tìm user
            User user = userRepository.findById(request.getUserId())
                    .orElseThrow(() -> new RuntimeException("User không tồn tại"));

            // ✅ Kiểm tra mật khẩu cũ
            if (!passwordEncoder.matches(request.getOldPassword(), user.getPassword())) {
                Map<String, String> error = new HashMap<>();
                error.put("message", "Mật khẩu cũ không đúng");
                return ResponseEntity.badRequest().body(error);
            }

            // ✅ Cập nhật mật khẩu mới
            user.setPassword(passwordEncoder.encode(request.getNewPassword()));
            userRepository.save(user);

            // ✅ Trả về success message
            Map<String, String> response = new HashMap<>();
            response.put("message", "Đổi mật khẩu thành công");
            return ResponseEntity.ok(response);

        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("message", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }

    // ✅ THÊM endpoint lấy stats (nếu chưa có)
    @GetMapping("/stats/{userId}")
    public ResponseEntity<?> getUserStats(@PathVariable Long userId) {
        Map<String, Object> stats = new HashMap<>();
        stats.put("orders", 5);
        stats.put("favorites", 12);
        stats.put("rating", 4.8);
        return ResponseEntity.ok(stats);
    }
}


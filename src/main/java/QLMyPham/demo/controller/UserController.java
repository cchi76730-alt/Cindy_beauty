package QLMyPham.demo.controller;

import QLMyPham.demo.dto.UserStatsResponse;
import QLMyPham.demo.entity.User;
import QLMyPham.demo.repository.UserRepository;
import QLMyPham.demo.service.UserService;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.*;

@RestController
@RequestMapping("/api/users")
@CrossOrigin
public class UserController {

    private final UserRepository userRepository;
    private final UserService userService;

    public UserController(
            UserRepository userRepository,
            UserService userService
    ) {
        this.userRepository = userRepository;
        this.userService = userService; // ✅ BẮT BUỘC
    }

    @PutMapping(
        value = "/{id}",
        consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public ResponseEntity<?> updateProfile(
            @PathVariable Long id,
            @RequestParam(required = false) String username,
            @RequestParam(required = false) String email,
            @RequestParam(required = false) String phone,
            @RequestParam(required = false) MultipartFile avatar
    ) throws IOException {

        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (username != null) user.setUsername(username);
        if (email != null) user.setEmail(email);
        if (phone != null) user.setPhone(phone);

        if (avatar != null && !avatar.isEmpty()) {
            String fileName = System.currentTimeMillis() + "_" + avatar.getOriginalFilename();
            Path uploadDir = Paths.get("uploads/avatars");

            if (!Files.exists(uploadDir)) {
                Files.createDirectories(uploadDir);
            }

            Files.copy(
                avatar.getInputStream(),
                uploadDir.resolve(fileName),
                StandardCopyOption.REPLACE_EXISTING
            );

            user.setAvatar("/uploads/avatars/" + fileName);
        }

        userRepository.save(user);
        return ResponseEntity.ok(user);
    }

    @GetMapping("/{id}/stats")
    public UserStatsResponse getUserStats(@PathVariable Long id) {
        return userService.getUserStats(id);
    }
}

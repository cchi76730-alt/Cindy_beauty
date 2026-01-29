package QLMyPham.demo.service;

import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import QLMyPham.demo.dto.LoginRequest;
import QLMyPham.demo.dto.RegisterRequest;
import QLMyPham.demo.dto.UserStatsResponse;
import QLMyPham.demo.entity.User;
import QLMyPham.demo.repository.OrderRepository;
import QLMyPham.demo.repository.UserRepository;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final OrderRepository orderRepository;
    private final PasswordEncoder passwordEncoder;

    /* ================= LOGIN ================= */
    public User login(LoginRequest request) {
        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new RuntimeException("User không tồn tại"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Sai mật khẩu");
        }

        return user;
    }

    /* ================= REGISTER ================= */
    public User register(RegisterRequest request) {
        if (userRepository.findByUsername(request.getUsername()).isPresent()) {
            throw new RuntimeException("Username already exists");
        }

        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setEmail(request.getEmail());
        user.setRole("USER");

        return userRepository.save(user);
    }

    /* ================= USER STATS ================= */
    public UserStatsResponse getUserStats(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        long totalOrders = orderRepository.countByUser(user);
        double totalSpent = orderRepository.sumTotalPriceByUser(user);

        return new UserStatsResponse(totalOrders, totalSpent);
    }
}

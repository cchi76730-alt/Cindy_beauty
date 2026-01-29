package QLMyPham.demo.controller.admin;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import QLMyPham.demo.repository.OrderRepository;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "*")
public class AdminDashboardController {

    private final OrderRepository orderRepository;

    public AdminDashboardController(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @GetMapping("/dashboard")
    public ResponseEntity<?> dashboard() {
        Map<String, Object> data = new HashMap<>();

        long totalOrders = orderRepository.count();
        long pendingOrders = orderRepository.countByStatus("PENDING");

        data.put("totalOrders", totalOrders);
        data.put("pendingOrders", pendingOrders);

        return ResponseEntity.ok(data);
    }
}

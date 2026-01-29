package QLMyPham.demo.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import QLMyPham.demo.dto.OrderRequest;
import QLMyPham.demo.entity.Order;
import QLMyPham.demo.repository.OrderRepository;
import QLMyPham.demo.service.OrderService;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class OrderController {

    private final OrderService orderService;
    private final OrderRepository orderRepository;

    // ✅ TẠO ĐƠN
    @PostMapping
    public Order createOrder(@RequestBody OrderRequest request) {
        return orderService.createOrder(request);
    }

    // ✅ LẤY ĐƠN THEO USER ID (FIX LỖI 404)
    @GetMapping("/user/{userId}")
    public List<Order> getOrdersByUser(@PathVariable Long userId) {
        return orderRepository.findByUserId(userId);
    }
}

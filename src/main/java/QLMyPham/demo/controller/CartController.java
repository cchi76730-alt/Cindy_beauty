package QLMyPham.demo.controller;

import QLMyPham.demo.entity.Order;
import QLMyPham.demo.entity.OrderItem;
import QLMyPham.demo.entity.Product;
import QLMyPham.demo.entity.User;
import QLMyPham.demo.repository.OrderItemRepository;
import QLMyPham.demo.repository.OrderRepository;
import QLMyPham.demo.repository.ProductRepository;
import QLMyPham.demo.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
@CrossOrigin
public class CartController {

    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;

    // ===============================
    // 🛒 THÊM VÀO GIỎ HÀNG
    // ===============================
    @PostMapping("/add")
    public ResponseEntity<?> addToCart(
            @RequestParam Long userId,
            @RequestParam Long productId,
            @RequestParam Integer quantity
    ) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User không tồn tại"));

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product không tồn tại"));

        // LẤY ĐƠN GIỎ HÀNG (CHƯA THANH TOÁN)
        Order cart = orderRepository.findCartByUser(user)
                .orElseGet(() -> {
                    Order o = new Order();
                    o.setUser(user);
                    o.setCreatedAt(LocalDateTime.now());
                    return orderRepository.save(o);
                });

        OrderItem item = orderItemRepository
                .findByOrderAndProduct(cart, product)
                .orElse(null);

        if (item == null) {
            item = new OrderItem();
            item.setOrder(cart);
            item.setProduct(product);
            item.setQuantity(quantity);
            item.setPrice(product.getPrice());
        } else {
            item.setQuantity(item.getQuantity() + quantity);
        }

        orderItemRepository.save(item);
        return ResponseEntity.ok(cart);
    }

    // ===============================
    // 📦 LẤY GIỎ HÀNG
    // ===============================
    @GetMapping("/{userId}")
    public ResponseEntity<?> getCart(@PathVariable Long userId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User không tồn tại"));

        return ResponseEntity.ok(
                orderRepository.findCartByUser(user).orElse(null)
        );
    }

    // ===============================
    // 🧾 DANH SÁCH ĐƠN ĐÃ ĐẶT
    // ===============================
    @GetMapping("/orders/{userId}")
    public ResponseEntity<?> getOrders(@PathVariable Long userId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User không tồn tại"));

        List<Order> orders = orderRepository.findOrdersByUser(user);
        return ResponseEntity.ok(orders);
    }

    // ===============================
    // ❌ XOÁ SẢN PHẨM KHỎI GIỎ
    // ===============================
    @DeleteMapping("/item/{itemId}")
    public void removeItem(@PathVariable Long itemId) {
        orderItemRepository.deleteById(itemId);
    }
}

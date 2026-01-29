package QLMyPham.demo.service.admin;

import QLMyPham.demo.dto.admin.OrderUpdateRequest;
import QLMyPham.demo.entity.Order;
import QLMyPham.demo.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminOrderService {

    @Autowired
    private OrderRepository orderRepository;

    // 1. Lấy tất cả đơn
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    // 2. Lấy đơn theo trạng thái
    public List<Order> getOrdersByStatus(String status) {
        return orderRepository.findByStatus(status);
    }

    // 3. Lấy chi tiết đơn
    public Order getOrderById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));
    }

    // 4. Xác nhận đơn hàng (PENDING -> CONFIRMED) ✅ DÙNG CHO NÚT BẤM
    public Order confirmOrder(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        if (!"PENDING".equals(order.getStatus())) {
            throw new RuntimeException("Order already confirmed");
        }

        order.setStatus("CONFIRMED");
        return orderRepository.save(order);
    }

    // 5. (OPTIONAL) Update status nếu bạn vẫn muốn dùng
    public Order updateOrderStatus(Long id, OrderUpdateRequest request) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        order.setStatus(request.getStatus());
        return orderRepository.save(order);
    }
}

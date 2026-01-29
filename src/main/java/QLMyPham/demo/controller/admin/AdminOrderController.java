package QLMyPham.demo.controller.admin;

import QLMyPham.demo.entity.Order;
import QLMyPham.demo.service.admin.AdminOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/orders")
@CrossOrigin(origins = "*")
public class AdminOrderController {

    @Autowired
    private AdminOrderService adminOrderService;

    // ✅ Lấy tất cả đơn hàng
    @GetMapping
    public List<Order> getAllOrders() {
        return adminOrderService.getAllOrders();
    }

    // ✅ LẤY ĐƠN HÀNG THEO ID (FIX LỖI 404)
    @GetMapping("/{id}")
    public Order getOrderById(@PathVariable Long id) {
        return adminOrderService.getOrderById(id);
    }

    // ✅ Xác nhận đơn hàng (nhấn nút)
    @PutMapping("/{id}/confirm")
public Order confirmOrder(@PathVariable Long id) {
    return adminOrderService.confirmOrder(id);
}


}

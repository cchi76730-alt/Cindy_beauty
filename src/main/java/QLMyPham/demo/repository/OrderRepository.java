package QLMyPham.demo.repository;

import java.time.LocalDateTime;
import java.util.List;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import QLMyPham.demo.entity.Order;
import QLMyPham.demo.entity.User;

public interface OrderRepository extends JpaRepository<Order, Long> {

    Optional<Order> findByUserAndStatus(User user, String status);
List<Order> findTop5ByStatusOrderByCreatedAtDesc(String status);

    List<Order> findByStatus(String status);

    Long countByStatus(String status);

    // ===== DASHBOARD =====

    // Tổng doanh thu (chỉ tính đơn COMPLETED)
    @Query("""
        SELECT COALESCE(SUM(o.totalPrice), 0)
        FROM Order o
        WHERE o.status = 'COMPLETED'
    """)
    Double getTotalRevenue();

    // Đếm đơn chờ xử lý
    @Query("""
        SELECT COUNT(o)
        FROM Order o
        WHERE o.status = 'PENDING'
    """)
    Long countPendingOrders();

    // Doanh thu từ thời điểm X
    @Query("""
        SELECT COALESCE(SUM(o.totalPrice), 0)
        FROM Order o
        WHERE o.status = 'COMPLETED'
          AND o.createdAt >= :from
    """)
    Double sumRevenueFrom(LocalDateTime from);

    long countByUser(User user);

    @Query("SELECT COALESCE(SUM(o.totalPrice), 0) FROM Order o WHERE o.user = :user")
    Double sumTotalPriceByUser(@Param("user") User user);

    List<Order> findByUserId(Long userId);

    // ================= GIỎ HÀNG & ĐƠN HÀNG USER =================

// Giỏ hàng (status = 'CART')
@Query("SELECT o FROM Order o WHERE o.user = :user AND o.status = 'CART'")
Optional<Order> findCartByUser(@Param("user") User user);

// Lịch sử đơn hàng (KHÔNG phải CART)
@Query("SELECT o FROM Order o WHERE o.user = :user AND o.status <> 'CART'")
List<Order> findOrdersByUser(@Param("user") User user);

}

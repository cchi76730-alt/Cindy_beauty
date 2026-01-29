package QLMyPham.demo.repository;

import QLMyPham.demo.entity.Order;
import QLMyPham.demo.entity.OrderItem;
import QLMyPham.demo.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {

    Optional<OrderItem> findByOrderAndProduct(Order order, Product product);
}

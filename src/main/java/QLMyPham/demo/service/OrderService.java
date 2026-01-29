package QLMyPham.demo.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import QLMyPham.demo.dto.OrderRequest;
import QLMyPham.demo.dto.OrderItemRequest;
import QLMyPham.demo.entity.*;
import QLMyPham.demo.repository.*;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;

    public Order createOrder(OrderRequest request) {

        Order order = new Order();
        order.setCustomerName(request.getCustomerName());
        order.setPhone(request.getPhone());
        order.setAddress(request.getAddress());
        order.setTotalPrice(request.getTotalPrice());

        List<OrderItem> items = new ArrayList<>();

        for (OrderItemRequest dto : request.getItems()) {
            Product product = productRepository.findById(dto.getProductId())
                    .orElseThrow(() -> new RuntimeException("Product not found"));

            OrderItem item = new OrderItem();
            item.setProduct(product);
            item.setQuantity(dto.getQuantity());
            item.setPrice(product.getPrice());
            item.setOrder(order);

            items.add(item);
        }

        order.setItems(items);

        return orderRepository.save(order);
    }
}

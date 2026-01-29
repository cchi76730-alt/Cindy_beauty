package QLMyPham.demo.service.admin;

import QLMyPham.demo.dto.admin.DashboardResponse;
import QLMyPham.demo.repository.OrderRepository;
import QLMyPham.demo.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Service
public class AdminDashboardService {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private OrderRepository orderRepository;

    public DashboardResponse getDashboard() {
        DashboardResponse res = new DashboardResponse();

        res.setTotalProducts(productRepository.count());
        res.setTotalOrders(orderRepository.count());
        res.setPendingOrders(orderRepository.countByStatus("PENDING"));

        // Doanh thu hôm nay
        LocalDateTime startToday = LocalDate.now().atStartOfDay();
        res.setTodayRevenue(
                orderRepository.sumRevenueFrom(startToday) != null
                        ? orderRepository.sumRevenueFrom(startToday)
                        : 0.0
        );

        // Doanh thu tháng
        LocalDateTime startMonth = LocalDate.now()
                .withDayOfMonth(1)
                .atStartOfDay();
        res.setMonthRevenue(
                orderRepository.sumRevenueFrom(startMonth) != null
                        ? orderRepository.sumRevenueFrom(startMonth)
                        : 0.0
        );

        return res;
    }
}

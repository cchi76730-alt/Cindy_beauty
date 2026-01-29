package QLMyPham.demo.dto.admin;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DashboardResponse {

    private long totalProducts;
    private long totalOrders;
    private long pendingOrders;

    private Double todayRevenue;
    private Double monthRevenue;
}

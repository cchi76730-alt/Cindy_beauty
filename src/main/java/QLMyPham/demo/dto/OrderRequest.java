package QLMyPham.demo.dto;

import lombok.Data;
import java.util.List;

@Data
public class OrderRequest {

    private String customerName;
    private String phone;
    private String address;
    private Double totalPrice;
    private List<OrderItemRequest> items;
    private Long userId;

}

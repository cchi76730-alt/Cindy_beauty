package QLMyPham.demo.dto.admin;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateProductRequest {
    private String name;
    private Double price;
    private Integer stock;
    private String image;
    private Long categoryId;
}


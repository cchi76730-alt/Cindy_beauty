package QLMyPham.demo.dto.admin;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class InventoryDTO {
    private Long id;
    private String name;
    private Integer stock;
}

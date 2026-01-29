package QLMyPham.demo.service.admin;

import QLMyPham.demo.dto.admin.InventoryDTO;
import QLMyPham.demo.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InventoryService {

    private final ProductRepository productRepository;

    public InventoryService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<InventoryDTO> getInventory() {
        return productRepository.getInventory();
    }
}

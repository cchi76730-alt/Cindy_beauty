package QLMyPham.demo.controller.admin;

import QLMyPham.demo.dto.admin.InventoryDTO;
import QLMyPham.demo.service.admin.InventoryService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin("*")
public class InventoryController {

    private final InventoryService inventoryService;

    public InventoryController(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    @GetMapping("/inventory")
    public List<InventoryDTO> getInventory() {
        return inventoryService.getInventory();
    }
}

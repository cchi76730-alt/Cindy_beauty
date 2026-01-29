package QLMyPham.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import QLMyPham.demo.entity.Product;
import QLMyPham.demo.dto.admin.InventoryDTO;
import QLMyPham.demo.entity.Category;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {

    List<Product> findByNameContainingIgnoreCase(String name);

    List<Product> findByCategory(Category category);

    List<Product> findByCategory_Name(String name);

    List<Product> findByFeaturedTrue();

    List<Product> findByActiveTrue(); // ✅ BẮT BUỘC

    // ✅ INVENTORY (ADMIN)
    @Query("""
        SELECT new QLMyPham.demo.dto.admin.InventoryDTO(
            p.id,
            p.name,
            p.stock
        )
        FROM Product p
        WHERE p.active = true
    """)
    List<InventoryDTO> getInventory();
}

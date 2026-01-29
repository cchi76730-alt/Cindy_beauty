// src/main/java/QLMyPham/demo/controller/ProductController.java
package QLMyPham.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import QLMyPham.demo.entity.Product;
import QLMyPham.demo.entity.Category;
import QLMyPham.demo.service.CategoryService;
import QLMyPham.demo.service.ProductService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins = "*")
public class ProductController {

    @Autowired
    private ProductService service;

    @Autowired
    private CategoryService categoryService;

    /* =========================
       GET ALL
    ========================== */
    @GetMapping
    public List<Product> getAllProducts() {
        return service.findAll();
    }

    /* =========================
       GET BY ID
    ========================== */
    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable Long id) {
        return service.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /* =========================
       ⭐ SẢN PHẨM NỔI BẬT
    ========================== */
    @GetMapping("/featured")
    public List<Product> getFeaturedProducts() {
        return service.getFeaturedProducts();
    }

    /* =========================
       SEARCH
    ========================== */
    @GetMapping("/search")
    public List<Product> searchProducts(@RequestParam String q) {
        return service.searchByName(q);
    }

    /* =========================
       CREATE
    ========================== */
    @PostMapping
    public ResponseEntity<?> createProduct(@RequestBody Product product) {
        if (product.getCategory() == null || product.getCategory().getId() == null) {
            return ResponseEntity.badRequest().body("Category is required");
        }

        Optional<Category> categoryOpt =
                categoryService.getCategoryById(product.getCategory().getId());

        if (categoryOpt.isEmpty()) {
            return ResponseEntity.badRequest().body("Category not found");
        }

        product.setCategory(categoryOpt.get());
        Product savedProduct = service.save(product);
        return ResponseEntity.ok(savedProduct);
    }

    /* =========================
       UPDATE
    ========================== */
    @PutMapping("/{id}")
    public ResponseEntity<?> updateProduct(
            @PathVariable Long id,
            @RequestBody Product product
    ) {
        Optional<Product> existingOpt = service.findById(id);
        if (existingOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        if (product.getCategory() == null || product.getCategory().getId() == null) {
            return ResponseEntity.badRequest().body("Category is required");
        }

        Optional<Category> categoryOpt =
                categoryService.getCategoryById(product.getCategory().getId());

        if (categoryOpt.isEmpty()) {
            return ResponseEntity.badRequest().body("Category not found");
        }

        Product existing = existingOpt.get();
        existing.setName(product.getName());
        existing.setPrice(product.getPrice());
        existing.setImage(product.getImage());
        existing.setStock(product.getStock());
        existing.setCategory(categoryOpt.get());
        existing.setFeatured(product.getFeatured()); // ⭐ CẬP NHẬT NỔI BẬT

        return ResponseEntity.ok(service.save(existing));
    }

    /* =========================
       ⭐ BẬT / TẮT NỔI BẬT
    ========================== */
    @PutMapping("/{id}/featured")
    public ResponseEntity<?> setFeatured(
            @PathVariable Long id,
            @RequestParam Boolean featured
    ) {
        Optional<Product> opt = service.findById(id);
        if (opt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Product product = opt.get();
        product.setFeatured(featured);
        service.save(product);

        return ResponseEntity.ok(product);
    }

    /* =========================
       DELETE
    ========================== */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
        if (service.findById(id).isPresent()) {
            service.delete(id);
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }
}

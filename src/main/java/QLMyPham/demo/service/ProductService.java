// src/main/java/QLMyPham/demo/service/ProductService.java
package QLMyPham.demo.service;

import QLMyPham.demo.entity.Product;
import QLMyPham.demo.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    /* =========================
       BASIC CRUD
    ========================== */
    public List<Product> findAll() {
        return productRepository.findAll();
    }

    public Optional<Product> findById(Long id) {
        return productRepository.findById(id);
    }

    public Product save(Product product) {
        return productRepository.save(product);
    }

    public void delete(Long id) {
        productRepository.deleteById(id);
    }

    public List<Product> searchByName(String keyword) {
        return productRepository.findAll()
                .stream()
                .filter(p -> p.getName().toLowerCase().contains(keyword.toLowerCase()))
                .toList();
    }

    /* =========================
       ⭐ FEATURED PRODUCTS
    ========================== */
    public List<Product> getFeaturedProducts() {
        return productRepository.findByFeaturedTrue();
    }
}

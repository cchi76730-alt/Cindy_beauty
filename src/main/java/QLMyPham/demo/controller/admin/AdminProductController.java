package QLMyPham.demo.controller.admin;

import QLMyPham.demo.dto.admin.CreateProductRequest;
import QLMyPham.demo.entity.Category;
import QLMyPham.demo.entity.Product;
import QLMyPham.demo.repository.CategoryRepository;
import QLMyPham.demo.repository.ProductRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/products")
@CrossOrigin
public class AdminProductController {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    // ================== GET ALL ==================
    @GetMapping
public List<Product> getAll() {
    return productRepository.findByActiveTrue();
}


    // ================== CREATE ==================
    @PostMapping
public Product create(@RequestBody CreateProductRequest req) {

    System.out.println(">>> CREATE PRODUCT REQUEST <<<");
    System.out.println("Name = " + req.getName());
    System.out.println("CategoryId = " + req.getCategoryId());

    Category category = categoryRepository.findById(req.getCategoryId())
        .orElseThrow(() -> new RuntimeException("Category not found"));


        Product p = new Product();
        p.setName(req.getName());
p.setPrice(req.getPrice() != null ? req.getPrice() : 0);
        p.setStock(req.getStock());
        p.setImage(req.getImage());
        p.setCategory(category);
        p.setActive(true); // OK nếu entity có field này

        return productRepository.save(p); // ✅ LƯU DB
    }

    // ================== UPDATE ==================
    @PutMapping("/{id}")
    public Product update(@PathVariable Long id, @RequestBody Product product) {
        product.setId(id);
        return productRepository.save(product);
    }

    // ================== DELETE ==================
   @DeleteMapping("/{id}")
public String delete(@PathVariable Long id) {

    Product product = productRepository.findById(id)
        .orElseThrow(() -> new RuntimeException("Product not found"));

    product.setActive(false); // ✅ NGỪNG BÁN
    productRepository.save(product);

    return "Disabled product id = " + id;
}

}

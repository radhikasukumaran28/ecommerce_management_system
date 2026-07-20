package com.project.ecommerce_management_system.Controller;

import com.project.ecommerce_management_system.Entity.ProductEntity;
import com.project.ecommerce_management_system.Service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductService service;

    @PostMapping()
    public ProductEntity addProduct(@RequestBody ProductEntity productEntity) {
        return service.saveProduct(productEntity);
    }

    @GetMapping("/category/{category}")
    public List<ProductEntity> getProductByCategory(@PathVariable String category) {
        return service.getProductByCategory(category);
    }

    @GetMapping
    public List<ProductEntity> getAllProducts() {
        return service.getAllProducts();
    }

    @GetMapping("/{id}")
    public List<ProductEntity> getProductById(@PathVariable int id) {
        return service.getProductById(id);
    }

    @DeleteMapping("/{id}")
    public void deleteProductById(@PathVariable int id) {
        service.deleteProductById (id);
    }
}

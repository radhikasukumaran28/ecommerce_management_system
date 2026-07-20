package com.project.ecommerce_management_system.Service;

import com.project.ecommerce_management_system.Entity.ProductEntity;
import com.project.ecommerce_management_system.Repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    @Autowired
    private ProductRepository repo;

    public ProductEntity saveProduct(ProductEntity productEntity) {

        ProductEntity saved = repo.save(productEntity);

        System.out.println("ID = " + saved.getProductId());
        System.out.println("Name = " + saved.getProductName());
        System.out.println("Category = " + saved.getCategory());

        return saved;
    }

    public List<ProductEntity> getProductByCategory(String category) {
        return repo.findByCategory(category);
    }

    public List<ProductEntity> getAllProducts() {
        return repo.findAll();
    }

    public List<ProductEntity> getProductById(int id) {
        Optional<ProductEntity> product = repo.findById(id);
        if (product.isPresent()) {
            return product.getClass() ;
        }
        return null ;
    }

    public void deleteProductById(int id) {
        repo.deleteById(id);
        System.out.println(id + "deleted successfully");
    }
}


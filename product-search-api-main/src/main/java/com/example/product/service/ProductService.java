package com.example.product.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.product.entity.Product;
import com.example.product.repository.ProductRepository;

@Service
public class ProductService {

    @Autowired
    private ProductRepository repository;

    // Save product
    public Product saveProduct(Product product) {
        return repository.save(product);
    }

    // Find by category
    public List<Product> getByCategory(String category) {
        return repository.findByCategory(category);
    }

    // Find products in price range
    public List<Product> getByPriceRange(double min, double max) {
        return repository.findByPriceBetween(min, max);
    }

    // Get sorted products
    public List<Product> getSortedProducts() {
        return repository.findAllSortedByPrice();
    }

    // Get expensive products
    public List<Product> getExpensiveProducts(double price) {
        return repository.findExpensiveProducts(price);
    }
}
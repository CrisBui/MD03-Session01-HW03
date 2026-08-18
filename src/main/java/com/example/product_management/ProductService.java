package com.example.product_management;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    List<Product> list = List.of(new Product(1L, "Product 1", 10.0),
            new Product(2L, "Product 2", 20.0),
            new Product(3L, "Product 3", 30.0));

    List<Product> getAllProducts() {
        return this.list;
    }
}

package com.example.product_management.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.product_management.model.Product;

@Service
public class ProductService {

  private final List<Product> products = new ArrayList<>();

  public ProductService() {
    products.add(new Product(1L, "Laptop Dell XPS 13", 25000000.0));
    products.add(new Product(2L, "iPhone 15 Pro", 28000000.0));
    products.add(new Product(3L, "Tai nghe AirPods Pro", 5500000.0));
  }

  public List<Product> getAllProducts() {
    return products;
  }
}

package com.example.product.repository;

import com.example.product.Product;

import java.util.HashMap;
import java.util.List;
import java.util.Optional;

public class ProductRepository {

    private final HashMap<Integer, Product> products = new HashMap<>();

    public ProductRepository() {
        add(1, "Laptop", "Gaming laptop", 30000.0, true, "Electronics", 4.5f);
        add(2, "Headphones", "Bluetooth headphones", 1500.0, false, "Electronics", 4.0f);
        add(3, "Java Book", "Java programming book", 500.0, true, "Books", 4.8f);
        add(4, "Novel", "Fantasy novel", 300.0, true, "Books", 4.2f);
        add(5, "Mug", "Coffee mug", 150.0, true, "Home", 3.9f);
        add(6, "Lamp", "Desk lamp", 750.0, false, "Home", 4.1f);
        add(7, "Watch", "Wrist watch", 2000.0, true, "Accessories", 4.3f);
    }

    private void add(int id, String name, String description, double price,
                     boolean available, String category, float rating) {
        products.put(id, Product.newBuilder()
                .setProductId(id)
                .setName(name)
                .setDescription(description)
                .setPrice(price)
                .setAvailable(available)
                .setCategory(category)
                .setRating(rating)
                .build());
    }

    public Optional<com.example.product.Product> findById(int productId) {
        return Optional.ofNullable(products.get(productId));
    }

    public List<com.example.product.Product> findAll() {
        return products.values().stream().toList();
    }

    public List<com.example.product.Product> findAvailable() {
        return products.values().stream()
                .filter(Product::getAvailable)
                .toList();
    }
}

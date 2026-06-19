package com.codegym.productmanagerthymeleaf.service;

import com.codegym.productmanagerthymeleaf.model.Product;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ProductService implements IProductService {
    private static final Map<Integer, Product> products = new HashMap<>();

    static {
        products.put(1, new Product(1, "iPhone 15 Pro Max", 1200.0, 50));
        products.put(2, new Product(2, "Samsung Galaxy S24 Ultra", 1300.0, 45));
        products.put(3, new Product(3, "MacBook Pro M3", 2000.0, 30));
        products.put(4, new Product(4, "Dell XPS 15", 1800.0, 20));
        products.put(5, new Product(5, "Sony WH-1000XM5", 350.0, 100));
        products.put(6, new Product(6, "iPad Pro M4", 1100.0, 40));
        products.put(7, new Product(7, "Apple Watch Series 9", 400.0, 80));
        products.put(8, new Product(8, "Nintendo Switch OLED", 350.0, 150));
        products.put(9, new Product(9, "PlayStation 5", 500.0, 60));
        products.put(10, new Product(10, "LG C3 OLED TV", 1500.0, 25));
    }

    @Override
    public List<Product> findAll() {
        return new ArrayList<>(products.values());
    }

    @Override
    public void save(Product product) {
        products.put(product.getId(), product);
    }

    @Override
    public Product findById(int id) {
        return products.get(id);
    }

    @Override
    public void update(int id, Product product) {
        products.put(id, product);
    }

    @Override
    public void remove(int id) {
        products.remove(id);
    }

    @Override
    public List<Product> searchByName(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return findAll();
        }
        return products.values().stream()
                .filter(p -> p.getName().toLowerCase().contains(keyword.toLowerCase()))
                .toList();
    }
}

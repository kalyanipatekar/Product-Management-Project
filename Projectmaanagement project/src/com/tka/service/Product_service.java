package com.tka.service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import com.tka.dao.Product_dao;
import com.tka.entity.products;

public class Product_service {
    private Product_dao dao = new Product_dao();

    // Add product
    public void addProduct(products p) {
        dao.addProduct(p);
    }

    // Get all products
    public List<products> getAllProducts() {
        return dao.viewAllProducts();
    }

    // 1. Get by category
    public List<products> getProductByCategory(String category) {
        List<products> chotuList = new ArrayList<>();
        for (products p : getAllProducts()) {
            if (p.getCategory().equalsIgnoreCase(category)) {
                chotuList.add(p);
            }
        }
        return chotuList;
    }

    // 2. Get by exact price
    public List<products> getProductByPrice(int price) {
        List<products> result = new ArrayList<>();
        for (products p : getAllProducts()) {
            if (p.getPrice() == price) {
                result.add(p);
            }
        }
        return result;
    }

    // 3. Get by name starts with
    public List<products> getProductByNameStartWith(String prefix) {
        List<products> result = new ArrayList<>();
        for (products p : getAllProducts()) {
            if (p.getPname().toLowerCase().startsWith(prefix.toLowerCase())) {
                result.add(p);
            }
        }
        return result;
    }

    // 4. Get by name contains
    public List<products> getProductByNameContains(String keyword) {
        List<products> result = new ArrayList<>();
        for (products p : getAllProducts()) {
            if (p.getPname().toLowerCase().contains(keyword.toLowerCase())) {
                result.add(p);
            }
        }
        return result;
    }

    // 5. Get costliest product
    public products getCostliestProduct() {
        return getAllProducts()
                .stream()
                .max(Comparator.comparingInt(products::getPrice))
                .orElse(null);
    }

    // 6. Get cheapest product
    public products getCheapestProduct() {
        return getAllProducts()
                .stream()
                .min(Comparator.comparingInt(products::getPrice))
                .orElse(null);
    }

    // 7. Get products by price greater than
    public List<products> getProductByPriceGreaterThan(int price) {
        List<products> result = new ArrayList<>();
        for (products p : getAllProducts()) {
            if (p.getPrice() > price) {
                result.add(p);
            }
        }
        return result;
    }

    // 8. Get average price
    public double getAveragePrice() {
        return getAllProducts()
                .stream()
                .mapToInt(products::getPrice)
                .average()
                .orElse(0.0);
    }
}

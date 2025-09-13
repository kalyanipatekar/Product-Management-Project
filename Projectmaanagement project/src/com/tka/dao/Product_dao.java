package com.tka.dao;

import java.util.ArrayList;
import java.util.List;
import com.tka.entity.products;

public class Product_dao {
    private static List<products> allProduct = null;

    // Initialize product list
    public static List<products> getAllProducts() {
        if (allProduct == null) {
            allProduct = new ArrayList<>();
            allProduct.add(new products(101, "Mobile", "Electronics", 15, 15000));
            allProduct.add(new products(102, "Laptop", "Electronics", 10, 55000));
            allProduct.add(new products(103, "Shirt", "Clothing", 30, 1200));
            allProduct.add(new products(104, "Shoes", "Footwear", 20, 2500));
        }
        return allProduct;
    }

    public void addProduct(products p) {
        getAllProducts().add(p);
    }

    public List<products> viewAllProducts() {
        return getAllProducts();
    }
}

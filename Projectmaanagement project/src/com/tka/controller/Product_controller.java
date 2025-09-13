package com.tka.controller;

import java.util.List;
import com.tka.entity.products;
import com.tka.service.Product_service;

public class Product_controller {
    public static void main(String[] args) {
        Product_service service = new Product_service();

        // Add new products
        service.addProduct(new products(105, "Tablet", "Electronics", 8, 22000));
        service.addProduct(new products(106, "Watch", "Accessories", 12, 5000));

        // Show all
        System.out.println("---- All Products ----");
        service.getAllProducts().forEach(System.out::println);

        // 1. Get by category
        System.out.println("\n---- Products in Electronics ----");
        service.getProductByCategory("Electronics").forEach(System.out::println);

        // 2. Get by price
        System.out.println("\n---- Products with price = 1200 ----");
        service.getProductByPrice(1200).forEach(System.out::println);

        // 3. Get by name start with 'M'
        System.out.println("\n---- Products name starts with 'M' ----");
        service.getProductByNameStartWith("M").forEach(System.out::println);

        // 4. Get by name contains 'a'
        System.out.println("\n---- Products name contains 'a' ----");
        service.getProductByNameContains("a").forEach(System.out::println);

        // 5. Costliest product
        System.out.println("\n---- Costliest Product ----");
        System.out.println(service.getCostliestProduct());

        // 6. Cheapest product
        System.out.println("\n---- Cheapest Product ----");
        System.out.println(service.getCheapestProduct());

        // 7. Price greater than 10000
        System.out.println("\n---- Products with price > 10000 ----");
        service.getProductByPriceGreaterThan(10000).forEach(System.out::println);

        // 8. Average price
        System.out.println("\n---- Average Price ----");
        System.out.println(service.getAveragePrice());
    }
}

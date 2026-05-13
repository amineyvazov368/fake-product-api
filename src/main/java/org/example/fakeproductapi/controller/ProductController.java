package org.example.fakeproductapi.controller;

import org.example.fakeproductapi.entity.Product;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    @GetMapping
    public List<Product> getProducts() {
        return List.of(
                new Product(1L, "iPhone 15", 2500, "Apple Store", "img1.jpg", "/iphone15"),
                new Product(2L, "Samsung S24", 2200, "Samsung Store", "img2.jpg", "/s24"),
                new Product(3L, "Xiaomi 14", 1500, "Mi Store", "img3.jpg", "/xiaomi14")
        );
    }
}

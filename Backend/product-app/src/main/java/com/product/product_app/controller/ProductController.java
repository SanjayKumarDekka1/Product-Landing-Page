package com.product.product_app.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.product.product_app.model.Product;
import com.product.product_app.service.ProductService;

@RestController
@CrossOrigin(origins="http://127.0.0.1:5500")
public class ProductController {

    @Autowired
    private ProductService service;

    @PostMapping("/addproduct")
    public Product addProduct(@RequestBody Product p) {

        return service.save(p);

    }

    @GetMapping("/products")
    public List<Product> getAllProducts() {

        return service.getAll();

    }

    @GetMapping("/")
    public String home() {

        return "Product Landing Page Backend Running";

    }
}
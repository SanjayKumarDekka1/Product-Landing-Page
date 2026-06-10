package com.product.product_app.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.product.product_app.model.Product;

public interface ProductRepository 
extends JpaRepository<Product, Integer>{

}
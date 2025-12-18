package com.example.kiemtra_module4.service;

import com.example.kiemtra_module4.model.Product;

import java.util.List;
import java.util.Optional;

public interface IProductService {

    List<Product> findAll();

    Product findById(Long id);

    Product save(Product product);

    void deleteById(Long id);

    // Lấy danh sách sản phẩm theo category
    List<Product> findByCategoryId(Long categoryId);
}
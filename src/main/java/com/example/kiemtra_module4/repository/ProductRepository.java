package com.example.kiemtra_module4.repository;

import com.example.kiemtra_module4.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    // Lấy danh sách sản phẩm theo category id
    List<Product> findByCategoryId(Long categoryId);
}
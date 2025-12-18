package com.example.kiemtra_module4.service;

import com.example.kiemtra_module4.model.Order;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.LocalDateTime;
import java.util.Optional;

public interface IOrderService {

    Page<Order> findAll(Pageable pageable);

    Page<Order> findByDate(LocalDateTime start, LocalDateTime end, Pageable pageable);

    Page<Order> findTop(Pageable pageable);

    Optional<Order> findById(Long id);

    Order save(Order order);
}

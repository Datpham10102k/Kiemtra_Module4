package com.example.kiemtra_module4.service.impl;

import com.example.kiemtra_module4.model.Order;
import com.example.kiemtra_module4.repository.OrderRepository;
import com.example.kiemtra_module4.service.IOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class OrderService implements IOrderService {
    @Autowired
    private OrderRepository orderRepository;

    @Override
    public Page<Order> findAll(Pageable pageable) {
        return orderRepository.findAll(pageable);
    }

    @Override
    public Page<Order> findByDate(LocalDateTime start, LocalDateTime end, Pageable pageable) {
        return orderRepository.findByOrderDateBetween(start, end, pageable);
    }

    @Override
    public Page<Order> findTop(Pageable pageable) {
        return orderRepository.findTopOrders(pageable);
    }

    @Override
    public Optional<Order> findById(Long id) {
        return orderRepository.findById(id);
    }

    @Override
    public Order save(Order order) {
        return orderRepository.save(order);
    }
}

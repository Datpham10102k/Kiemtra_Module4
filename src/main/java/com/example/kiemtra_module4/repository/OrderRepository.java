package com.example.kiemtra_module4.repository;

import com.example.kiemtra_module4.model.Order;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

    // Lấy đơn hàng trong khoảng thời gian
    Page<Order> findByOrderDateBetween(LocalDateTime start, LocalDateTime end, Pageable pageable);

    // Top đơn hàng theo tổng tiền (price * quantity)
    @Query("SELECT o FROM Order o ORDER BY o.product.price * o.quantity DESC")
    Page<Order> findTopOrders(Pageable pageable);
}
package com.example.kiemtra_module4.dto;

import com.example.kiemtra_module4.model.Order;
import com.example.kiemtra_module4.model.Product;

import java.time.LocalDateTime;

public class OrderDTO {

    private Long id;
    private String productName;
    private Double productPrice;
    private String productCategory;
    private LocalDateTime orderDate;
    private Integer quantity;
    private Double totalPrice;

    public OrderDTO(Order order) {
        Product p = order.getProduct();
        this.id = order.getId();
        this.productName = p.getName();
        this.productPrice = p.getPrice();
        this.productCategory = p.getCategory().getName();
        this.orderDate = order.getOrderDate();
        this.quantity = order.getQuantity();
        this.totalPrice = order.getTotalPrice();
    }

    // Getters và Setters

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getProductName() { return productName; }
    public void setProductName(String productName) { this.productName = productName; }

    public Double getProductPrice() { return productPrice; }
    public void setProductPrice(Double productPrice) { this.productPrice = productPrice; }

    public String getProductCategory() { return productCategory; }
    public void setProductCategory(String productCategory) { this.productCategory = productCategory; }

    public LocalDateTime getOrderDate() { return orderDate; }
    public void setOrderDate(LocalDateTime orderDate) { this.orderDate = orderDate; }

    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }

    public Double getTotalPrice() { return totalPrice; }
    public void setTotalPrice(Double totalPrice) { this.totalPrice = totalPrice; }
}
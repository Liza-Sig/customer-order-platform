package com.example.order_service.model;

import java.math.BigDecimal;
import java.util.List;

public class Order {

    private Long id;
    private Long userId;
    private BigDecimal totalAmount;
    private String currency;
    private List<OrderItem> items;

    public Order() {
    }

    public Order(Long id, Long userId, BigDecimal totalAmount,
                 String currency, List<OrderItem> items) {
        this.id = id;
        this.userId = userId;
        this.totalAmount = totalAmount;
        this.currency = currency;
        this.items = items;
    }

    public Long getId() {
        return id;
    }

    public Long getUserId() {
        return userId;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public String getCurrency() {
        return currency;
    }

    public List<OrderItem> getItems() {
        return items;
    }
}
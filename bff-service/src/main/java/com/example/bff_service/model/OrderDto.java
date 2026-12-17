package com.example.bff_service.model;

import java.math.BigDecimal;
import java.util.List;

public class OrderDto {

    private Long id;
    private Long userId;
    private BigDecimal totalAmount;
    private String currency;
    private List<OrderItemDto> items;

    public OrderDto() {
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

    public List<OrderItemDto> getItems() {
        return items;
    }
}

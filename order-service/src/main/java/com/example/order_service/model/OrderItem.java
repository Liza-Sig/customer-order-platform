package com.example.order_service.model;

import java.math.BigDecimal;

public class OrderItem {

    private Long id;
    private String productName;
    private Integer quantity;
    private BigDecimal unitPrice;

    public OrderItem() {
    }

    public OrderItem(Long id, String productName, Integer quantity, BigDecimal unitPrice) {
        this.id = id;
        this.productName = productName;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
    }

    public Long getId() {
        return id;
    }

    public String getProductName() {
        return productName;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }
}
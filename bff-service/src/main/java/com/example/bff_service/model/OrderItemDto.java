package com.example.bff_service.model;

import java.math.BigDecimal;

public class OrderItemDto {

    private Long id;
    private String productName;
    private Integer quantity;
    private BigDecimal unitPrice;

    public OrderItemDto() {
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

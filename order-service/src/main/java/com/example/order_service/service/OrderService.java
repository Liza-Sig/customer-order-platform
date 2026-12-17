package com.example.order_service.service;

import com.example.order_service.model.Order;
import com.example.order_service.model.OrderItem;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@Service
public class OrderService {

    private final Map<Long, Order> orders = Map.of(
            1L, new Order(
                    1L,
                    1L,
                    new BigDecimal("3500.00"),
                    "RUB",
                    List.of(
                            new OrderItem(1L, "Ноутбук", 1, new BigDecimal("3000.00")),
                            new OrderItem(2L, "Мышь", 1, new BigDecimal("500.00"))
                    )
            ),
            2L, new Order(
                    2L,
                    1L,
                    new BigDecimal("1200.00"),
                    "RUB",
                    List.of(
                            new OrderItem(3L, "Клавиатура", 1, new BigDecimal("1200.00"))
                    )
            ),
            3L, new Order(
                    3L,
                    2L,
                    new BigDecimal("2500.00"),
                    "RUB",
                    List.of(
                            new OrderItem(4L, "Монитор", 1, new BigDecimal("2500.00"))
                    )
            )
    );

    public List<Order> getOrdersByUserId(Long userId) {
        return orders.values().stream()
                .filter(order -> order.getUserId().equals(userId))
                .toList();
    }
}
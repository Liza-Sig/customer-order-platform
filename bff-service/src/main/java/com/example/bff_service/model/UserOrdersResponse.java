package com.example.bff_service.model;

import java.util.List;

public class UserOrdersResponse {

    private UserDto user;
    private List<OrderDto> orders;

    public UserOrdersResponse() {
    }

    public UserOrdersResponse(UserDto user, List<OrderDto> orders) {
        this.user = user;
        this.orders = orders;
    }

    public UserDto getUser() {
        return user;
    }

    public List<OrderDto> getOrders() {
        return orders;
    }
}

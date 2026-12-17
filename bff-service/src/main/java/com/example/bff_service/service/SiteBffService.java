package com.example.bff_service.service;

import com.example.bff_service.client.OrderClient;
import com.example.bff_service.client.UserClient;
import com.example.bff_service.model.OrderDto;
import com.example.bff_service.model.UserDto;
import com.example.bff_service.model.UserOrdersResponse;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SiteBffService {

    private final UserClient userClient;
    private final OrderClient orderClient;

    public SiteBffService(UserClient userClient, OrderClient orderClient) {
        this.userClient = userClient;
        this.orderClient = orderClient;
    }

    public UserOrdersResponse getUserOrders(Long userId) {
        UserDto user = userClient.getUserById(userId);
        List<OrderDto> orders = orderClient.getOrdersByUserId(userId);

        return new UserOrdersResponse(user, orders);
    }
}

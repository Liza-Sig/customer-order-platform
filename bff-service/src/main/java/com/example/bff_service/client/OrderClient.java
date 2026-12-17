package com.example.bff_service.client;

import com.example.bff_service.model.OrderDto;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.List;

@Component
public class OrderClient {

    private final RestClient restClient;

    public OrderClient(RestClient.Builder builder) {
        this.restClient = builder
                .baseUrl("http://localhost:8081")
                .build();
    }

    public List<OrderDto> getOrdersByUserId(Long userId) {
        return restClient.get()
                .uri("/api/orders/by-user/{userId}", userId)
                .retrieve()
                .body(new ParameterizedTypeReference<List<OrderDto>>() {});
    }
}

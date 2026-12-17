package com.example.bff_service.controller;

import com.example.bff_service.model.UserOrdersResponse;
import com.example.bff_service.service.SiteBffService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/site-bff")
public class BffController {

    private final SiteBffService siteBffService;

    public BffController(SiteBffService siteBffService) {
        this.siteBffService = siteBffService;
    }

    @GetMapping("/user/{userId}")
    public UserOrdersResponse getUserOrders(@PathVariable Long userId) {
        return siteBffService.getUserOrders(userId);
    }
}
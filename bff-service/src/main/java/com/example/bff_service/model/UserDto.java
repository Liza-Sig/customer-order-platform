package com.example.bff_service.model;

public class UserDto {

    private Long id;
    private String fullName;
    private String deliveryAddress;
    private String phone;
    private String email;

    public UserDto() {
    }

    public Long getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }

    public String getDeliveryAddress() {
        return deliveryAddress;
    }

    public String getPhone() {
        return phone;
    }

    public String getEmail() {
        return email;
    }
}

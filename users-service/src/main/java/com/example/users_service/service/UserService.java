package com.example.users_service.service;

import com.example.users_service.model.User;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.Map;

@Service
public class UserService {

    private final Map<Long, User> users = Map.of(
            1L, new User(
                    1L,
                    "Иванов Иван Иванович",
                    "Москва, ул. Ленина, 10",
                    "+79991234567",
                    "ivanov@example.com"
            ),
            2L, new User(
                    2L,
                    "Петров Петр Петрович",
                    "Санкт-Петербург, Невский проспект, 25",
                    "+79997654321",
                    "petrov@example.com"
            )
    );

    public User getUserById(Long userId) {
        User user = users.get(userId);

        if (user == null) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "User not found"
            );
        }

        return user;
    }
}
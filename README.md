# Customer Order Platform — микросервисы с паттерном BFF

Учебный проект из трёх Spring Boot микросервисов, демонстрирующий паттерн **Backend for Frontend (BFF)**.

## Архитектура

BFF не хранит данные: он вызывает оба сервиса, агрегирует ответ и возвращает клиенту единый объект `{ user, orders }`.

## Сервисы

| Сервис | Порт | Endpoint | Назначение |
|---|---|---|---|
| `users-service` | 8080 | `GET /api/users/{userId}` | Информация о пользователе |
| `order-service` | 8081 | `GET /api/orders/by-user/{user}` | Заказы пользователя |
| `bff-service` | 8082 | `GET /api/site-bff/user/{userId}` | Агрегация user + orders |

## Технологии

- Java 21
- Spring Boot 4.2.0
- Spring Web (`RestClient`)
- Lombok
- Maven

## Модели данных

**User** (users-service): `id`, `fullName`, `deliveryAddress`, `phone`, `email`

**Order** (order-service): `id`, `userId`, `totalAmount`, `currency`, `items[]`
**OrderItem**: `id`, `productName`, `quantity`, `unitPrice`

**UserOrdersResponse** (BFF): `user`, `orders[]`

## Запуск

В трёх отдельных терминалах:

```bash
cd users-service  && mvn spring-boot:run
cd order-service  && mvn spring-boot:run
cd bff-service    && mvn spring-boot:run
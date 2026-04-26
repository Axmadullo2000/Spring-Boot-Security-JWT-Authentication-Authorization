package com.web.controller;


import com.web.entity.Account;
import com.web.entity.Order;
import com.web.service.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/v1/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService service;

    @GetMapping
    public ResponseEntity<List<Order>> getOrders() {
        return ResponseEntity.status(200)
                .body(service.getAll());
    }

    @PostMapping("/{accountId}/orders")
    public ResponseEntity<Account> addOrder(@PathVariable Long accountId,
                                            @Valid @RequestBody Order order) {
        return ResponseEntity.status(201)
                .body(service.create(accountId, order));
    }

}

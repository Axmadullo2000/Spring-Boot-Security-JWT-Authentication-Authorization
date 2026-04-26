package com.web.service;

import com.web.entity.Account;
import com.web.entity.Order;
import com.web.exceptions.AccountNotFoundException;
import com.web.repo.AccountRepository;
import com.web.repo.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {
    private final OrderRepository orderRepository;
    private final AccountRepository accountRepository;

    public List<Order> getAll() {
        return orderRepository.findAll();
    }


    public Account create(Long id, Order order) {
        Account account = accountRepository.findById(id)
                .orElseThrow(() -> new AccountNotFoundException(id));
        account.addOrder(order);
        return accountRepository.save(account);
    }

}

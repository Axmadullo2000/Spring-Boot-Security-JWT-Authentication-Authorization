package com.web.controller;

import com.web.dto.AccountRequest;
import com.web.dto.AccountResponse;
import com.web.entity.Account;
import com.web.service.AccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/v1/accounts")
@RequiredArgsConstructor
public class AccountController {

    private final AccountService accountService;

    @GetMapping
    public ResponseEntity<List<AccountResponse>> getAccounts() {
        return ResponseEntity.status(HttpStatus.OK)
                .body(accountService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<AccountResponse> getById(@PathVariable Long id) {
        return ResponseEntity.status(200)
                .body(accountService.getById(id));
    }

    @PostMapping
    public ResponseEntity<AccountResponse> create(@RequestBody AccountRequest account) {
        AccountResponse created = accountService.create(account);
        return ResponseEntity.status(201)
                .body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<AccountResponse> update(@PathVariable Long id, @RequestBody AccountRequest account) {
        return ResponseEntity.status(200)
                .body(accountService.update(id, account));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Account> delete(@PathVariable Long id) {
        accountService.delete(id);
        return ResponseEntity.noContent().build();
    }
}

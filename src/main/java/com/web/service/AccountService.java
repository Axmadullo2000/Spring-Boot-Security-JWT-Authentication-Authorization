package com.web.service;


import com.web.dto.AccountRequest;
import com.web.dto.AccountResponse;
import com.web.entity.Account;
import com.web.entity.Passport;
import com.web.exceptions.AccountNotFoundException;
import com.web.repo.AccountRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AccountService {

    private final AccountRepository repo;

    public List<AccountResponse> getAll() {

        return repo.findAll().stream()
            .map(account ->
                    new AccountResponse(
                            account.getId(),
                            account.getOwner(),
                            account.getBalance(),
                            account.getPassport().getNumber()))
            .toList();
    }

    public AccountResponse getById(Long id) {

        Account account = repo.findById(id)
                .orElseThrow(() ->
                        new AccountNotFoundException(id));
        Passport passport = account.getPassport();
        return new AccountResponse(account.getId(), account.getOwner(), account.getBalance(), passport.getNumber());
    }

    public AccountResponse create(AccountRequest accountRequest) {

        Passport passport = new Passport(accountRequest.getNumber());
        Account account = new Account(accountRequest.getOwner(), accountRequest.getBalance(), passport);
        Account saved = repo.save(account);

        return new AccountResponse(saved.getId(), saved.getOwner(), saved.getBalance(), saved.getPassport().getNumber());
    }

    public AccountResponse update(Long id, AccountRequest account) {
        AccountResponse existing = getById(id);
        existing.setOwner(account.getOwner());
        existing.setBalance(account.getBalance());

        repo.save(new Account(id, account.getOwner(), account.getBalance()));

        return existing;
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }

}

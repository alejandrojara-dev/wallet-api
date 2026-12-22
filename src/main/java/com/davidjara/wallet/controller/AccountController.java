package com.davidjara.wallet.controller;

import com.davidjara.wallet.dto.CreateAccountRequest;
import com.davidjara.wallet.exception.AccountNotFoundException;
import com.davidjara.wallet.model.Account;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    private List<Account> accounts= new ArrayList<>();
    private long nextId = 1;

    @GetMapping
    public List<Account> findAll(){
        return accounts;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Account create(@RequestBody @Valid CreateAccountRequest request){
        Account account = new Account(nextId, request.owner(), request.balance());
        nextId++;
        accounts.add(account);

        return account;
    }

    @GetMapping("/{id}")
    public Account findById(@PathVariable Long id){
        for(Account account: accounts){
            if (account.getId().equals(id)){
                return account;
            }
        }
        throw new AccountNotFoundException(id);
    }
}

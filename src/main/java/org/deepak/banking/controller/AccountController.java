package org.deepak.banking.controller;


import javax.validation.Valid;

import org.deepak.banking.dto.AccountRequest;
import org.deepak.banking.dto.AccountResponse;
import org.deepak.banking.dto.BalanceResponse;
import org.deepak.banking.service.AccountService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @PostMapping
    public ResponseEntity<AccountResponse> createAccount(@Valid @RequestBody AccountRequest request,
                                                         Authentication authentication) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(accountService.createAccount(request, authentication.getName()));
    }

    @GetMapping
    public ResponseEntity<List<AccountResponse>> getMyAccounts(Authentication authentication) {
        return ResponseEntity.ok(accountService.getMyAccounts(authentication.getName()));
    }

    @GetMapping("/{accountNumber}")
    public ResponseEntity<AccountResponse> getAccount(@PathVariable String accountNumber,
                                                      Authentication authentication) {
        return ResponseEntity.ok(accountService.getAccount(accountNumber, authentication.getName()));
    }

    @GetMapping("/{accountNumber}/balance")
    public ResponseEntity<BalanceResponse> getBalance(@PathVariable String accountNumber,
                                                      Authentication authentication) {
        return ResponseEntity.ok(accountService.getBalance(accountNumber, authentication.getName()));
    }



}

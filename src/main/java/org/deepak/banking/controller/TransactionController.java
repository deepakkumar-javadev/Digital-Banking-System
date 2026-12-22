package org.deepak.banking.controller;

import javax.validation.Valid;
import org.deepak.banking.dto.AmountRequest;
import org.deepak.banking.dto.TransactionResponse;
import org.deepak.banking.dto.TransferRequest;
import org.deepak.banking.service.TransactionService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class TransactionController {

    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @PostMapping("/transactions/deposit")
    public ResponseEntity<TransactionResponse> deposit(@Valid @RequestBody AmountRequest request,
                                                       Authentication authentication) {
        return ResponseEntity.ok(transactionService.deposit(request, authentication.getName()));
    }

    @PostMapping("/transactions/withdraw")
    public ResponseEntity<TransactionResponse> withdraw(@Valid @RequestBody AmountRequest request,
                                                        Authentication authentication) {
        return ResponseEntity.ok(transactionService.withdraw(request, authentication.getName()));
    }

    @PostMapping("/transactions/transfer")
    public ResponseEntity<TransactionResponse> transfer(@Valid @RequestBody TransferRequest request,
                                                        Authentication authentication) {
        return ResponseEntity.ok(transactionService.transfer(request, authentication.getName()));
    }

    @GetMapping("/accounts/{accountNumber}/transactions")
    public ResponseEntity<Page<TransactionResponse>> getHistory(@PathVariable String accountNumber,
                                                                @RequestParam(defaultValue = "0") int page,
                                                                @RequestParam(defaultValue = "10") int size,
                                                                Authentication authentication) {
        return ResponseEntity.ok(transactionService.getHistory(
                accountNumber, authentication.getName(), PageRequest.of(page, Math.min(size, 100))));
    }
}

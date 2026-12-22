package org.deepak.banking.service;

import org.deepak.banking.dto.AmountRequest;
import org.deepak.banking.dto.TransactionResponse;
import org.deepak.banking.dto.TransferRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface TransactionService {
    TransactionResponse deposit(AmountRequest request, String email);
    TransactionResponse withdraw(AmountRequest request, String email);
    TransactionResponse transfer(TransferRequest request, String email);
    Page<TransactionResponse> getHistory(String accountNumber , String email, Pageable pageable);

}

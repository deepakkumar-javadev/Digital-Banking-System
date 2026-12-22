package org.deepak.banking.service;

import org.deepak.banking.dto.AccountRequest;
import org.deepak.banking.dto.AccountResponse;
import org.deepak.banking.dto.BalanceResponse;

import java.util.List;

public interface AccountService {
    AccountResponse createAccount(AccountRequest request, String email);
    List<AccountResponse> getMyAccounts(String email);
    AccountResponse getAccount(String accountNumber, String email);
    BalanceResponse getBalance(String accountNumber, String email);


}

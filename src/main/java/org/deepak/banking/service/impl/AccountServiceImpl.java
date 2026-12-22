package org.deepak.banking.service.impl;


import org.deepak.banking.dto.AccountRequest;
import org.deepak.banking.dto.AccountResponse;
import org.deepak.banking.dto.BalanceResponse;
import org.deepak.banking.entity.*;
import org.deepak.banking.exception.ResourceNotFoundException;
import org.deepak.banking.mapper.EntityMapper;
import org.deepak.banking.repository.AccountRepository;
import org.deepak.banking.repository.CustomerRepository;
import org.deepak.banking.repository.TransactionRepository;
import org.deepak.banking.service.AccountService;
import org.deepak.banking.util.AccountNumberGenerator;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;


@Service
public class AccountServiceImpl implements AccountService {

    private final AccountRepository accountRepository;
    private final CustomerRepository customerRepository;
    private final TransactionRepository transactionRepository;
    private final AccountNumberGenerator accountNumberGenerator;

    public AccountServiceImpl(AccountRepository accountRepository, CustomerRepository customerRepository,
                              TransactionRepository transactionRepository,
                              AccountNumberGenerator accountNumberGenerator) {
        this.accountRepository = accountRepository;
        this.customerRepository = customerRepository;
        this.transactionRepository = transactionRepository;
        this.accountNumberGenerator = accountNumberGenerator;
    }


    public AccountResponse createAccount(AccountRequest request, String email) {
        Customer customer = customerRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found"));

        String number;
        do {
            number = accountNumberGenerator.generate();
        } while (accountRepository.existsByAccountNumber(number));

        BigDecimal initial = request.getInitialDeposit() == null ? BigDecimal.ZERO : request.getInitialDeposit();

        Account account = new Account();
        account.setAccountNumber(number);
        account.setAccountType(request.getAccountType());
        account.setBalance(initial);
        account.setStatus(AccountStatus.ACTIVE);
        account.setCustomer(customer);
        Account saved = accountRepository.save(account);

        if (initial.compareTo(BigDecimal.ZERO) > 0) {
            Transaction txn = new Transaction();
            txn.setTransactionRef(UUID.randomUUID().toString());
            txn.setType(TransactionType.DEPOSIT);
            txn.setStatus(TransactionStatus.SUCCESS);
            txn.setAmount(initial);
            txn.setToAccount(saved);
            txn.setDescription("Initial deposit");
            transactionRepository.save(txn);
        }
        return EntityMapper.toAccountResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public List<AccountResponse> getMyAccounts(String email) {
        return accountRepository.findByCustomerEmail(email).stream()
                .map(EntityMapper::toAccountResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public AccountResponse getAccount(String accountNumber, String email) {
        return EntityMapper.toAccountResponse(findOwnedAccount(accountNumber, email));
    }

    @Override
    @Transactional(readOnly = true)
    public BalanceResponse getBalance(String accountNumber, String email) {
        Account account = findOwnedAccount(accountNumber, email);
        return BalanceResponse.builder()
                .accountNumber(account.getAccountNumber())
                .balance(account.getBalance())
                .build();
    }

    private Account findOwnedAccount(String accountNumber, String email) {
        return accountRepository.findByAccountNumberAndCustomerEmail(accountNumber, email)
                .orElseThrow(() -> new ResourceNotFoundException("Account not found: " + accountNumber));
    }
}



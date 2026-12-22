package org.deepak.banking.service.impl;


import org.deepak.banking.dto.AmountRequest;
import org.deepak.banking.dto.TransactionResponse;
import org.deepak.banking.dto.TransferRequest;
import org.deepak.banking.entity.Account;
import org.deepak.banking.entity.*;
import org.deepak.banking.exception.InsufficientBalanceException;
import org.deepak.banking.exception.InvalidRequestException;
import org.deepak.banking.exception.ResourceNotFoundException;
import org.deepak.banking.mapper.EntityMapper;
import org.deepak.banking.repository.AccountRepository;
import org.deepak.banking.repository.TransactionRepository;
import org.deepak.banking.service.TransactionService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.validation.constraints.DecimalMin;
import javax.validation.constraints.Digits;
import javax.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.UUID;

@Service
public class TransactionServiceImpl implements TransactionService {

    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;

    public TransactionServiceImpl(AccountRepository accountRepository,
                                  TransactionRepository transactionRepository) {
        this.accountRepository = accountRepository;
        this.transactionRepository = transactionRepository;
    }

    @Override
    @Transactional
    public TransactionResponse deposit(AmountRequest request, String email) {
        Account account = lockOwnedAccount(request.getAccountNumber(), email);
        assertActive(account);

        account.setBalance(account.getBalance().add(request.getAmount()));
        accountRepository.save(account);

        Transaction txn = record(null, account, request.getAmount(), TransactionType.DEPOSIT,
                request.getDescription());
        return EntityMapper.toTransactionResponse(txn);
    }

    @Override
    @Transactional
    public TransactionResponse withdraw(AmountRequest request, String email) {
        Account account = lockOwnedAccount(request.getAccountNumber(), email);
        assertActive(account);
        assertSufficientBalance(account, request.getAmount());

        account.setBalance(account.getBalance().subtract(request.getAmount()));
        accountRepository.save(account);

        Transaction txn = record(account, null, request.getAmount(), TransactionType.WITHDRAWAL,
                request.getDescription());
        return EntityMapper.toTransactionResponse(txn);
    }

    @Override
    @Transactional
    public TransactionResponse transfer(TransferRequest request, String email) {
        String from = request.getFromAccountNumber();
        String to = request.getToAccountNumber();
        if (from.equals(to)) {
            throw new InvalidRequestException("Cannot transfer to the same account");
        }

        // Fixed order me lock lete hain taaki 2 opposite transfers ke beech deadlock na ho
        String first = from.compareTo(to) < 0 ? from : to;
        String second = first.equals(from) ? to : from;
        Account firstAccount = lockAccount(first);
        Account secondAccount = lockAccount(second);

        Account source = firstAccount.getAccountNumber().equals(from) ? firstAccount : secondAccount;
        Account target = source == firstAccount ? secondAccount : firstAccount;

        if (!source.getCustomer().getEmail().equals(email)) {
            throw new ResourceNotFoundException("Account not found: " + from);
        }
        assertActive(source);
        assertActive(target);
        assertSufficientBalance(source, request.getAmount());

        source.setBalance(source.getBalance().subtract(request.getAmount()));
        target.setBalance(target.getBalance().add(request.getAmount()));
        accountRepository.save(source);
        accountRepository.save(target);

        Transaction txn = record(source, target, request.getAmount(), TransactionType.TRANSFER,
                request.getDescription());
        return EntityMapper.toTransactionResponse(txn);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<TransactionResponse> getHistory(String accountNumber, String email, Pageable pageable) {
        accountRepository.findByAccountNumberAndCustomerEmail(accountNumber, email)
                .orElseThrow(() -> new ResourceNotFoundException("Account not found: " + accountNumber));
        // sorting query ke andar (order by createdAt desc) hai
        Pageable unsorted = PageRequest.of(pageable.getPageNumber(), pageable.getPageSize());
        return transactionRepository.findByAccountNumber(accountNumber, unsorted)
                .map(EntityMapper::toTransactionResponse);
    }

    // ---------- helpers ----------

    private Account lockAccount(String accountNumber) {
        return accountRepository.findByAccountNumberForUpdate(accountNumber)
                .orElseThrow(() -> new ResourceNotFoundException("Account not found: " + accountNumber));
    }

    private Account lockOwnedAccount(String accountNumber, String email) {
        Account account = lockAccount(accountNumber);
        if (!account.getCustomer().getEmail().equals(email)) {
            throw new ResourceNotFoundException("Account not found: " + accountNumber);
        }
        return account;
    }

    private void assertActive(Account account) {
        if (account.getStatus() != AccountStatus.ACTIVE) {
            throw new InvalidRequestException("Account " + account.getAccountNumber() + " is not active");
        }
    }

    private void assertSufficientBalance(Account account, BigDecimal amount) {
        if (account.getBalance().compareTo(amount) < 0) {
            throw new InsufficientBalanceException("Insufficient balance in account " + account.getAccountNumber());
        }
    }

    private Transaction record(Account from, Account to, @NotNull @DecimalMin(value = "0.01") @Digits(integer = 13, fraction = 2) BigDecimal amount,
                               TransactionType type, String description) {
        Transaction txn = new Transaction();
        txn.setTransactionRef(UUID.randomUUID().toString());
        txn.setType(type);
        txn.setStatus(TransactionStatus.SUCCESS);
        txn.setAmount(amount);
        txn.setFromAccount(from);
        txn.setToAccount(to);
        txn.setDescription(description);
        return transactionRepository.save(txn);
    }
}


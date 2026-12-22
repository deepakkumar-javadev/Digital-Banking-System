package org.deepak.banking.mapper;

import org.deepak.banking.dto.AccountResponse;
import org.deepak.banking.dto.BeneficiaryResponse;
import org.deepak.banking.dto.TransactionResponse;
import org.deepak.banking.entity.Account;
import org.deepak.banking.entity.Beneficiary;
import org.deepak.banking.entity.Transaction;

public final class EntityMapper {
    // For conversion entity data coming from db to  DTOResponse send to the user  or  mapping between Entity and DTO
    //note : for dto to entity conversion we use @RequestBody at controller level  &  for Entity

    private EntityMapper() {
    }

    public static AccountResponse toAccountResponse(Account a) {
        return AccountResponse.builder()
                .accountNumber(a.getAccountNumber())
                .accountType(a.getAccountType())
                .balance(a.getBalance())
                .status(a.getStatus())
                .createdAt(a.getCreatedAt())
                .build();
    }

    public static TransactionResponse toTransactionResponse(Transaction t) {
        return TransactionResponse.builder()
                .transactionRef(t.getTransactionRef())
                .type(t.getType())
                .status(t.getStatus())
                .amount(t.getAmount())
                .fromAccountNumber(t.getFromAccount() == null ? null : t.getFromAccount().getAccountNumber())
                .toAccountNumber(t.getToAccount() == null ? null : t.getToAccount().getAccountNumber())
                .description(t.getDescription())
                .createdAt(t.getCreatedAt())
                .build();
    }


    public static BeneficiaryResponse toBeneficiaryResponse(Beneficiary b) {
        return BeneficiaryResponse.builder()
                .id(b.getId())
                .beneficiaryName(b.getBeneficiaryName())
                .beneficiaryAccountNumber(b.getBeneficiaryAccountNumber())
                .createdAt(b.getCreatedAt())
                .build();
    }
}



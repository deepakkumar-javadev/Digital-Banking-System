package org.deepak.banking.dto;

import javax.validation.constraints.DecimalMin;
import javax.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.deepak.banking.entity.AccountType;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
public class AccountRequest {

    @NotNull(message = "Account type is required")
    private AccountType accountType;

    @DecimalMin(value = "0.0",  message = "Initial deposit must be greater than zero")
    private BigDecimal initialDeposit;
}

package org.deepak.banking.repository;

import javax.persistence.LockModeType;
import org.deepak.banking.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface AccountRepository  extends JpaRepository<Account, Long> {

    boolean existsByAccountNumber(String accountNumber);

    List<Account> findByCustomerEmail(String email);

    Optional<Account> findByAccountNumberAndCustomerEmail(String accountNumber, String email);

    // Row-level lock: concurrent deposits/withdrawals/transfers ek ek karke chalte hain
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select a from Account a where a.accountNumber = :accountNumber")
    Optional<Account> findByAccountNumberForUpdate(@Param("accountNumber") String accountNumber);

}

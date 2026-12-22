package org.deepak.banking.repository;

import org.deepak.banking.entity.Transaction;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface TransactionRepository  extends JpaRepository<Transaction, Long> {

    @Query(value = "select t from Transaction t "
            + "left join t.fromAccount f left join t.toAccount r "
            + "where f.accountNumber = :accountNumber or r.accountNumber = :accountNumber "
            + "order by t.createdAt desc",
            countQuery = "select count(t) from Transaction t "
                    + "left join t.fromAccount f left join t.toAccount r "
                    + "where f.accountNumber = :accountNumber or r.accountNumber = :accountNumber")
    Page<Transaction> findByAccountNumber(@Param("accountNumber") String accountNumber, Pageable pageable);
}


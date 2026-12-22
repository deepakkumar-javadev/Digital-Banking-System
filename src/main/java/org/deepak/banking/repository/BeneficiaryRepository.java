package org.deepak.banking.repository;

import org.deepak.banking.entity.Beneficiary;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface BeneficiaryRepository extends JpaRepository<Beneficiary, Long> {
    List<Beneficiary> findByCustomerEmail(String email);
    Optional<Beneficiary> findByIdAndCustomerEmail(Long id, String email);
    boolean existsByCustomerEmailAndBeneficiaryAccountNumber(String email, String accountNumber);
}


package org.deepak.banking.service.impl;

import org.deepak.banking.dto.BeneficiaryRequest;
import org.deepak.banking.dto.BeneficiaryResponse;
import org.deepak.banking.entity.Beneficiary;
import org.deepak.banking.entity.Customer;
import org.deepak.banking.exception.DuplicateResourceException;
import org.deepak.banking.exception.ResourceNotFoundException;
import org.deepak.banking.mapper.EntityMapper;
import org.deepak.banking.repository.AccountRepository;
import org.deepak.banking.repository.BeneficiaryRepository;
import org.deepak.banking.repository.CustomerRepository;
import org.deepak.banking.service.BeneficiaryService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class BeneficiaryServiceImpl implements BeneficiaryService {

    private final BeneficiaryRepository beneficiaryRepository;
    private final CustomerRepository customerRepository;
    private final AccountRepository accountRepository;

    public BeneficiaryServiceImpl(BeneficiaryRepository beneficiaryRepository,
                                  CustomerRepository customerRepository,
                                  AccountRepository accountRepository) {
        this.beneficiaryRepository = beneficiaryRepository;
        this.customerRepository = customerRepository;
        this.accountRepository = accountRepository;
    }

    @Override
    @Transactional
    public BeneficiaryResponse addBeneficiary(
            BeneficiaryRequest request, String email) {
        Customer customer = customerRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found"));

        if (!accountRepository.existsByAccountNumber(request.getBeneficiaryAccountNumber())) {
            throw new ResourceNotFoundException(
                    "Account not found: " + request.getBeneficiaryAccountNumber());
        }
        if (beneficiaryRepository.existsByCustomerEmailAndBeneficiaryAccountNumber(
                email, request.getBeneficiaryAccountNumber())) {
            throw new DuplicateResourceException("Beneficiary already added");
        }

        Beneficiary beneficiary = new Beneficiary();
        beneficiary.setBeneficiaryName(request.getBeneficiaryName());
        beneficiary.setBeneficiaryAccountNumber(request.getBeneficiaryAccountNumber());
        beneficiary.setCustomer(customer);
        return EntityMapper.toBeneficiaryResponse(beneficiaryRepository.save(beneficiary));
    }

    @Override
    @Transactional(readOnly = true)
    public List<BeneficiaryResponse> getBeneficiaries(String email) {
        return beneficiaryRepository.findByCustomerEmail(email).stream()
                .map(EntityMapper::toBeneficiaryResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public void deleteBeneficiary(Long id, String email) {
        Beneficiary beneficiary = beneficiaryRepository.findByIdAndCustomerEmail(id, email)
                .orElseThrow(() -> new ResourceNotFoundException("Beneficiary not found: " + id));
        beneficiaryRepository.delete(beneficiary);
    }
}


package org.deepak.banking.service;

import org.deepak.banking.dto.BeneficiaryRequest;
import org.deepak.banking.dto.BeneficiaryResponse;

import java.util.List;

public interface BeneficiaryService {
    BeneficiaryResponse addBeneficiary(BeneficiaryRequest request, String email);
    List<BeneficiaryResponse> getBeneficiaries(String email);
    void deleteBeneficiary(Long id , String email);
}

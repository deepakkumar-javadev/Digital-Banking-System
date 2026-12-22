package org.deepak.banking.controller;

import javax.validation.Valid;

import org.deepak.banking.dto.BeneficiaryRequest;
import org.deepak.banking.dto.BeneficiaryResponse;
import org.deepak.banking.service.BeneficiaryService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/beneficiaries")
public class BeneficiaryController {

    private final BeneficiaryService beneficiaryService;

    public BeneficiaryController(BeneficiaryService beneficiaryService) {
        this.beneficiaryService = beneficiaryService;
    }

    @PostMapping
    public ResponseEntity<BeneficiaryResponse> add(@Valid @RequestBody BeneficiaryRequest request,
                                                   Authentication authentication) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(beneficiaryService.addBeneficiary(request, authentication.getName()));
    }

    @GetMapping
    public ResponseEntity<List<BeneficiaryResponse>> list(Authentication authentication) {
        return ResponseEntity.ok(beneficiaryService.getBeneficiaries(authentication.getName()));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id, Authentication authentication) {
        beneficiaryService.deleteBeneficiary(id, authentication.getName());
        return ResponseEntity.noContent().build();
    }


}

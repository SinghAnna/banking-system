package edu.anant.controller;

import edu.anant.dto.request.AddBeneficiaryRequest;
import edu.anant.dto.response.BeneficiaryResponse;
import edu.anant.service.BeneficiaryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/beneficiaries")
@RequiredArgsConstructor
public class BeneficiaryController {

    private final BeneficiaryService beneficiaryService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize("hasRole('CUSTOMER')")
    public BeneficiaryResponse addBeneficiary(
            @Valid @RequestBody AddBeneficiaryRequest request
    ) {
        return beneficiaryService.addBeneficiary(request);
    }

    @GetMapping("/me")
    @PreAuthorize("hasRole('CUSTOMER')")
    public List<BeneficiaryResponse> getMyBeneficiaries() {
        return beneficiaryService.getMyBeneficiaries();
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @PreAuthorize("hasRole('CUSTOMER')")
    public void deleteBeneficiary(
            @PathVariable Long id
    ) {
        beneficiaryService.deleteBeneficiary(id);
    }

    @PatchMapping("/{id}/activate")
    @PreAuthorize("hasRole('CUSTOMER')")
    public void activateBeneficiary(
            @PathVariable Long id
    ) {
        beneficiaryService.activateBeneficiary(id);
    }

    @PatchMapping("/{id}/deactivate")
    @PreAuthorize("hasRole('CUSTOMER')")
    public void deactivateBeneficiary(
            @PathVariable Long id
    ) {
        beneficiaryService.deactivateBeneficiary(id);
    }
}
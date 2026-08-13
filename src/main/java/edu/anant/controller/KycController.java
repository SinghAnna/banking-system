
package edu.anant.controller;

import edu.anant.dto.request.KycRequest;
import edu.anant.dto.response.KycResponse;
import edu.anant.service.KycService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/kyc")
@RequiredArgsConstructor
public class KycController {

    private final KycService kycService;




    @PostMapping("/submit")
    @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize("hasRole('CUSTOMER')")
    public KycResponse submitKyc(
            @Valid @RequestBody KycRequest request
    ) {
        return kycService.submitKyc(request);
    }


    @GetMapping("/me")
    @PreAuthorize("hasRole('CUSTOMER')")
    public KycResponse getMyKyc() {

        return kycService.getMyKyc();
    }



    @GetMapping("/user/{userId}")
    @PreAuthorize("hasAnyRole('EMPLOYEE','ADMIN')")
    public KycResponse getKycByUserId(
            @PathVariable Long userId
    ) {
        return kycService.getKycByUserId(userId);
    }


    @PutMapping("/user/{userId}/approve")
    @PreAuthorize("hasAnyRole('EMPLOYEE','ADMIN')")
    public void approveKyc(
            @PathVariable Long userId
    ) {
        kycService.approveKyc(userId);
    }


    @PutMapping("/user/{userId}/reject")
    @PreAuthorize("hasAnyRole('EMPLOYEE','ADMIN')")
    public void rejectKyc(
            @PathVariable Long userId,
            @RequestParam String remarks
    ) {
        kycService.rejectKyc(userId, remarks);
    }
}


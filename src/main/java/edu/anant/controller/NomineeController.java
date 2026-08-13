package edu.anant.controller;

import edu.anant.dto.request.AddNomineeRequest;
import edu.anant.dto.response.NomineeResponse;
import edu.anant.service.NomineeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/nominees")
@RequiredArgsConstructor
public class NomineeController {

    private final NomineeService nomineeService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize("hasRole('CUSTOMER')")
    public NomineeResponse addNominee(
            @Valid @RequestBody AddNomineeRequest request
    ) {
        return nomineeService.addNominee(request);
    }

    @GetMapping
    @PreAuthorize("hasRole('CUSTOMER')")
    public List<NomineeResponse> getMyNominees() {
        return nomineeService.getMyNominees();
    }

    @GetMapping("/{nomineeId}")
    @PreAuthorize("hasRole('CUSTOMER')")
    public NomineeResponse getNominee(
            @PathVariable Long nomineeId
    ) {
        return nomineeService.getNominee(nomineeId);
    }

    @DeleteMapping("/{nomineeId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @PreAuthorize("hasRole('CUSTOMER')")
    public void deleteNominee(
            @PathVariable Long nomineeId
    ) {
        nomineeService.deleteNominee(nomineeId);
    }

    @PatchMapping("/{nomineeId}/primary")
    @ResponseStatus(HttpStatus.OK)
    @PreAuthorize("hasRole('CUSTOMER')")
    public void makePrimaryNominee(
            @PathVariable Long nomineeId
    ) {
        nomineeService.makePrimaryNominee(nomineeId);
    }
}
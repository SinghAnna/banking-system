package edu.anant.controller;

import edu.anant.dto.request.TransferRequest;
import edu.anant.dto.response.TransactionResponse;
import edu.anant.service.TransactionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import edu.anant.dto.request.DepositRequest;
import edu.anant.dto.request.WithdrawRequest;
import edu.anant.dto.response.DepositResponse;
import edu.anant.dto.response.WithdrawResponse;

@RestController
@RequestMapping("/api/transactions")
@RequiredArgsConstructor
public class TransactionController {

    private final TransactionService transactionService;


    @PostMapping("/deposit")
    @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize("hasRole('CUSTOMER')")
    public DepositResponse deposit(
            @Valid @RequestBody DepositRequest request
    ) {
        return transactionService.deposit(request);
    }

    @PostMapping("/withdraw")
    @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize("hasRole('CUSTOMER')")
    public WithdrawResponse withdraw(
            @Valid @RequestBody WithdrawRequest request
    ) {
        return transactionService.withdraw(request);
    }

    @PostMapping("/transfer")
    @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize("hasRole('CUSTOMER')")
    public TransactionResponse transfer(
            @Valid @RequestBody TransferRequest request
    ) {
        return transactionService.transfer(request);
    }

    @GetMapping("/{referenceNumber}")
    @PreAuthorize("hasAnyRole('CUSTOMER','EMPLOYEE','ADMIN')")
    public TransactionResponse getTransaction(
            @PathVariable String referenceNumber
    ) {
        return transactionService.getTransaction(referenceNumber);
    }

    @GetMapping("/me")
    @PreAuthorize("hasRole('CUSTOMER')")
    public Page<TransactionResponse> getMyTransactions(
            @PageableDefault(size = 10, sort = "transactionDate")
            Pageable pageable
    ) {
        return transactionService.getMyTransactions(pageable);
    }

    @GetMapping("/sent")
    @PreAuthorize("hasRole('CUSTOMER')")
    public Page<TransactionResponse> getSentTransactions(
            @PageableDefault(size = 10, sort = "transactionDate")
            Pageable pageable
    ) {
        return transactionService.getSentTransactions(pageable);
    }

    @GetMapping("/received")
    @PreAuthorize("hasRole('CUSTOMER')")
    public Page<TransactionResponse> getReceivedTransactions(
            @PageableDefault(size = 10, sort = "transactionDate")
            Pageable pageable
    ) {
        return transactionService.getReceivedTransactions(pageable);
    }
}
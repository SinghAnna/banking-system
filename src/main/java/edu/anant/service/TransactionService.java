package edu.anant.service;

import edu.anant.dto.request.DepositRequest;
import edu.anant.dto.request.TransferRequest;
import edu.anant.dto.request.WithdrawRequest;
import edu.anant.dto.response.DepositResponse;
import edu.anant.dto.response.TransactionResponse;
import edu.anant.dto.response.WithdrawResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface TransactionService {

    DepositResponse deposit(DepositRequest request);

    WithdrawResponse withdraw(WithdrawRequest request);

    TransactionResponse transfer(TransferRequest request);

    TransactionResponse getTransaction(String referenceNumber);

    Page<TransactionResponse> getMyTransactions(Pageable pageable);

    Page<TransactionResponse> getSentTransactions(Pageable pageable);

    Page<TransactionResponse> getReceivedTransactions(Pageable pageable);
}
package edu.anant.service.impl;

import edu.anant.dto.request.DepositRequest;
import edu.anant.dto.request.TransferRequest;
import edu.anant.dto.request.WithdrawRequest;
import edu.anant.dto.response.DepositResponse;
import edu.anant.dto.response.TransactionResponse;
import edu.anant.dto.response.WithdrawResponse;
import edu.anant.entity.Account;
import edu.anant.entity.Transaction;
import edu.anant.enums.AccountStatus;
import edu.anant.enums.TransactionStatus;
import edu.anant.enums.TransactionType;
import edu.anant.exception.ResourceNotFoundException;
import edu.anant.mapper.DepositMapper;
import edu.anant.mapper.TransactionMapper;
import edu.anant.mapper.WithdrawMapper;
import edu.anant.repository.AccountRepository;
import edu.anant.repository.TransactionRepository;
import edu.anant.security.service.CurrentUserService;
import edu.anant.service.TransactionService;
import edu.anant.util.TransactionReferenceGenerator;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class TransactionServiceImpl implements TransactionService {

    private final TransactionRepository transactionRepository;

    private final AccountRepository accountRepository;

    private final TransactionMapper transactionMapper;

    private final CurrentUserService currentUserService;

    private final TransactionReferenceGenerator transactionReferenceGenerator;

    private final DepositMapper depositMapper;

    private final WithdrawMapper withdrawMapper;

    @Override
    @Transactional
    public DepositResponse deposit(DepositRequest request) {

        Long userId = currentUserService.getUserId();

        Account account = accountRepository
                .findByUserIdAndAccountType(
                        userId,
                        request.getAccountType()
                )
                .orElseThrow(() ->
                        new ResourceNotFoundException("Account not found"));

        if (account.getAccountStatus() != AccountStatus.ACTIVE) {
            throw new IllegalArgumentException("Account is not active");
        }

        account.setBalance(
                account.getBalance().add(request.getAmount())
        );

        account.setAvailableBalance(account.getBalance());

        accountRepository.save(account);

        Transaction transaction = Transaction.builder()
                .referenceNumber(transactionReferenceGenerator.generate())
                .transactionType(TransactionType.DEPOSIT)
                .transactionStatus(TransactionStatus.SUCCESS)
                .amount(request.getAmount())
                .remarks(request.getRemarks())
                .transactionDate(LocalDateTime.now())
                .receiverAccount(account)
                .build();

        transaction = transactionRepository.save(transaction);

        return depositMapper.toResponse(transaction);
    }

    @Override
    @Transactional
    public WithdrawResponse withdraw(WithdrawRequest request) {

        Long userId = currentUserService.getUserId();

        Account account = accountRepository
                .findByUserIdAndAccountType(
                        userId,
                        request.getAccountType()
                )
                .orElseThrow(() ->
                        new ResourceNotFoundException("Account not found"));

        if (account.getAccountStatus() != AccountStatus.ACTIVE) {
            throw new IllegalArgumentException("Account is not active");
        }

        if (account.getBalance().compareTo(request.getAmount()) < 0) {
            throw new IllegalArgumentException("Insufficient balance");
        }

        if (account.getAvailableBalance().compareTo(request.getAmount()) < 0) {
            throw new IllegalArgumentException("Insufficient available balance");
        }

        account.setBalance(
                account.getBalance().subtract(request.getAmount())
        );

        account.setAvailableBalance(account.getBalance());

        accountRepository.save(account);

        Transaction transaction = Transaction.builder()
                .referenceNumber(transactionReferenceGenerator.generate())
                .transactionType(TransactionType.WITHDRAW)
                .transactionStatus(TransactionStatus.SUCCESS)
                .amount(request.getAmount())
                .remarks(request.getRemarks())
                .transactionDate(LocalDateTime.now())
                .senderAccount(account)
                .build();

        transaction = transactionRepository.save(transaction);

        return withdrawMapper.toResponse(transaction);
    }

    @Override
    @Transactional
    public TransactionResponse transfer(TransferRequest request) {

        Long userId = currentUserService.getUserId();

        // Sender Account
        Account sender = accountRepository
                .findByUserIdAndAccountType(
                        userId,
                        request.getAccountType()
                )
                .orElseThrow(() ->
                        new ResourceNotFoundException("Sender account not found"));

        // Receiver Account
        Account receiver = accountRepository
                .findByAccountNumber(request.getReceiverAccountNumber())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Receiver account not found"));

        // Sender account active?
        if (sender.getAccountStatus() != AccountStatus.ACTIVE) {
            throw new IllegalArgumentException("Sender account is not active");
        }

        // Receiver account active?
        if (receiver.getAccountStatus() != AccountStatus.ACTIVE) {
            throw new IllegalArgumentException("Receiver account is not active");
        }

        // Self transfer
        if (sender.getAccountNumber().equals(receiver.getAccountNumber())) {
            throw new IllegalArgumentException(
                    "Cannot transfer money to the same account"
            );
        }

        // Sufficient balance
        if (sender.getBalance().compareTo(request.getAmount()) < 0) {
            throw new IllegalArgumentException("Insufficient balance");
        }

        if (sender.getAvailableBalance().compareTo(request.getAmount()) < 0) {
            throw new IllegalArgumentException("Insufficient available balance");
        }

        // Debit sender
        sender.setBalance(
                sender.getBalance().subtract(request.getAmount())
        );

        sender.setAvailableBalance(sender.getBalance());

        // Credit receiver
        receiver.setBalance(
                receiver.getBalance().add(request.getAmount())
        );

        receiver.setAvailableBalance(receiver.getBalance());

        accountRepository.save(sender);
        accountRepository.save(receiver);

        Transaction transaction = Transaction.builder()
                .referenceNumber(transactionReferenceGenerator.generate())
                .transactionType(TransactionType.TRANSFER)
                .transactionStatus(TransactionStatus.SUCCESS)
                .amount(request.getAmount())
                .remarks(request.getRemarks())
                .transactionDate(LocalDateTime.now())
                .senderAccount(sender)
                .receiverAccount(receiver)
                .build();

        transaction = transactionRepository.save(transaction);

        return transactionMapper.toResponse(transaction);
    }



    @Override
    public TransactionResponse getTransaction(String referenceNumber) {

        Transaction transaction = transactionRepository
                .findByReferenceNumber(referenceNumber)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Transaction not found"));

        return transactionMapper.toResponse(transaction);
    }

    @Override
    @Transactional
    public Page<TransactionResponse> getMyTransactions(Pageable pageable) {

        Long userId = currentUserService.getUserId();

        return transactionRepository
                .findBySenderAccountUserIdOrReceiverAccountUserId(
                        userId,
                        userId,
                        pageable
                )
                .map(transactionMapper::toResponse);
    }

    @Override
    @Transactional
    public Page<TransactionResponse> getSentTransactions(Pageable pageable) {

        Long userId = currentUserService.getUserId();

        return transactionRepository
                .findBySenderAccountUserId(userId, pageable)
                .map(transactionMapper::toResponse);
    }

    @Override
    @Transactional
    public Page<TransactionResponse> getReceivedTransactions(Pageable pageable) {

        Long userId = currentUserService.getUserId();

        return transactionRepository
                .findByReceiverAccountUserId(userId, pageable)
                .map(transactionMapper::toResponse);
    }
}
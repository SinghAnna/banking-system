package edu.anant.service.impl;

import edu.anant.dto.request.CreateAccountRequest;
import edu.anant.dto.response.AccountResponse;
import edu.anant.entity.Account;
import edu.anant.entity.Branch;
import edu.anant.entity.User;
import edu.anant.enums.AccountStatus;
import edu.anant.exception.DuplicateResourceException;
import edu.anant.exception.ResourceNotFoundException;
import edu.anant.mapper.AccountMapper;
import edu.anant.repository.AccountRepository;
import edu.anant.repository.BranchRepository;
import edu.anant.repository.UserRepository;
import edu.anant.security.service.CurrentUserService;
import edu.anant.service.AccountService;
import edu.anant.util.AccountNumberGenerator;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AccountServiceImpl implements AccountService {

    private final AccountRepository accountRepository;

    private final BranchRepository branchRepository;

    private final AccountMapper accountMapper;

    private final AccountNumberGenerator accountNumberGenerator;

    private final CurrentUserService currentUserService;

//    @Override
//    @Transactional
//    public AccountResponse createAccount(CreateAccountRequest request) {
//
//        User user = userRepository.findById(request.getUserId())
//                .orElseThrow(() ->
//                        new ResourceNotFoundException("User not found"));
//
//        Branch branch = branchRepository.findById(request.getBranchId())
//                .orElseThrow(() ->
//                        new ResourceNotFoundException("Branch not found"));
//
//        if (!branch.getActive()) {
//            throw new IllegalArgumentException("Branch is inactive");
//        }
//
//        if (accountRepository.existsByUserIdAndAccountType(
//                user.getId(),
//                request.getAccountType()
//        )) {
//
//            throw new DuplicateResourceException(
//                    "User already has a "
//                            + request.getAccountType()
//                            + " account"
//            );
//        }
//
//        Account account = Account.builder()
//                .accountNumber(accountNumberGenerator.generate())
//                .accountType(request.getAccountType())
//                .accountStatus(AccountStatus.ACTIVE)
//                .balance(BigDecimal.ZERO)
//                .availableBalance(BigDecimal.ZERO)
//                .currency("INR")
//                .openingDate(LocalDate.now())
//                .user(user)
//                .branch(branch)
//                .build();
//
//        account = accountRepository.save(account);
//
//        return accountMapper.toResponse(account);
//    }

    @Override
    @Transactional
    public AccountResponse createAccount(CreateAccountRequest request) {

        User user = currentUserService.getCurrentUser();

        Branch branch = branchRepository.findById(request.getBranchId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Branch not found"));

        if (!branch.getActive()) {
            throw new IllegalArgumentException("Branch is inactive");
        }

        if (accountRepository.existsByUserIdAndAccountType(
                user.getId(),
                request.getAccountType()
        )) {

            throw new DuplicateResourceException(
                    "User already has a "
                            + request.getAccountType()
                            + " account"
            );
        }

        if (!Boolean.TRUE.equals(user.getEnabled())) {
            throw new IllegalArgumentException("User account is disabled");
        }

        if (!Boolean.TRUE.equals(user.getAccountNonLocked())) {
            throw new IllegalArgumentException("User account is locked");
        }

        Account account = Account.builder()
                .accountNumber(accountNumberGenerator.generate())
                .accountType(request.getAccountType())
                .accountStatus(AccountStatus.ACTIVE)
                .balance(BigDecimal.ZERO)
                .availableBalance(BigDecimal.ZERO)
                .currency("INR")
                .openingDate(LocalDate.now())
                .user(user)
                .branch(branch)
                .build();

        account = accountRepository.save(account);

        return accountMapper.toResponse(account);
    }



//    @Override
//    public AccountResponse getAccountById(Long id) {
//
//        Account account = accountRepository.findById(id)
//                .orElseThrow(() ->
//                        new ResourceNotFoundException("Account not found"));
//
//        return accountMapper.toResponse(account);
//    }

    @Override
    public List<AccountResponse> getMyAccounts() {

        Long userId = currentUserService.getUserId();

        return accountRepository.findByUserId(userId)
                .stream()
                .map(accountMapper::toResponse)
                .toList();
    }

    @Override
    public AccountResponse getMyAccount() {

        Long userId = currentUserService.getUserId();

        Account account = accountRepository.findByUserId(userId)
                .stream()
                .findFirst()
                .orElseThrow(() ->
                        new ResourceNotFoundException("Account not found"));

        return accountMapper.toResponse(account);
    }



    @Override
    public List<AccountResponse> getAllAccounts() {

        return accountRepository.findAll()
                .stream()
                .map(accountMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional
    public void blockAccount(Long id) {

        Account account = accountRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Account not found"));

        account.setAccountStatus(AccountStatus.BLOCKED);

        accountRepository.save(account);
    }

    @Override
    @Transactional
    public void activateAccount(Long id) {

        Account account = accountRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Account not found"));

        account.setAccountStatus(AccountStatus.ACTIVE);

        accountRepository.save(account);
    }

    @Override
    @Transactional
    public void closeAccount(Long id) {

        Account account = accountRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Account not found"));

        if (account.getBalance().compareTo(BigDecimal.ZERO) > 0) {
            throw new IllegalArgumentException(
                    "Account cannot be closed while balance is greater than zero"
            );
        }

        account.setAccountStatus(AccountStatus.CLOSED);

        accountRepository.save(account);
    }
}
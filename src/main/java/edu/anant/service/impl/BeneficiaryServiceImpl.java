package edu.anant.service.impl;

import edu.anant.dto.request.AddBeneficiaryRequest;
import edu.anant.dto.response.BeneficiaryResponse;
import edu.anant.entity.Account;
import edu.anant.entity.Beneficiary;
import edu.anant.entity.User;
import edu.anant.enums.AccountStatus;
import edu.anant.exception.DuplicateResourceException;
import edu.anant.exception.ResourceNotFoundException;
import edu.anant.mapper.BeneficiaryMapper;
import edu.anant.repository.AccountRepository;
import edu.anant.repository.BeneficiaryRepository;
import edu.anant.security.service.CurrentUserService;
import edu.anant.service.BeneficiaryService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BeneficiaryServiceImpl implements BeneficiaryService {

    private final BeneficiaryRepository beneficiaryRepository;
    private final BeneficiaryMapper beneficiaryMapper;
    private final CurrentUserService currentUserService;
    private final AccountRepository accountRepository;

//    @Transactional
//    @Override
//    public BeneficiaryResponse addBeneficiary(
//            AddBeneficiaryRequest request
//    ) {
//
//        User user = currentUserService.getCurrentUser();
//
//        // Duplicate beneficiary check
//        boolean exists = beneficiaryRepository
//                .findByUserId(user.getId())
//                .stream()
//                .anyMatch(b ->
//                        b.getAccountNumber()
//                                .equals(request.getAccountNumber())
//                );
//
//        if (exists) {
//            throw new DuplicateResourceException(
//                    "Beneficiary already exists"
//            );
//        }
//
//        Beneficiary beneficiary = Beneficiary.builder()
//                .beneficiaryName(request.getBeneficiaryName())
//                .accountNumber(request.getAccountNumber())
//                .ifscCode(request.getIfscCode())
//                .nickname(request.getNickname())
//                .active(true)
//                .user(user)
//                .build();
//
//        beneficiary = beneficiaryRepository.save(beneficiary);
//
//        return beneficiaryMapper.toResponse(beneficiary);
//    }

    @Transactional
    @Override
    public BeneficiaryResponse addBeneficiary(
            AddBeneficiaryRequest request
    ) {

        Long userId = currentUserService.getUserId();

        // 1. Duplicate beneficiary check
        boolean exists = beneficiaryRepository
                .existsByUserIdAndAccountNumber(
                        userId,
                        request.getAccountNumber()
                );

        if (exists) {
            throw new DuplicateResourceException(
                    "Beneficiary already exists"
            );
        }

        // 2. Actual account check
        Account account = accountRepository
                .findByAccountNumber(request.getAccountNumber())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Account does not exist"
                        )
                );

        // 3. Account active check
        if (account.getAccountStatus() != AccountStatus.ACTIVE) {
            throw new IllegalArgumentException(
                    "Beneficiary account is not active"
            );
        }

        // 4. IFSC verify
        if (!account.getBranch().getIfscCode()
                .equalsIgnoreCase(request.getIfscCode())) {

            throw new IllegalArgumentException(
                    "Invalid IFSC code for this account"
            );
        }

        // 5. Create beneficiary
        User user = currentUserService.getCurrentUser();

        Beneficiary beneficiary = Beneficiary.builder()
                .beneficiaryName(request.getBeneficiaryName())
                .accountNumber(account.getAccountNumber())
                .ifscCode(request.getIfscCode())
                .nickname(request.getNickname())
                .active(true)
                .user(user)
                .build();

        beneficiary = beneficiaryRepository.save(beneficiary);

        return beneficiaryMapper.toResponse(beneficiary);
    }

    @Override
    public List<BeneficiaryResponse> getMyBeneficiaries() {

        Long userId = currentUserService.getUserId();

        return beneficiaryRepository
                .findByUserId(userId)
                .stream()
                .map(beneficiaryMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional
    public void deleteBeneficiary(Long id) {

        Long userId = currentUserService.getUserId();

        Beneficiary beneficiary = beneficiaryRepository
                .findByIdAndUserId(id, userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Beneficiary not found"
                        ));

        beneficiaryRepository.delete(beneficiary);
    }

    @Override
    @Transactional
    public void activateBeneficiary(Long id) {

        Long userId = currentUserService.getUserId();

        Beneficiary beneficiary = beneficiaryRepository
                .findByIdAndUserId(id, userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Beneficiary not found"
                        ));

        beneficiary.setActive(true);

        beneficiaryRepository.save(beneficiary);
    }

    @Override
    @Transactional
    public void deactivateBeneficiary(Long id) {

        Long userId = currentUserService.getUserId();

        Beneficiary beneficiary = beneficiaryRepository
                .findByIdAndUserId(id, userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Beneficiary not found"
                        ));

        beneficiary.setActive(false);

        beneficiaryRepository.save(beneficiary);
    }


}
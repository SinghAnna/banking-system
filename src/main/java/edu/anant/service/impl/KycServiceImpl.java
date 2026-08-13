package edu.anant.service.impl;

import edu.anant.dto.request.KycRequest;
import edu.anant.dto.response.KycResponse;
import edu.anant.entity.Kyc;
import edu.anant.entity.User;
import edu.anant.enums.KycStatus;
import edu.anant.exception.DuplicateResourceException;
import edu.anant.exception.ResourceNotFoundException;
import edu.anant.mapper.KycMapper;
import edu.anant.repository.KycRepository;
import edu.anant.security.service.CurrentUserService;
import edu.anant.service.KycService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class KycServiceImpl implements KycService {

    private final KycRepository kycRepository;
    private final KycMapper kycMapper;
    private final CurrentUserService currentUserService;

    @Override
    @Transactional
    public KycResponse submitKyc(KycRequest request) {

        User user = currentUserService.getCurrentUser();

        // User already has KYC
        if (kycRepository.findByUserId(user.getId()).isPresent()) {
            throw new DuplicateResourceException(
                    "KYC already submitted"
            );
        }

        // PAN already registered
        if (kycRepository.findByPanNumber(request.getPanNumber()).isPresent()) {
            throw new DuplicateResourceException(
                    "PAN number already registered"
            );
        }

        // Aadhaar already registered
        if (kycRepository.findByAadhaarNumber(request.getAadhaarNumber()).isPresent()) {
            throw new DuplicateResourceException(
                    "Aadhaar number already registered"
            );
        }

        Kyc kyc = Kyc.builder()
                .panNumber(request.getPanNumber())
                .aadhaarNumber(request.getAadhaarNumber())
                .submittedDate(LocalDate.now())
                .status(KycStatus.PENDING)
                .user(user)
                .build();

        kyc = kycRepository.save(kyc);

        return kycMapper.toResponse(kyc);
    }

    @Override
    public KycResponse getMyKyc() {

        Long userId = currentUserService.getUserId();

        Kyc kyc = kycRepository
                .findByUserId(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "KYC not found"
                        ));

        return kycMapper.toResponse(kyc);
    }

    @Override
    public KycResponse getKycByUserId(Long userId) {

        Kyc kyc = kycRepository
                .findByUserId(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "KYC not found"
                        ));

        return kycMapper.toResponse(kyc);
    }

    @Override
    @Transactional
    public void approveKyc(Long userId) {

        Kyc kyc = kycRepository
                .findByUserId(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "KYC not found"
                        ));

        kyc.setStatus(KycStatus.APPROVED);
        kyc.setVerifiedDate(LocalDate.now());
        kyc.setRemarks(null);

        kycRepository.save(kyc);
    }

    @Override
    @Transactional
    public void rejectKyc(Long userId, String remarks) {

        Kyc kyc = kycRepository
                .findByUserId(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "KYC not found"
                        ));

        kyc.setStatus(KycStatus.REJECTED);
        kyc.setVerifiedDate(LocalDate.now());
        kyc.setRemarks(remarks);

        kycRepository.save(kyc);
    }
}
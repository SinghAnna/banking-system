package edu.anant.service;

import edu.anant.dto.request.KycRequest;
import edu.anant.dto.response.KycResponse;

public interface KycService {
    KycResponse submitKyc(KycRequest request);

    KycResponse getMyKyc();

    KycResponse getKycByUserId(Long userId);

    void approveKyc(Long userId);

    void rejectKyc(Long userId, String remarks);
}

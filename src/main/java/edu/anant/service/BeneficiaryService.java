package edu.anant.service;

import edu.anant.dto.request.AddBeneficiaryRequest;
import edu.anant.dto.response.BeneficiaryResponse;
import jakarta.transaction.Transactional;

import java.util.List;

public interface BeneficiaryService {

    BeneficiaryResponse addBeneficiary(
            AddBeneficiaryRequest request
    );



    List<BeneficiaryResponse> getMyBeneficiaries();

    void deleteBeneficiary(Long id);

    void activateBeneficiary(Long id);

    void deactivateBeneficiary(Long id);
}

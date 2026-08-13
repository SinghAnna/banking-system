package edu.anant.service;

import edu.anant.dto.request.AddNomineeRequest;
import edu.anant.dto.response.NomineeResponse;

import java.util.List;

public interface NomineeService {

    NomineeResponse addNominee(
            AddNomineeRequest request
    );

    List<NomineeResponse> getMyNominees();

    NomineeResponse getNominee(Long nomineeId);

    void deleteNominee(Long nomineeId);

    void makePrimaryNominee(Long nomineeId);
}
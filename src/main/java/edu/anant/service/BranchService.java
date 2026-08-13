package edu.anant.service;

import edu.anant.dto.request.CreateBranchRequest;
import edu.anant.dto.response.BranchResponse;

import java.util.List;

public interface BranchService {

    BranchResponse createBranch(CreateBranchRequest request);

    BranchResponse getBranch(Long id);

    List<BranchResponse> getAllBranches();

    void activateBranch(Long id);

    void deactivateBranch(Long id);

    void deleteBranch(Long id);
}

package edu.anant.service.impl;

import edu.anant.dto.request.CreateBranchRequest;
import edu.anant.dto.response.BranchResponse;
import edu.anant.entity.Branch;
import edu.anant.entity.BranchAddress;
import edu.anant.entity.User;
import edu.anant.exception.DuplicateResourceException;
import edu.anant.exception.ResourceNotFoundException;
import edu.anant.mapper.BranchMapper;
import edu.anant.repository.BranchRepository;
import edu.anant.security.service.CurrentUserService;
import edu.anant.service.BranchService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BranchServiceImpl implements BranchService {

    private final BranchRepository branchRepository;
    private final BranchMapper branchMapper;

    @Override
    @Transactional
    public BranchResponse createBranch(CreateBranchRequest request) {

        if (branchRepository.existsByIfscCode(request.getIfscCode())) {
            throw new DuplicateResourceException("IFSC code already exists");
        }

        Branch branch = branchMapper.toEntity(request);

        branch.setActive(true);


        BranchAddress address = branchMapper.toEntity(request.getAddress());

        branch.setAddress(address);
        address.setBranch(branch);

        branch = branchRepository.save(branch);

        return branchMapper.toResponse(branch);
    }

    @Override
    public BranchResponse getBranch(Long id) {

        Branch branch = branchRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Branch not found"));

        return branchMapper.toResponse(branch);
    }

    @Override
    public List<BranchResponse> getAllBranches() {

        return branchRepository.findAll()
                .stream()
                .map(branchMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional
    public void activateBranch(Long id) {

        Branch branch = branchRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Branch not found"));

        branch.setActive(true);

        branchRepository.save(branch);
    }

    @Override
    @Transactional
    public void deactivateBranch(Long id) {

        Branch branch = branchRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Branch not found"));

        branch.setActive(false);

        branchRepository.save(branch);
    }

    @Override
    @Transactional
    public void deleteBranch(Long id) {

        Branch branch = branchRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Branch not found"));

        if (!branch.getAccounts().isEmpty()) {
            throw new IllegalArgumentException(
                    "Cannot delete branch because accounts exist"
            );
        }

        branchRepository.delete(branch);
    }
}
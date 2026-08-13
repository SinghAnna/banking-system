package edu.anant.mapper;

import edu.anant.dto.request.BranchAddressRequest;
import edu.anant.dto.request.CreateBranchRequest;
import edu.anant.dto.response.BranchAddressResponse;
import edu.anant.dto.response.BranchResponse;
import edu.anant.entity.Branch;
import edu.anant.entity.BranchAddress;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface BranchMapper {

    Branch toEntity(CreateBranchRequest request);

    BranchResponse toResponse(Branch branch);

    BranchAddress toEntity(BranchAddressRequest request);

    BranchAddressResponse toResponse(BranchAddress address);
}
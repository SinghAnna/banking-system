package edu.anant.mapper;

import edu.anant.dto.response.KycResponse;
import edu.anant.entity.Kyc;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface KycMapper {

    @Mapping(source = "panNumber", target = "panNumber")
    @Mapping(source = "aadhaarNumber", target = "aadhaarNumber")
    @Mapping(source = "status", target = "status")
    @Mapping(source = "submittedDate", target = "submittedDate")
    @Mapping(source = "verifiedDate", target = "verifiedDate")
    @Mapping(source = "remarks", target = "remarks")
    KycResponse toResponse(Kyc kyc);
}
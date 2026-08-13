package edu.anant.mapper;

import edu.anant.dto.response.NomineeResponse;
import edu.anant.entity.Nominee;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface NomineeMapper {

    @Mapping(source = "id", target = "id")
    @Mapping(source = "fullName", target = "fullName")
    @Mapping(source = "dateOfBirth", target = "dateOfBirth")
    @Mapping(source = "relationship", target = "relationship")
    @Mapping(source = "mobileNumber", target = "mobileNumber")
    @Mapping(source = "address", target = "address")
    @Mapping(source = "primaryNominee", target = "primaryNominee")
    @Mapping(source = "account.accountNumber", target = "accountNumber")
    NomineeResponse toResponse(Nominee nominee);
}
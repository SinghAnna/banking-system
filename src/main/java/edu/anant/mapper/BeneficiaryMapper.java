//package edu.anant.mapper;
//
//
//import edu.anant.dto.response.BeneficiaryResponse;
//import edu.anant.entity.Beneficiary;
//import org.mapstruct.Mapper;
//
//@Mapper(componentModel = "spring")
//public interface BeneficiaryMapper {
//
//    BeneficiaryResponse toResponse(Beneficiary beneficiary);
//
//}

package edu.anant.mapper;

import edu.anant.dto.response.BeneficiaryResponse;
import edu.anant.entity.Beneficiary;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface BeneficiaryMapper {

    @Mapping(source = "id", target = "id")
    @Mapping(source = "beneficiaryName", target = "beneficiaryName")
    @Mapping(source = "accountNumber", target = "accountNumber")
    @Mapping(source = "ifscCode", target = "ifscCode")
    @Mapping(source = "nickname", target = "nickname")
    BeneficiaryResponse toResponse(Beneficiary beneficiary);
}

package edu.anant.mapper;


//import edu.anant.dto.request.RegisterRequest;
//import edu.anant.dto.response.UserResponse;
//import edu.anant.entity.User;
//import org.mapstruct.Mapper;
//
//@Mapper(componentModel = "spring")
//public interface UserMapper {
//
//    User toEntity(RegisterRequest request);
//
//    UserResponse toResponse(User user);
//
//}

import edu.anant.dto.request.RegisterRequest;
import edu.anant.dto.response.UserResponse;
import edu.anant.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
@Mapper(componentModel = "spring")
public interface UserMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "role", ignore = true)
    @Mapping(target = "address", ignore = true)
    @Mapping(target = "accounts", ignore = true)
    @Mapping(target = "beneficiaries", ignore = true)
    @Mapping(target = "kyc", ignore = true)
    @Mapping(target = "refreshToken", ignore = true)
    @Mapping(target = "enabled", ignore = true)
    @Mapping(target = "accountNonLocked", ignore = true)
    User toEntity(RegisterRequest request);

    UserResponse toResponse(User user);
}
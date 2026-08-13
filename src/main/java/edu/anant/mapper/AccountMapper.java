package edu.anant.mapper;


import edu.anant.dto.response.AccountResponse;
import edu.anant.entity.Account;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface AccountMapper {

    @Mapping(
            target = "ownerName",
            expression = "java(account.getUser().getFirstName() + \" \" + account.getUser().getLastName())"
    )
    @Mapping(target = "branchName", source = "branch.branchName")
    @Mapping(target = "ifscCode", source = "branch.ifscCode")
    AccountResponse toResponse(Account account);
}
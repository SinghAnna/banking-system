package edu.anant.mapper;

import edu.anant.dto.response.WithdrawResponse;
import edu.anant.entity.Transaction;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface WithdrawMapper {

    @Mapping(source = "senderAccount.accountNumber", target = "accountNumber")

    @Mapping(
            target = "accountHolderName",
            expression = "java(transaction.getSenderAccount().getUser().getFirstName() + \" \" + transaction.getSenderAccount().getUser().getLastName())"
    )

    @Mapping(source = "amount", target = "withdrawnAmount")

    @Mapping(source = "senderAccount.availableBalance", target = "remainingBalance")

    @Mapping(source = "transactionStatus", target = "transactionStatus")

    @Mapping(source = "remarks", target = "remarks")

    @Mapping(source = "transactionDate", target = "transactionDate")

    WithdrawResponse toResponse(Transaction transaction);
}
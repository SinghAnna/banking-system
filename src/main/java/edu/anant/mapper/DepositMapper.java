package edu.anant.mapper;

import edu.anant.dto.response.DepositResponse;
import edu.anant.entity.Transaction;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface DepositMapper {

    @Mapping(source = "referenceNumber", target = "referenceNumber")

    @Mapping(source = "receiverAccount.accountNumber", target = "accountNumber")

    @Mapping(
            target = "accountHolderName",
            expression = "java(transaction.getReceiverAccount().getUser().getFirstName() + \" \" + transaction.getReceiverAccount().getUser().getLastName())"
    )

    @Mapping(source = "amount", target = "depositedAmount")

    @Mapping(source = "receiverAccount.availableBalance", target = "availableBalance")

    @Mapping(source = "transactionStatus", target = "transactionStatus")

    @Mapping(source = "remarks", target = "remarks")

    @Mapping(source = "transactionDate", target = "transactionDate")
    DepositResponse toResponse(Transaction transaction);
}
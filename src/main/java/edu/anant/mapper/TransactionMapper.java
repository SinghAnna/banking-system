package edu.anant.mapper;

import edu.anant.dto.response.TransactionResponse;
import edu.anant.entity.Transaction;
import edu.anant.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface TransactionMapper {

    @Mapping(
            source = "senderAccount.accountNumber",
            target = "senderAccountNumber"
    )
    @Mapping(
            source = "receiverAccount.accountNumber",
            target = "receiverAccountNumber"
    )
    @Mapping(
            target = "senderName",
            expression = "java(getSenderName(transaction))"
    )
    @Mapping(
            target = "receiverName",
            expression = "java(getReceiverName(transaction))"
    )
    TransactionResponse toResponse(Transaction transaction);


    default String getSenderName(Transaction transaction) {

        if (transaction.getSenderAccount() == null) {
            return null;
        }

        User user = transaction.getSenderAccount().getUser();

        if (user == null) {
            return null;
        }

        return user.getFirstName() + " " + user.getLastName();
    }


    default String getReceiverName(Transaction transaction) {

        if (transaction.getReceiverAccount() == null) {
            return null;
        }

        User user = transaction.getReceiverAccount().getUser();

        if (user == null) {
            return null;
        }

        return user.getFirstName() + " " + user.getLastName();
    }
}
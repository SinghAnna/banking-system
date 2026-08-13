package edu.anant.dto.response;

import edu.anant.enums.TransactionStatus;
import edu.anant.enums.TransactionType;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TransactionResponse {

    private String referenceNumber;

    private TransactionType transactionType;

    private TransactionStatus transactionStatus;

    private BigDecimal amount;

    private String senderAccountNumber;

    private String senderName;

    private String receiverAccountNumber;

    private String receiverName;

    private String remarks;

    private LocalDateTime transactionDate;
}
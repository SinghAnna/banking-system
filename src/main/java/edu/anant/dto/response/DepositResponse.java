package edu.anant.dto.response;

import edu.anant.enums.TransactionStatus;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DepositResponse {

    private String referenceNumber;

    private String accountNumber;

    private String accountHolderName;

    private BigDecimal depositedAmount;

    private BigDecimal availableBalance;

    private TransactionStatus transactionStatus;

    private String remarks;

    private LocalDateTime transactionDate;
}
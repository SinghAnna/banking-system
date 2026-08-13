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
public class WithdrawResponse {

    private String referenceNumber;

    private String accountNumber;

    private String accountHolderName;

    private BigDecimal withdrawnAmount;

    private BigDecimal remainingBalance;

    private TransactionStatus transactionStatus;

    private String remarks;

    private LocalDateTime transactionDate;
}
package edu.anant.dto.response;

import edu.anant.enums.AccountStatus;
import edu.anant.enums.AccountType;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AccountResponse {

    private Long id;

    private String accountNumber;

    private AccountType accountType;

    private AccountStatus accountStatus;

    private BigDecimal balance;

    private BigDecimal availableBalance;

    private String currency;

    private String ifscCode;

    private String ownerName;

    private String branchName;

    private LocalDate openingDate;
}
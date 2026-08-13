package edu.anant.dto.request;

import edu.anant.enums.AccountType;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class WithdrawRequest {

    @NotNull
    private AccountType accountType;

    @NotNull
    @DecimalMin(value = "1.00")
    private BigDecimal amount;

    private String remarks;
}
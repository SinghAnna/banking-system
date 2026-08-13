package edu.anant.dto.request;


import edu.anant.enums.AccountType;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateAccountRequest {

    @NotNull(message = "Branch Id is required")
    private Long branchId;

    @NotNull(message = "Account Type is required")
    private AccountType accountType;

}
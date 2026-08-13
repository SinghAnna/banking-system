package edu.anant.dto.request;



import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AddBeneficiaryRequest {

    @NotBlank
    private String beneficiaryName;

    @NotBlank
    private String accountNumber;

    @NotBlank
    private String ifscCode;

    private String nickname;

}
package edu.anant.dto.response;



import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BeneficiaryResponse {

    private Long id;

    private String beneficiaryName;

    private String accountNumber;

    private String ifscCode;

    private String nickname;

}

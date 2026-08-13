package edu.anant.dto.response;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BranchResponse {

    private Long id;
    private String branchName;
    private String ifscCode;
    private String bankName;
    private String phoneNumber;
    private Boolean active;

    private BranchAddressResponse address;
}
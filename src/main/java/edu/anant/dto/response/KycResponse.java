package edu.anant.dto.response;

import edu.anant.enums.KycStatus;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class KycResponse {

    private String panNumber;

    private String aadhaarNumber;

    private KycStatus status;

    private LocalDate submittedDate;

    private LocalDate verifiedDate;

    private String remarks;
}
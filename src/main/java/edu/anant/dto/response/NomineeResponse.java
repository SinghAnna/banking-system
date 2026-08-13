package edu.anant.dto.response;



import edu.anant.enums.RelationshipType;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class NomineeResponse {

    private Long id;

    private String fullName;

    private LocalDate dateOfBirth;

    private RelationshipType relationship;

    private String mobileNumber;

    private String address;

    private Boolean primaryNominee;

    private String accountNumber;
}
package edu.anant.dto.request;



import edu.anant.enums.RelationshipType;
import lombok.*;

import java.time.LocalDate;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AddNomineeRequest {

    private Long accountId;

    private String fullName;

    private LocalDate dateOfBirth;

    private RelationshipType relationship;

    private String mobileNumber;

    private String address;

    private Boolean primaryNominee;
}
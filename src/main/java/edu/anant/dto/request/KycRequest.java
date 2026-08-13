package edu.anant.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class KycRequest {

    @NotBlank
    @Pattern(
            regexp = "[A-Z]{5}[0-9]{4}[A-Z]",
            message = "Invalid PAN number"
    )
    private String panNumber;

    @NotBlank
    @Pattern(
            regexp = "\\d{12}",
            message = "Aadhaar must contain exactly 12 digits"
    )
    private String aadhaarNumber;
}
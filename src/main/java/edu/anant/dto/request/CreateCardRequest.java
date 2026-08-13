package edu.anant.dto.request;

import edu.anant.enums.CardType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateCardRequest {

    @NotNull
    private Long accountId;

    @NotNull
    private CardType cardType;

    @NotBlank
    @Size(min = 4, max = 4)
    private String pin;
}
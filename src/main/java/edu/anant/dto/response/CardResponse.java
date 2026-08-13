package edu.anant.dto.response;

import edu.anant.enums.CardStatus;
import edu.anant.enums.CardType;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CardResponse {

    private Long id;

    private String cardNumber;

    private CardType cardType;

    private CardStatus cardStatus;

    private LocalDate expiryDate;

    private Boolean contactlessEnabled;
}
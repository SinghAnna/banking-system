package edu.anant.entity;


import edu.anant.enums.CardStatus;
import edu.anant.enums.CardType;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(
        name = "cards",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = "cardNumber")
        }
)
public class Card extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 16)
    private String cardNumber;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private CardType cardType;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @Builder.Default
    private CardStatus cardStatus = CardStatus.ACTIVE;

    @Column(nullable = false)
    private LocalDate expiryDate;

    // Store BCrypt hashed PIN only
    @Column(nullable = false)
    private String pin;

    @Column(nullable = false)
    @Builder.Default
    private Boolean contactlessEnabled = true;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "account_id", nullable = false)
    private Account account;

}

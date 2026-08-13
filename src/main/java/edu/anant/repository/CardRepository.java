package edu.anant.repository;

import edu.anant.entity.Card;
import edu.anant.entity.Account;
import edu.anant.enums.CardStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CardRepository extends JpaRepository<Card, Long> {

    Optional<Card> findByCardNumber(String cardNumber);

    List<Card> findByAccount(Account account);

    List<Card> findByAccountUserId(Long userId);

    Optional<Card> findByIdAndAccountUserId(
            Long cardId,
            Long userId
    );

    boolean existsByAccountIdAndCardType(
            Long accountId,
            edu.anant.enums.CardType cardType
    );

    long countByAccountIdAndCardStatus(
            Long accountId,
            CardStatus cardStatus
    );
}
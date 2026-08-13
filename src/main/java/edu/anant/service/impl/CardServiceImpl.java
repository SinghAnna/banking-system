package edu.anant.service.impl;

import edu.anant.dto.request.CreateCardRequest;
import edu.anant.dto.response.CardResponse;
import edu.anant.entity.Account;
import edu.anant.entity.Card;
import edu.anant.enums.AccountStatus;
import edu.anant.enums.CardStatus;
import edu.anant.exception.DuplicateResourceException;
import edu.anant.exception.ResourceNotFoundException;
import edu.anant.mapper.CardMapper;
import edu.anant.repository.AccountRepository;
import edu.anant.repository.CardRepository;
import edu.anant.security.service.CurrentUserService;
import edu.anant.service.CardService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CardServiceImpl implements CardService {

    private final CardRepository cardRepository;

    private final AccountRepository accountRepository;

    private final CardMapper cardMapper;

    private final CurrentUserService currentUserService;

    private final PasswordEncoder passwordEncoder;


    @Override
    @Transactional
    public CardResponse createCard(CreateCardRequest request) {

        Long userId = currentUserService.getUserId();

        // Find account belonging to current user
        Account account = accountRepository
                .findByIdAndUserId(
                        request.getAccountId(),
                        userId
                )
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Account not found"
                        ));

        // Account active?
        if (account.getAccountStatus() != AccountStatus.ACTIVE) {
            throw new IllegalArgumentException(
                    "Account is not active"
            );
        }

        // Check duplicate card type for account
        boolean exists = cardRepository
                .existsByAccountIdAndCardType(
                        account.getId(),
                        request.getCardType()
                );

        if (exists) {
            throw new DuplicateResourceException(
                    "This type of card already exists for this account"
            );
        }

        // Generate card number
        String cardNumber = generateCardNumber();

        Card card = Card.builder()
                .cardNumber(cardNumber)
                .cardType(request.getCardType())
                .cardStatus(CardStatus.ACTIVE)
                .expiryDate(LocalDate.now().plusYears(5))
                .pin(passwordEncoder.encode(request.getPin()))
                .contactlessEnabled(true)
                .account(account)
                .build();

        card = cardRepository.save(card);

        return cardMapper.toResponse(card);
    }


    @Override
    public List<CardResponse> getMyCards() {

        Long userId = currentUserService.getUserId();

        return cardRepository
                .findByAccountUserId(userId)
                .stream()
                .map(cardMapper::toResponse)
                .toList();
    }


    @Override
    public CardResponse getMyCard(Long cardId) {

        Long userId = currentUserService.getUserId();

        Card card = cardRepository
                .findByIdAndAccountUserId(
                        cardId,
                        userId
                )
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Card not found"
                        ));

        return cardMapper.toResponse(card);
    }


    @Override
    @Transactional
    public void blockCard(Long cardId) {

        Card card = getCardForCurrentUser(cardId);

        if (card.getCardStatus() == CardStatus.EXPIRED) {
            throw new IllegalArgumentException(
                    "Expired card cannot be blocked"
            );
        }

        card.setCardStatus(CardStatus.BLOCKED);

        cardRepository.save(card);
    }


    @Override
    @Transactional
    public void activateCard(Long cardId) {

        Card card = getCardForCurrentUser(cardId);

        if (card.getCardStatus() == CardStatus.EXPIRED) {
            throw new IllegalArgumentException(
                    "Expired card cannot be activated"
            );
        }

        card.setCardStatus(CardStatus.ACTIVE);

        cardRepository.save(card);
    }


    @Override
    @Transactional
    public void enableContactless(Long cardId) {

        Card card = getCardForCurrentUser(cardId);

        if (card.getCardStatus() != CardStatus.ACTIVE) {
            throw new IllegalArgumentException(
                    "Card is not active"
            );
        }

        card.setContactlessEnabled(true);

        cardRepository.save(card);
    }


    @Override
    @Transactional
    public void disableContactless(Long cardId) {

        Card card = getCardForCurrentUser(cardId);

        card.setContactlessEnabled(false);

        cardRepository.save(card);
    }


    private Card getCardForCurrentUser(Long cardId) {

        Long userId = currentUserService.getUserId();

        return cardRepository
                .findByIdAndAccountUserId(
                        cardId,
                        userId
                )
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Card not found"
                        ));
    }


    private String generateCardNumber() {

        String cardNumber;

        do {
            cardNumber = generate16DigitNumber();
        } while (cardRepository
                .findByCardNumber(cardNumber)
                .isPresent());

        return cardNumber;
    }


    private String generate16DigitNumber() {

        return UUID.randomUUID()
                .toString()
                .replace("-", "")
                .substring(0, 16);
    }
}
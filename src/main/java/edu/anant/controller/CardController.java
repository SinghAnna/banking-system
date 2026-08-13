package edu.anant.controller;

import edu.anant.dto.request.CreateCardRequest;
import edu.anant.dto.response.CardResponse;
import edu.anant.service.CardService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cards")
@RequiredArgsConstructor
public class CardController {

    private final CardService cardService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize("hasRole('CUSTOMER')")
    public CardResponse createCard(
            @Valid @RequestBody CreateCardRequest request
    ) {
        return cardService.createCard(request);
    }

    @GetMapping
    @PreAuthorize("hasRole('CUSTOMER')")
    public List<CardResponse> getMyCards() {
        return cardService.getMyCards();
    }

    @GetMapping("/{cardId}")
    @PreAuthorize("hasRole('CUSTOMER')")
    public CardResponse getMyCard(
            @PathVariable Long cardId
    ) {
        return cardService.getMyCard(cardId);
    }

    @PatchMapping("/{cardId}/block")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @PreAuthorize("hasRole('CUSTOMER')")
    public void blockCard(
            @PathVariable Long cardId
    ) {
        cardService.blockCard(cardId);
    }

    @PatchMapping("/{cardId}/activate")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @PreAuthorize("hasRole('CUSTOMER')")
    public void activateCard(
            @PathVariable Long cardId
    ) {
        cardService.activateCard(cardId);
    }

    @PatchMapping("/{cardId}/contactless/enable")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @PreAuthorize("hasRole('CUSTOMER')")
    public void enableContactless(
            @PathVariable Long cardId
    ) {
        cardService.enableContactless(cardId);
    }

    @PatchMapping("/{cardId}/contactless/disable")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @PreAuthorize("hasRole('CUSTOMER')")
    public void disableContactless(
            @PathVariable Long cardId
    ) {
        cardService.disableContactless(cardId);
    }
}
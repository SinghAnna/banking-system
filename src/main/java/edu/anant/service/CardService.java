package edu.anant.service;

import edu.anant.dto.request.CreateCardRequest;
import edu.anant.dto.response.CardResponse;

import java.util.List;

public interface CardService {

    CardResponse createCard(CreateCardRequest request);

    List<CardResponse> getMyCards();

    CardResponse getMyCard(Long cardId);

    void blockCard(Long cardId);

    void activateCard(Long cardId);

    void enableContactless(Long cardId);

    void disableContactless(Long cardId);
}
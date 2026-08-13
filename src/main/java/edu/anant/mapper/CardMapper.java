package edu.anant.mapper;

import edu.anant.dto.response.CardResponse;
import edu.anant.entity.Card;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CardMapper {

    @Mapping(target = "cardNumber", expression = "java(maskCardNumber(card.getCardNumber()))")
    @Mapping(source = "id", target = "id")
    @Mapping(source = "cardType", target = "cardType")
    @Mapping(source = "cardStatus", target = "cardStatus")
    @Mapping(source = "expiryDate", target = "expiryDate")
    @Mapping(source = "contactlessEnabled", target = "contactlessEnabled")
    CardResponse toResponse(Card card);

    default String maskCardNumber(String cardNumber) {

        if (cardNumber == null || cardNumber.length() < 4) {
            return cardNumber;
        }

        return "**** **** **** "
                + cardNumber.substring(cardNumber.length() - 4);
    }
}
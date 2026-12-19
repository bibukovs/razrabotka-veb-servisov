package ua.edu.kibit.creditlab2.mapper;

import ua.edu.kibit.creditlab2.dto.CardData;
import ua.edu.kibit.creditlab2.entity.Card;

public class CardMapper {

    private CardMapper() {
    }

    public static Card mapToCard(CardData cardData, Card card) {
        card.setEmail(cardData.getEmail());
        card.setAmount(cardData.getAmount());
        return card;
    }
}
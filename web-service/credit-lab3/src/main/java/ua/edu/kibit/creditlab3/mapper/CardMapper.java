package ua.edu.kibit.creditlab3.mapper;

import ua.edu.kibit.creditlab3.dto.CardData;
import ua.edu.kibit.creditlab3.entity.Card;

public class CardMapper {

    private CardMapper() {
    }

    public static Card mapToCard(CardData cardData, Card card) {
        card.setEmail(cardData.getEmail());
        card.setAmount(cardData.getAmount());
        return card;
    }

    public static CardData mapToCardData(Card card, CardData cardData) {
        cardData.setEmail(card.getEmail());
        cardData.setAmount(card.getAmount());
        return cardData;
    }
}
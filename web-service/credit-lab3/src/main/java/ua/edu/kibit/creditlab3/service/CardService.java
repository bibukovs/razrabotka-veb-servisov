package ua.edu.kibit.creditlab3.service;

import ua.edu.kibit.creditlab3.dto.CardData;

public interface CardService {

    void createCard(CardData cardData);

    CardData retrieveCard(String email);

    void updateCard(CardData cardData);

    void deleteCard(String email);
}
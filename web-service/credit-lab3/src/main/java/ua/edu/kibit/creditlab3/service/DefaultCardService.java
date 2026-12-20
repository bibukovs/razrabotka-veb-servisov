package ua.edu.kibit.creditlab3.service;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import ua.edu.kibit.creditlab3.dto.CardData;
import ua.edu.kibit.creditlab3.entity.Card;
import ua.edu.kibit.creditlab3.mapper.CardMapper;
import ua.edu.kibit.creditlab3.repository.CardRepository;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class DefaultCardService implements CardService {

    private final CardRepository cardRepository;

    @Override
    public void createCard(CardData cardData) {
        if (cardRepository.findByEmail(cardData.getEmail()).isPresent()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Card already exists for email " + cardData.getEmail());
        }
        Card card = CardMapper.mapToCard(cardData, new Card());
        card.setCreatedAt(LocalDateTime.now());
        card.setCreatedBy("Credit");
        cardRepository.save(card);
    }

    @Override
    public CardData retrieveCard(String email) {
        Card card = findCard(email);
        return CardMapper.mapToCardData(card, new CardData());
    }

    @Override
    public void updateCard(CardData cardData) {
        Card card = findCard(cardData.getEmail());
        CardMapper.mapToCard(cardData, card);
        card.setUpdatedAt(LocalDateTime.now());
        card.setUpdatedBy("Credit");
        cardRepository.save(card);
    }

    @Override
    public void deleteCard(String email) {
        cardRepository.delete(findCard(email));
    }

    private Card findCard(String email) {
        return cardRepository.findByEmail(email)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Card not found for email " + email));
    }
}
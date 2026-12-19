package ua.edu.kibit.creditlab2.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ua.edu.kibit.creditlab2.dto.CardData;
import ua.edu.kibit.creditlab2.entity.Card;
import ua.edu.kibit.creditlab2.mapper.CardMapper;
import ua.edu.kibit.creditlab2.repository.CardRepository;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class DefaultCardService implements CardService {

    private final CardRepository cardRepository;

    @Override
    public void createCard(CardData cardData) {
        Card card = CardMapper.mapToCard(cardData, new Card());
        card.setCreatedAt(LocalDateTime.now());
        card.setCreatedBy("Credit");
        cardRepository.save(card);
    }
}
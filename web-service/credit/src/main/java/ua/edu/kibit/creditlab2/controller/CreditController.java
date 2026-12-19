package ua.edu.kibit.creditlab2.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ua.edu.kibit.creditlab2.constants.HttpMessage;
import ua.edu.kibit.creditlab2.constants.HttpStatus;
import ua.edu.kibit.creditlab2.dto.CardData;
import ua.edu.kibit.creditlab2.dto.ResponseData;
import ua.edu.kibit.creditlab2.service.CardService;

@RestController
@RequestMapping(path = "/api", produces = MediaType.APPLICATION_JSON_VALUE)
@RequiredArgsConstructor
public class CreditController {

    private final CardService cardService;

    @PostMapping("/create")
    public ResponseEntity<ResponseData> createCard(@RequestBody CardData cardData) {
        cardService.createCard(cardData);
        return ResponseEntity
                .status(org.springframework.http.HttpStatus.CREATED)
                .body(new ResponseData(HttpStatus.STATUS_201, HttpMessage.MESSAGE_201));
    }
}
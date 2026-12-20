package ua.edu.kibit.creditlab3.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import ua.edu.kibit.creditlab3.constants.HttpMessage;
import ua.edu.kibit.creditlab3.constants.HttpStatus;
import ua.edu.kibit.creditlab3.dto.CardData;
import ua.edu.kibit.creditlab3.dto.ResponseData;
import ua.edu.kibit.creditlab3.service.CardService;

@Tag(name = "CRUD REST API for Cards", description = "Create, retrieve, update and delete card details")
@RestController
@RequestMapping(path = "/api", produces = MediaType.APPLICATION_JSON_VALUE)
@RequiredArgsConstructor
public class CreditController {

    private final CardService cardService;

    @Operation(summary = "Create Card REST API", description = "Creates a new card")
    @PostMapping("/create")
    public ResponseEntity<ResponseData> createCard(@RequestBody CardData cardData) {
        cardService.createCard(cardData);
        return ResponseEntity
                .status(org.springframework.http.HttpStatus.CREATED)
                .body(new ResponseData(HttpStatus.STATUS_201, HttpMessage.MESSAGE_201));
    }

    @Operation(summary = "Retrieve Card REST API", description = "Retrieves card details by email")
    @GetMapping("/retrieve")
    public ResponseEntity<CardData> retrieveCard(@RequestParam("email") String email) {
        return ResponseEntity
                .status(org.springframework.http.HttpStatus.OK)
                .body(cardService.retrieveCard(email));
    }

    @Operation(summary = "Update Card REST API", description = "Updates card amount by email")
    @PutMapping("/update")
    public ResponseEntity<ResponseData> updateCard(@RequestBody CardData cardData) {
        cardService.updateCard(cardData);
        return ResponseEntity
                .status(org.springframework.http.HttpStatus.OK)
                .body(new ResponseData(HttpStatus.STATUS_200, HttpMessage.MESSAGE_200));
    }

    @Operation(summary = "Delete Card REST API", description = "Deletes card by email")
    @DeleteMapping("/delete")
    public ResponseEntity<ResponseData> deleteCard(@RequestParam("email") String email) {
        cardService.deleteCard(email);
        return ResponseEntity
                .status(org.springframework.http.HttpStatus.OK)
                .body(new ResponseData(HttpStatus.STATUS_200, HttpMessage.MESSAGE_200));
    }
}
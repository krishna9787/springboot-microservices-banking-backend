package com.krishna9787.cards.service.impl;

import java.util.Random;
import org.springframework.stereotype.Service;

import com.krishna9787.cards.constants.CardsConstants;
import com.krishna9787.cards.dto.CardsDto;
import com.krishna9787.cards.entity.Cards;
import com.krishna9787.cards.exceptions.ResourceNotFoundException;
import com.krishna9787.cards.mapper.CardsMapper;
import com.krishna9787.cards.repository.CardsRepository;
import com.krishna9787.cards.service.ICardService;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class ICardServiceImpl implements ICardService {

    private CardsRepository cardsRepository;

    @Override
    public CardsDto fetchCards(String mobileNumber) {
        Cards cards = cardsRepository.findByMobileNumber(mobileNumber).orElseThrow(
                () -> new ResourceNotFoundException("Card", "Mobile Number", mobileNumber));
        System.out.println("Cards: " + cards.getCardNumber());
        CardsDto cardsDto = CardsMapper.mapToCardsDto(cards, new CardsDto());
        return cardsDto;
    }

    @Override
    public Cards createCard(String mobileNumber) {
        Cards newCard = new Cards();
        long randomCardNumber = 100000000000L + new Random().nextInt(900000000);
        newCard.setCardNumber(String.valueOf(randomCardNumber));
        newCard.setMobileNumber(mobileNumber);
        newCard.setCardType(CardsConstants.CREDIT_CARD);
        newCard.setTotalLimit(CardsConstants.NEW_CARD_LIMIT);
        newCard.setAmountUsed(0);
        newCard.setAvailableAmount(CardsConstants.NEW_CARD_LIMIT);

        cardsRepository.save(newCard);
        return newCard;
    }

    @Override
    public boolean updateCard(CardsDto cardsDto) {
        Cards card = cardsRepository.findByMobileNumber(cardsDto.getMobileNumber()).orElseThrow(
                () -> new ResourceNotFoundException("Card", "CardNumber", cardsDto.getCardNumber().toString()));
        CardsMapper.mapToCards(cardsDto, card);
        cardsRepository.save(card);
        return true;
    }

    @Override
    public boolean deleteCard(String mobileNumber) {
        Cards card = cardsRepository.findByMobileNumber(mobileNumber).orElseThrow(
                () -> new ResourceNotFoundException("Card", "MobileNumber", mobileNumber));
        cardsRepository.delete(card);
        return true;
    }

}

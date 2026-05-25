package com.krishna9787.cards.service;

import com.krishna9787.cards.dto.CardsDto;
import com.krishna9787.cards.entity.Cards;

public interface ICardService {
    public CardsDto fetchCards(String mobileNumber);

    public Cards createCard(String mobileNumber);

    public boolean updateCard(CardsDto cardsDto);

    public boolean deleteCard(String mobileNumber);

}

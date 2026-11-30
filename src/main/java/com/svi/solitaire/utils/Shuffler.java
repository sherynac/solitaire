package com.svi.solitaire.utils;

import com.svi.solitaire.enums.Constants;
import com.svi.solitaire.models.Card;

import java.util.*;

public class Shuffler {

    public static Deque<Card> doPerfectShuffle(int shuffleCount, Deque<Card> gameDeck, boolean isInFaro) {
        List<Card> cardList = new ArrayList<>(gameDeck);

        for (int currShuffle = 0; currShuffle < shuffleCount; currShuffle++) {
            List<Card> list1 = cardList.subList(Constants.DECK_START, Constants.DECK_HALF);
            List<Card> list2 = cardList.subList(Constants.DECK_HALF, Constants.DECK_SIZE);
            List<Card> shuffledDeck = new ArrayList<>();

            for (int index = 0; index < list1.size(); index++) {
                shuffledDeck.add(list2.get(index));
                shuffledDeck.add(list1.get(index));
            }
            cardList = shuffledDeck;
        }

        return new ArrayDeque<>(cardList);
    }

    public static Deque<Card> doRandomShuffle(int shuffleCount, Deque<Card> gameDeck) {
        List<Card> cardList = new ArrayList<>(gameDeck);
        for (int currShuffle = 0; currShuffle < shuffleCount; currShuffle++){
            Collections.shuffle(cardList);
        }
        return new ArrayDeque<>(cardList);
    }

}

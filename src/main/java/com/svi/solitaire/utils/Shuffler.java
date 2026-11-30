
package com.svi.solitaire.utils;

import com.svi.solitaire.enums.Constants;
import com.svi.solitaire.models.Card;

import java.util.*;

public class Shuffler {

    public static Deque<Card> doPerfectShuffle(
            int shuffleCount,
            Deque<Card> gameDeck,
            boolean isInFaro
    ) {
        List<Card> cards = new ArrayList<>(gameDeck);

        for (int shuffle = 0; shuffle < shuffleCount; shuffle++) {
            List<Card> firstHalf = cards.subList(0, Constants.DECK_HALF);
            List<Card> secondHalf = cards.subList(Constants.DECK_HALF, Constants.DECK_SIZE);

            List<Card> shuffled = new ArrayList<>(Constants.DECK_SIZE);

            for (int i = 0; i < Constants.DECK_HALF; i++) {
                shuffled.add(isInFaro ? secondHalf.get(i) : firstHalf.get(i));
                shuffled.add(isInFaro ? firstHalf.get(i) : secondHalf.get(i));
            }

            cards = shuffled;
        }

        return new ArrayDeque<>(cards);
    }
    public static Deque<Card> doRandomShuffle(
            int shuffleCount,
            Deque<Card> gameDeck
    ) {
        List<Card> cardList = new ArrayList<>(gameDeck);

        for (int currShuffle = 0; currShuffle < shuffleCount; currShuffle++) {
            Collections.shuffle(cardList);
        }

        return new ArrayDeque<>(cardList);
    }
}

package com.svi.solitaire.models;

import java.util.*;

/**
 * Deck representation stores the standard deck, game deck, and shuffle strategy
 *
 * @author Sheryn Cagulada
 * @version 1.0
 */
public class Deck {
    private final Deque<Card> originalDeck;
    private Deque<Card> gameDeck;

    public Deck(Deque<Card> readDeck) {
        originalDeck = readDeck;
        gameDeck = new ArrayDeque<>(originalDeck);
    }

    public Deque<Card> getGameDeck() {
        return new ArrayDeque<>(gameDeck);
    }

    public void setGameDeck (Deque<Card> gameDeck) {
        this.gameDeck = gameDeck;
    }

    /**
     * Retrieve deck size
     *
     * @return deck size
     */
    public int size() {
        return originalDeck.size();
    }

    /**
     * Removes from the front of the game deck
     *
     * @return removed Card
     */
    public Card removeFirst() {
        return gameDeck.removeFirst();
    }

    /**
     * Removes from the end of the game deck
     *
     * @return removed Card
     */
    public Card removeLast() {
        return gameDeck.removeLast();
    }

    /**
     * Checks if there are more cards in the deck
     *
     * @return true if there is another card; false otherwise
     */
    public boolean hasNext() {
        return gameDeck.iterator().hasNext();
    }

    /**
     * Clears all elements inside the game deck and sets it to the standard deck
     */
    public void reset() {
        gameDeck.clear();
        gameDeck.addAll(originalDeck);
    }

    /**
     * Creates String representation of the deck
     *
     * @return deck string representation
     */
    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        Iterator<Card> deck = gameDeck.iterator();

        int count = 0;

        while (deck.hasNext()) {
            stringBuilder.append(deck.next());
            count++;

            if (deck.hasNext()) {
                if (count % 13 == 0) {
                    stringBuilder.append(System.lineSeparator());
                } else {
                    stringBuilder.append(",");
                }
            }
        }

        return stringBuilder.toString();
    }
}

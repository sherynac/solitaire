package com.svi.solitaire.models.piles;

import com.svi.solitaire.enums.Constants;
import com.svi.solitaire.enums.Rank;
import com.svi.solitaire.models.Card;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.Stream;

/**
 * Represents a maneuver column containing hidden and visible cards.
 *
 * @author Sheryn Cagulada
 * @version 1.1
 */
public class ManeuverPile implements Pile {

    private final Deque<Card> hiddenCards;
    private final Deque<Card> visibleCards;

    /** Creates an empty maneuver pile. */
    public ManeuverPile() {
        this(new ArrayDeque<>(), new ArrayDeque<>());
    }

    /**
     * Creates a maneuver pile initialized with copies of the given cards.
     *
     * @param hiddenCards the hidden cards, ordered from bottom to top
     * @param visibleCards the visible cards, ordered from bottom to top
     */
    public ManeuverPile(Deque<Card> hiddenCards, Deque<Card> visibleCards) {
        this.hiddenCards = new ArrayDeque<>(hiddenCards);
        this.visibleCards = new ArrayDeque<>(visibleCards);
    }

    /** Creates an independent copy of this maneuver pile. */
    public ManeuverPile copy() {
        return new ManeuverPile(hiddenCards, visibleCards);
    }

    /** Returns the total number of hidden and visible cards. */
    @Override
    public int size() {
        return hiddenCards.size() + visibleCards.size();
    }

    /** Returns the number of visible cards. */
    public int visibleCount() {
        return visibleCards.size();
    }

    /** Returns the number of hidden cards. */
    public int hiddenCount() {
        return hiddenCards.size();
    }

    /** Checks whether the pile contains no cards at all. */
    @Override
    public boolean isEmpty() {
        return size() == 0;
    }

    /** Returns the topmost visible card without removing it, or null if none. */
    @Override
    public Card peekTop() {
        return visibleCards.peekLast();
    }

    /** Checks whether the pile contains no visible cards. */
    public boolean hasNoVisibleCards() {
        return visibleCards.isEmpty();
    }

    /** Checks whether the pile contains hidden cards. */
    public boolean hasHiddenCards() {
        return !hiddenCards.isEmpty();
    }

    /** Adds a visible card to the top of the pile. */
    @Override
    public void add(Card card) {
        visibleCards.addLast(card);
    }

    /**
     * Adds multiple visible cards to the top of the pile.
     *
     * @param cards the cards to add, ordered from bottom to top
     */
    public void add(List<Card> cards) {
        visibleCards.addAll(cards);
    }

    /** Adds a hidden card to the pile. */
    public void addHidden(Card card) {
        hiddenCards.addLast(card);
    }

    /**
     * Removes and returns the topmost visible card.
     *
     * @throws NoSuchElementException if no visible cards exist
     */
    @Override
    public Card removeTop() {
        return visibleCards.removeLast();
    }

    /**
     * Reveals the topmost hidden card by moving it to the visible cards.
     *
     * @throws NoSuchElementException if no hidden cards exist
     */
    public void flipTop() {
        visibleCards.addFirst(hiddenCards.removeLast());
    }

    /**
     * Returns the nth visible card counting from the top of the pile.
     *
     * @param n the zero-based position from the top
     * @return the card at that position, or {@code null} if out of range
     */
    public Card cardFromTop(int n) {
        if (n < 0 || n >= visibleCards.size()) {
            return null;
        }

        Card[] visible = visibleCards.toArray(new Card[0]);
        return visible[visible.length - 1 - n];
    }

    /**
     * Returns the display representation of the card at the given index.
     *
     * @param index the zero-based index of the card from the bottom
     * @throws IndexOutOfBoundsException if the index is outside the pile
     */
    public String getDisplayCardAt(int index) {
        if (index < 0 || index >= size()) {
            throw new IndexOutOfBoundsException("Invalid card index: " + index);
        }

        if (index < hiddenCards.size() && !Constants.SHOW_CARDS) {
            return " ?";
        }

        return Stream.concat(hiddenCards.stream(), visibleCards.stream())
                .skip(index)
                .findFirst()
                .orElseThrow()
                .toString();
    }

    /**
     * Checks whether the card can be placed on top of this pile
     * according to the maneuver column rules.
     *
     * @param card the card to check
     * @return true if the card can be placed; false otherwise
     */
    public boolean canAccept(Card card) {
        if (card == null) {
            return false;
        }

        return visibleCards.isEmpty()
                ? card.getRank() == Rank.KING
                : card.isOneLowerThan(visibleCards.peekLast());
    }
}
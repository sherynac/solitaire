package com.svi.solitaire.utils;

import com.svi.solitaire.enums.Constants;
import com.svi.solitaire.enums.Suit;
import com.svi.solitaire.models.Card;
import com.svi.solitaire.models.Game;
import com.svi.solitaire.models.Move;
import com.svi.solitaire.models.piles.Foundation;
import com.svi.solitaire.models.piles.ManeuverPile;

/**
 * Inspects the board and answers questions about a move and its effect.
 *
 * @author Sheryn Cagulada
 * @version 1.0
 */

public class BoardAnalyzer {

    /**
     * Retrieves the top card of the sequence being moved.
     *
     * @param move move being analyzed
     * @param game current game state
     * @return top card of the sequence being moved
     */
    public Card getMoveSequenceTopCard(Move move, Game game) {
        if (move.type().isFromTalon()) {
            return game.getTalon().peekWaste();
        }

        ManeuverPile maneuverPile = game.getManeuver().getColumn(move.source());
        return maneuverPile.peekTop();
    }

    /**
     * Checks if card can still be used to build sequences in the maneuver
     *
     * @param card the card to be placed in the foundation
     * @param game current game state
     * @return true if no sequences can be built; false otherwise
     */
    public boolean isSafeForFoundation(Card card, Game game) {
        int rank = card.getRank().getValue();

        if (rank <= 2) { // automatic A & 2
            return true;
        }

        for (Suit suit : Suit.values()) {
            Foundation foundationPile = game.getFoundation(suit);

            if (suit.isRed() != card.isRed() && foundationPile.size() < rank - 1) {
                return false;
            }
        }

        return true;
    }

    /**
     * Checks if the move will flip a hidden card
     *
     * @param move move being analyzed
     * @param game current game state
     * @return true if card will be revealed; false otherwise
     */
    public boolean revealsHiddenCard(Move move, Game game) {
        if (move.source() == Constants.NONE) {
            return false;
        }

        ManeuverPile sourcePile = game.getManeuver().getColumn(move.source());

        return sourcePile.hasHiddenCards()
                && move.cardCount() == sourcePile.visibleCount(); // when visible card is moved, hidden is flipped
    }

    /**
     * Counts the hidden cards in the move's source pile
     *
     * @param move move being analyzed
     * @param game current game state
     * @return number of hidden cards in the source pile
     */
    public int hiddenCardsUnder(Move move, Game game) {
        if (move.source() == Constants.NONE) {
            return 0;
        }

        ManeuverPile sourcePile = game.getManeuver().getColumn(move.source());

        return sourcePile.hiddenCount();
    }

    /**
     * Checks if the move will empty a column
     *
     * @param move move being analyzed
     * @param game current game state
     * @return true if column is emptied; false otherwise
     */
    public boolean emptiesColumn(Move move, Game game) {
        if (move.type().isFromTalon()) {
            return false;
        }

        ManeuverPile sourcePile = game.getManeuver().getColumn(move.source());

        return sourcePile.size() == move.cardCount()
                && !isMoveToEmptyColumn(move, game);
    }

    /**
     * Checks if a move is towards an empty column
     *
     * @param move move being analyzed
     * @param game current game state
     * @return true if move is to empty column; false otherwise
     */
    public boolean isMoveToEmptyColumn(Move move, Game game) {
        ManeuverPile destinationPile = game.getManeuver().getColumn(move.destination());

        return move.type().isToManeuver() && destinationPile.isEmpty();
    }

    /**
     * Checks if the move would lead to more possible moves to reveal cards
     *
     * @param move move being analyzed
     * @param game current game state
     * @return true if there is a follow-up move; false otherwise
     */
    public boolean hasFollowUp(Move move, Game game) {
        Card exposed = getMoveSequenceTopCard(move, game);

        if (exposed == null) {
            return false;
        }

        if (!move.type().isFromTalon()) {
            Card wasteTop = game.getTalon().peekWaste();
            if (wasteTop != null && wasteTop.isOneLowerThan(exposed)) {
                return true;
            }
        }

        for (int col = 0; col < Constants.MANEUVER_COLUMNS; col++) {
            boolean isSource = col == move.source();
            boolean isDestination = move.type().isToManeuver() && col == move.destination();
            if (isSource || isDestination) {
                continue;
            }

            ManeuverPile column = game.getManeuver().getColumn(col);
            Card topCard = column.cardFromTop(column.visibleCount() - 1);   // null if no visible cards

            if (topCard != null && topCard.isOneLowerThan(exposed)) {
                return true;
            }
        }

        for (Card known : game.getTalon().knownCardsBelowTop()) {
            if (known.isOneLowerThan(exposed)) {
                return true;
            }
        }

        return false;
    }
}
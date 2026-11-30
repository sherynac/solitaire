package com.svi.solitaire.utils;

import com.svi.solitaire.models.Move;
import com.svi.solitaire.models.piles.Foundation;
import com.svi.solitaire.enums.Constants;
import com.svi.solitaire.enums.Suit;
import com.svi.solitaire.models.Card;
import com.svi.solitaire.models.Game;
import com.svi.solitaire.models.piles.ManeuverPile;

import java.util.List;

/**
 * Scores every legal move and return the best one based on priority order
 *
 * @author Sheryn Cagulada
 * @version 1.0
 */
public class MoveEvaluator {

    private BoardAnalyzer boardAnalyzer;

    public MoveEvaluator(BoardAnalyzer boardAnalyzer) {
        this.boardAnalyzer = boardAnalyzer;
    }

    /**
     * Returns the highest-scoring move, or null when nothing scores above 0.
     *
     * @param moves list of legal moves
     * @param game current game state
     * @return best move
     */
    public Move findBestMove(List<Move> moves, Game game) {
        Move best = null;
        int bestScore = 0;
        for (Move move : moves) {
            int score = evaluate(move, game);
            if (score > bestScore) {
                best = move;
                bestScore = score;
            }
        }
        return best;
    }

    /**
     * Score a move based on move type and current game state
     *
     * @param move to be evaluated move
     * @param game current game state
     * @return evaluation score of a move
     */
    public int evaluate(Move move, Game game) {
        return switch (move.type()) {
            case TALON_TO_FOUNDATION, MANEUVER_TO_FOUNDATION ->
                    evaluateToFoundation(move, game);
            case TALON_TO_MANEUVER ->
                    evaluateTalonToManeuver(move, game);
            case MANEUVER_TO_MANEUVER ->
                    evaluateManeuverToManeuver(move, game);

            case DRAW -> Constants.DRAW_SCORE;
            case RESTACK -> Constants.RESTACK_SCORE;
        };
    }

    /**
     * Score moves that places a card to foundation
     *
     * @param move to be evaluated move
     * @param game current game state
     * @return evaluation score of a move
     */
    private int evaluateToFoundation(Move move, Game game) {
        Card card = move.card();
        if (card == null) {
            return 0;
        }

        if (boardAnalyzer.isSafeForFoundation(card, game)) {
            return Constants.SAFE_FOUNDATION + boardAnalyzer.hiddenCardsUnder(move, game);   // tie-break: dig the deepest column
        }

        if (move.type().isFromTalon()) {
            return Constants.TALON_TO_FOUNDATION;
        }

        if (boardAnalyzer.revealsHiddenCard(move, game)) {
            return Constants.REVEAL + boardAnalyzer.hiddenCardsUnder(move, game);
        }

        if (boardAnalyzer.emptiesColumn(move, game)) {
            return Constants.EMPTY_COLUMN;
        }

        return Constants.USELESS_FOUNDATION;
    }

    /**
     * Score moves from talon to maneuver
     *
     * @param move to be evaluated move
     * @param game current game state
     * @return evaluation score of a move
     */
    private int evaluateTalonToManeuver(Move move, Game game) {
        boolean followUp = boardAnalyzer.hasFollowUp(move, game);

        // a king from the waste only goes to an empty column if something can follow it
        if (boardAnalyzer.isMoveToEmptyColumn(move, game) && !followUp) {
            return 0;
        }

        return Constants.TALON_TO_COLUMN + (followUp ? Constants.FOLLOW_UP_BONUS : 0);
    }

    /**
     * Score moves between maneuver piles
     *
     * @param move to be evaluated move
     * @param game current game state
     * @return evaluation score of a move
     */
    private int evaluateManeuverToManeuver(Move move, Game game) {
        boolean reveals = boardAnalyzer.revealsHiddenCard(move, game);
        boolean empties = boardAnalyzer.emptiesColumn(move, game);

        if (!reveals && !empties) {
            return 0;
        }

        int score = reveals ? Constants.REVEAL + boardAnalyzer.hiddenCardsUnder(move, game) : Constants.EMPTY_COLUMN;

        if (boardAnalyzer.hasFollowUp(move, game)) {
            score += Constants.FOLLOW_UP_BONUS;
        }

        return score;
    }

}

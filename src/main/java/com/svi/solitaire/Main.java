package com.svi.solitaire;

import com.svi.solitaire.game.GameManager;
import com.svi.solitaire.game.GameRunner;
import com.svi.solitaire.game.SimulationRunner;
import com.svi.solitaire.utils.BoardAnalyzer;
import com.svi.solitaire.utils.MoveEvaluator;
import com.svi.solitaire.utils.MoveExecutor;
import com.svi.solitaire.utils.MoveGenerator;

import java.util.Random;

public class Main {
    public static void main(String args[]) {
        Random random = new Random();

        MoveGenerator moveGenerator = new MoveGenerator();
        BoardAnalyzer boardAnalyzer = new BoardAnalyzer();
        MoveEvaluator moveEvaluator = new MoveEvaluator(boardAnalyzer);
        MoveExecutor moveExecutor = new MoveExecutor();

        GameRunner gameRunner = new GameRunner(moveGenerator, moveEvaluator, moveExecutor);
        SimulationRunner simulationRunner = new SimulationRunner(gameRunner, random);

        GameManager gameManager = new GameManager(gameRunner, simulationRunner, random);
        gameManager.run();
    }
}

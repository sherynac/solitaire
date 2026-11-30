package com.svi.solitaire.io;

import com.svi.solitaire.enums.ShuffleType;
import com.svi.solitaire.enums.Constants;

import java.util.Scanner;

/**
 * Retrieves and validates input from the user
 *
 * @author Sheryn Cagulada
 * @version 1.0
 */
public class InputHandler {
    private static final Scanner scanner = new Scanner(System.in);

    /**
     * Closes the scanner instance
     */
    public static void close() {
        scanner.close();
    }

    /**
     * Retrieves filename from the user
     *
     * @return the entered filename
     */
    public static String inputFileName() {
        while (true) {
            ConsoleView.printPrompt("\nEnter filename for card deck: ");
            String filename = scanner.nextLine().trim();

            if (!filename.isBlank()) {
                return filename;
            }

            ConsoleView.printErrorMessage("Make sure to enter a filename.");
        }
    }

    /**
     * Retrieves the number of draws from the suer
     *
     * @return the entered draw count
     */
    public static int inputDrawCount() {
        String prompt = """

            How many draws from talon?
            1 = Draw One
            3 = Draw Three
            (1/3)> """;

        while (true) {
            int drawCount = inputInt(prompt, 1, 3);

            if (drawCount == 1 || drawCount == 3) {
                return drawCount;
            }

            ConsoleView.printErrorMessage("Invalid choice. Please enter 1 or 3.");
        }
    }

    /**
     * Retrieves the shuffle choice from the user
     *
     * @return the chosen shuffle type
     */
    public static ShuffleType inputShuffleChoice() {
        String prompt = """

            How do you want to shuffle?
            1. Perfect Shuffle (In-Faro)
            2. Perfect Shuffle (Out-Faro)
            3. Random Shuffle
            4. No Shuffle
            (1-4)> """;

        return switch (inputInt(prompt, 1, 4)) {
            case 1 -> ShuffleType.IN_FARO;
            case 2 -> ShuffleType.OUT_FARO;
            case 3 -> ShuffleType.RANDOM;
            case 4 -> ShuffleType.NO_SHUFFLE;
            default -> throw new IllegalStateException("Unexpected shuffle choice");
        };
    }

    /**
     * Retrieves the simulation choice from the user
     *
     * @return the simulation choice
     */
    public static int inputSimulationChoice() {
        String prompt = """
            
            How do you want to simulate?
            1. Single Game
            2. Check win rate
            (1/2)> """;

        return inputInt(prompt, 1, 2);
    }

    /**
     * Retrieves the number of game from the user
     *
     * @return the number of games
     */
    public static int inputGameCount() {
        return inputInt(
                "Enter number of games to simulate (1-1000): ",
                Constants.MIN_GAMES,
                Constants.MAX_GAMES
        );
    }

    /**
     * Prompts and checks if the user wants to play again
     *
     * @return true if play again; false otherwise
     */
    public static boolean playAgain() {
        while (true) {
            ConsoleView.printPrompt("\nDo you want to play again? (y/n): ");
            String input = scanner.nextLine().trim();
            if (input.equalsIgnoreCase("y")) {
                return true;
            } else if (input.equalsIgnoreCase("n")) {
                return false;
            }

            ConsoleView.printErrorMessage("Make sure to enter either y/n only.");
        }
    }

    /**
     * Prompts and checks integer if it is within the range
     *
     * @param prompt the prompt message
     * @param min minimum range
     * @param max maximum range
     * @return the entered integer
     */
    public static int inputInt(String prompt, int min, int max) {
        while (true) {
            try {
                ConsoleView.printPrompt(prompt);
                int input = Integer.parseInt(scanner.nextLine().trim());
                if (input < min || input > max) {
                    ConsoleView.printErrorMessage("Make sure to enter a number between " + min + " and " + max + ".");
                } else {
                    return input;
                }
            } catch (NumberFormatException nfe) {
                ConsoleView.printErrorMessage("Make sure to enter a number. Kindly re-enter a value.");
            }
        }
    }
}

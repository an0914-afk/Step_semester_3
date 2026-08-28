package string.class_problems;

import java.util.Random;

public class M1RockPaperScissors {
    private static final String[] MOVES = {"Rock", "Paper", "Scissors"};

    public static String playRound(String playerMove, String computerMove) {
        if (playerMove.equalsIgnoreCase(computerMove)) {
            return "Draw";
        }

        boolean playerWins = playerMove.equalsIgnoreCase("Rock") && computerMove.equalsIgnoreCase("Scissors")
                || playerMove.equalsIgnoreCase("Paper") && computerMove.equalsIgnoreCase("Rock")
                || playerMove.equalsIgnoreCase("Scissors") && computerMove.equalsIgnoreCase("Paper");

        return playerWins ? "Player Wins" : "Computer Wins";
    }

    public static void main(String[] args) {
        String[] playerMoves = {"Rock", "Paper", "Scissors", "Rock", "Paper"};
        Random random = new Random();
        int wins = 0;
        int losses = 0;
        int draws = 0;

        System.out.println("Round | Player Move | Computer Move | Result");
        for (int round = 0; round < playerMoves.length; round++) {
            String playerMove = playerMoves[round];
            String computerMove = MOVES[random.nextInt(MOVES.length)];
            String result = playRound(playerMove, computerMove);

            if (result.equals("Player Wins")) {
                wins++;
            } else if (result.equals("Computer Wins")) {
                losses++;
            } else {
                draws++;
            }

            System.out.printf("%5d | %-11s | %-14s | %s%n", round + 1, playerMove, computerMove, result);
        }

        double winPercentage = wins * 100.0 / playerMoves.length;
        System.out.printf("Wins: %d | Losses: %d | Draws: %d | Win %% = %.1f%%%n",
                wins, losses, draws, winPercentage);
    }
}

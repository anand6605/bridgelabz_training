package com.capgemini.training.strings.level2;

import java.util.Scanner;

/**
 * Plays Rock-Paper-Scissors between user and computer and shows win stats and percentages.
 *
 * @author Anand
 * @since 31-12-2026
 */
public class RockPaperScissors {
    public static String getComputerChoice() {
        String[] choices = {"rock", "paper", "scissors"};
        int idx = (int) (Math.random() * 3);
        return choices[idx];
    }

    public static String findWinner(String player, String computer) {
        if (player.equals(computer)) {
            return "Draw";
        }
        if ((player.equals("rock") && computer.equals("scissors"))
                || (player.equals("paper") && computer.equals("rock"))
                || (player.equals("scissors") && computer.equals("paper"))) {
            return "Player";
        }
        return "Computer";
    }

    public static String[][] calculateStats(int playerWins, int computerWins, int totalGames) {
        double playerAvg = (double) playerWins / totalGames;
        double computerAvg = (double) computerWins / totalGames;
        double playerPct = playerAvg * 100.0;
        double computerPct = computerAvg * 100.0;
        return new String[][]{
            {"Player", String.valueOf(playerWins), String.format("%.2f", playerAvg), String.format("%.2f%%", playerPct)},
            {"Computer", String.valueOf(computerWins), String.format("%.2f", computerAvg), String.format("%.2f%%", computerPct)}
        };
    }

    public static void displayResults(String[][] games, String[][] stats) {
        System.out.println("Game	Player		Computer	Winner");
        for (int i = 0; i < games.length; i++) {
            System.out.println((i + 1) + "	" + games[i][0] + "		" + games[i][1] + "		" + games[i][2]);
        }
        System.out.println("
Participant	Wins	Average	Percentage");
        for (String[] row : stats) {
            System.out.println(row[0] + "		" + row[1] + "	" + row[2] + "	" + row[3]);
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter number of games: ");
        int numGames = input.nextInt();

        String[][] games = new String[numGames][3];
        int playerWins = 0;
        int computerWins = 0;

        for (int i = 0; i < numGames; i++) {
            System.out.print("Game " + (i + 1) + " - Enter rock, paper, or scissors: ");
            String player = input.next().toLowerCase();
            String computer = getComputerChoice();
            String winner = findWinner(player, computer);

            if (winner.equals("Player")) playerWins++;
            if (winner.equals("Computer")) computerWins++;

            games[i][0] = player;
            games[i][1] = computer;
            games[i][2] = winner;
        }

        String[][] stats = calculateStats(playerWins, computerWins, numGames);
        displayResults(games, stats);

        input.close();
    }
}

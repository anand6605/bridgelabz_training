package com.capgemini.training.strings.level3;

import java.util.Scanner;

/**
 * Initializes, shuffles, and distributes a deck of cards to x players.
 *
 * @author Anand
 * @since 31-12-2026
 */
public class DeckOfCards {
    public static String[] initializeDeck(String[] suits, String[] ranks) {
        int numOfCards = suits.length * ranks.length;
        String[] deck = new String[numOfCards];
        int idx = 0;
        for (String suit : suits) {
            for (String rank : ranks) {
                deck[idx++] = rank + " of " + suit;
            }
        }
        return deck;
    }

    public static String[] shuffleDeck(String[] deck) {
        int n = deck.length;
        for (int i = 0; i < n; i++) {
            int randomCardNumber = i + (int) (Math.random() * (n - i));
            String temp = deck[i];
            deck[i] = deck[randomCardNumber];
            deck[randomCardNumber] = temp;
        }
        return deck;
    }

    public static String[][] distributeCards(String[] deck, int numCards, int numPlayers) {
        if (numCards > deck.length || numPlayers <= 0 || numCards % numPlayers != 0) {
            return null;
        }
        int cardsPerPlayer = numCards / numPlayers;
        String[][] players = new String[numPlayers][cardsPerPlayer];
        int idx = 0;
        for (int i = 0; i < numPlayers; i++) {
            for (int j = 0; j < cardsPerPlayer; j++) {
                players[i][j] = deck[idx++];
            }
        }
        return players;
    }

    public static void printPlayers(String[][] players) {
        if (players == null) {
            System.out.println("Cards cannot be evenly distributed among players.");
            return;
        }
        for (int i = 0; i < players.length; i++) {
            System.out.println("Player " + (i + 1) + ":");
            for (String card : players[i]) {
                System.out.println("  " + card);
            }
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String[] suits = {"Hearts", "Diamonds", "Clubs", "Spades"};
        String[] ranks = {"2", "3", "4", "5", "6", "7", "8", "9", "10", "Jack", "Queen", "King", "Ace"};

        System.out.print("Enter number of cards to distribute: ");
        int numCards = input.nextInt();
        System.out.print("Enter number of players: ");
        int numPlayers = input.nextInt();

        String[] deck = shuffleDeck(initializeDeck(suits, ranks));
        String[][] players = distributeCards(deck, numCards, numPlayers);
        printPlayers(players);

        input.close();
    }
}

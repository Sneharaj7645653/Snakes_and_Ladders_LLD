package com.snakeladder;

import com.snakeladder.engine.Game;
import com.snakeladder.factory.GameFactory;
import com.snakeladder.model.Player;

import java.util.Arrays;
import java.util.Queue;

public class Main {
    public static void main(String[] args) {
        System.out.println("--- Snake & Ladder ---");

        Game game = GameFactory.createStandardGame(10, Arrays.asList("Alice", "Bob", "Charlie"), "EASY");

        boolean gameFinished = false;
        while (!gameFinished) {
            game.executeTurn();

            if (game.isOver()) {
                gameFinished = true;
                System.out.println("Game Over! Thanks for playing.");
            }
        }

        Queue<Player> winners = game.getFinishedPlayers();
        System.out.println("Winners are: ");
        while (!winners.isEmpty()) {
            System.out.println(winners.poll().getName());
        }
    }
}
package com.snakeladder.engine;

import com.snakeladder.dice.Dice;
import com.snakeladder.event.EventType;
import com.snakeladder.event.GameEvent;
import com.snakeladder.model.Player;
import java.util.Queue;

public class Game {
    private final GameState state;
    private final RuleEngine ruleEngine;
    private final Dice dice;

    public Game(GameState state, RuleEngine ruleEngine, Dice dice) {
        this.state = state;
        this.ruleEngine = ruleEngine;
        this.dice = dice;
    }

    public void executeTurn() {
        Player player = state.getCurrentPlayer();

        int roll = dice.roll();
        System.out.println(player.getName() + " rolled a " + roll);

        GameEvent moveEvent = new GameEvent(EventType.ROLL_DICE, player, roll, player.getPosition(), -1, null);
        ruleEngine.process(moveEvent, state);

        GameEvent landEvent = new GameEvent(EventType.LANDED_ON_CELL, player, 0, player.getPosition(), player.getPosition(), null);
        ruleEngine.process(landEvent, state);

        System.out.println(player.getName() + " is now at " + player.getPosition());

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        state.nextTurn();
    }

    public boolean isOver() {
        return state.getPlayerCount() == 1;
    }

    public Queue<Player> getFinishedPlayers() {
        return state.getFinishedPlayers();
    }
}
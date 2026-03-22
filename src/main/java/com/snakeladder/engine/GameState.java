package com.snakeladder.engine;

import com.snakeladder.model.Board;
import com.snakeladder.model.Player;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.ArrayList;
import java.util.Collections;

public class GameState {
    private final Board board;
    private final Queue<Player> players;
    private Player currentPlayer;

    private final List<Integer> currentTurnRolls = new ArrayList<>();
    private boolean reRollRequested = false;

    private int proposedPosition;
    private final Queue<Player> finishedPlayers = new LinkedList<>();

    private boolean won = false;

    public GameState(Board board, List<Player> playerList) {
        this.board = board;
        this.players = new LinkedList<>(playerList);
        this.currentPlayer = players.peek();
    }

    public void nextTurn() {
        if (this.won) {
            System.out.println(currentPlayer.getName() + " wins!");
            Player winner = players.poll();
            finishedPlayers.add(winner);
            this.currentPlayer = players.peek();
            currentTurnRolls.clear();
            reRollRequested = false;
            this.won = false;
            return;
        }

        if (!reRollRequested) {
            Player finishedPlayer = players.poll();
            players.add(finishedPlayer);
            this.currentPlayer = players.peek();
            currentTurnRolls.clear();
        }

        reRollRequested = false;
    }

    public void setWon(boolean won) {
        this.won = won;
    }

    public void addRollToHistory(int roll) {
        currentTurnRolls.add(roll);
    }

    public List<Integer> getCurrentTurnRolls() {
        return Collections.unmodifiableList(currentTurnRolls);
    }

    public void requestReRoll() {
        this.reRollRequested = true;
    }

    public Board getBoard() { return board; }
    public Player getCurrentPlayer() { return currentPlayer; }
    public int getProposedPosition() { return proposedPosition; }
    public void setProposedPosition(int pos) { this.proposedPosition = pos; }
    public int getPlayerCount() { return players.size(); }
    public Queue<Player> getFinishedPlayers() { return finishedPlayers;}
}

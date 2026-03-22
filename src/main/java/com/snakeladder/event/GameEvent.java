package com.snakeladder.event;

import com.snakeladder.model.Cell;
import com.snakeladder.model.Player;

public class GameEvent {
    private final EventType type;
    private final Player player;
    private final int diceValue;
    private final int fromPosition;
    private final int toPosition;
    private final Cell cell;

    public GameEvent(EventType type, Player player, int diceValue, int fromPos, int toPos, Cell cell) {
        this.type = type;
        this.player = player;
        this.diceValue = diceValue;
        this.fromPosition = fromPos;
        this.toPosition = toPos;
        this.cell = cell;
    }

    public EventType getType() { return type; }
    public Player getPlayer() { return player; }
    public int getDiceValue() { return diceValue; }
    public int getFromPosition() { return fromPosition; }
    public int getToPosition() { return toPosition; }
    public Cell getCell() { return cell; }
}
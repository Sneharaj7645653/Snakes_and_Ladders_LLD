package com.snakeladder.rules;

import com.snakeladder.engine.GameState;
import com.snakeladder.event.EventType;
import com.snakeladder.event.GameEvent;

public class HardMovementRule implements Rule {
    @Override
    public void onEvent(GameEvent event, GameState state) {
        if (event.getType() != EventType.ROLL_DICE) return;

        int boardSize = state.getBoard().getSize();
        int currentPos = state.getCurrentPlayer().getPosition();
        int nextPos = currentPos + event.getDiceValue();

        if (nextPos == boardSize) {
            state.getCurrentPlayer().setPosition(boardSize);
            state.setWon(true);
        } else if (nextPos < boardSize) {
            state.getCurrentPlayer().setPosition(nextPos);
        }
    }
}
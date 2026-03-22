package com.snakeladder.rules;

import com.snakeladder.engine.GameState;
import com.snakeladder.event.EventType;
import com.snakeladder.event.GameEvent;
import com.snakeladder.model.Cell;

public class CellEffectRule implements Rule {
    @Override
    public void onEvent(GameEvent event, GameState state) {
        if (event.getType() == EventType.LANDED_ON_CELL) {
            int currentPos = state.getCurrentPlayer().getPosition();
            Cell cell = state.getBoard().getCell(currentPos);

            if (cell != null) {
                cell.apply(state);
            }
        }
    }
}
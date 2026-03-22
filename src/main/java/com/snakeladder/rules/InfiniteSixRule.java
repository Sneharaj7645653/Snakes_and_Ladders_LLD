package com.snakeladder.rules;

import com.snakeladder.engine.GameState;
import com.snakeladder.event.EventType;
import com.snakeladder.event.GameEvent;

public class InfiniteSixRule implements Rule {
    @Override
    public void onEvent(GameEvent event, GameState state) {
        if (event.getType() == EventType.ROLL_DICE && event.getDiceValue() == 6) {
            System.out.println("Roll was 6! Re-roll granted.");
            state.addRollToHistory(6);
            state.requestReRoll();
        }
    }
}
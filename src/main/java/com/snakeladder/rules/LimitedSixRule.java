package com.snakeladder.rules;

import com.snakeladder.engine.GameState;
import com.snakeladder.event.EventType;
import com.snakeladder.event.GameEvent;

public class LimitedSixRule implements Rule {
    @Override
    public void onEvent(GameEvent event, GameState state) {
        if (event.getType() == EventType.ROLL_DICE) {
            int lastRoll = event.getDiceValue();

            if (lastRoll == 6) {
                long sixCount = state.getCurrentTurnRolls().stream()
                        .filter(r -> r == 6)
                        .count();

                if (sixCount < 3) {
                    state.addRollToHistory(6);
                    state.requestReRoll();
                    System.out.println("Roll was 6! Re-roll granted (Total 6s this turn: " + (sixCount + 1) + ")");
                } else {
                    System.out.println("Third 6 rolled! Turn ends immediately.");
                }
            }
        }
    }
}
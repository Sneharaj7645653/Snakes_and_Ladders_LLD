package com.snakeladder.rules;

import com.snakeladder.event.GameEvent;
import com.snakeladder.engine.GameState;

public interface Rule {
    void onEvent(GameEvent event, GameState state);
}

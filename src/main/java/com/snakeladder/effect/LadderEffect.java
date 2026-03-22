package com.snakeladder.effect;

import com.snakeladder.engine.GameState;

public class LadderEffect implements CellEffect {
    private final int start;
    private final int end;

    public LadderEffect(int start, int end) {
        this.start = start;
        this.end = end;
    }

    @Override
    public void apply(GameState state) {
        System.out.println("Ladder! Climb up from " + start + " to " + end);
        state.getCurrentPlayer().setPosition(end);
    }
}
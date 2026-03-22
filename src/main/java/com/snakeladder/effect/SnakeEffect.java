package com.snakeladder.effect;

import com.snakeladder.engine.GameState;

public class SnakeEffect implements CellEffect {
    private final int head;
    private final int tail;

    public SnakeEffect(int head, int tail) {
        this.head = head;
        this.tail = tail;
    }

    @Override
    public void apply(GameState state) {
        System.out.println("Snake! Slide down from " + head + " to " + tail);
        state.getCurrentPlayer().setPosition(tail);
    }
}

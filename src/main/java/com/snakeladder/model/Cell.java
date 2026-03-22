package com.snakeladder.model;

import com.snakeladder.effect.CellEffect;
import com.snakeladder.engine.GameState;

public class Cell {
    private final int position;
    private final CellEffect effect;

    public Cell(int position, CellEffect effect) {
        this.position = position;
        this.effect = effect;
    }

    public void apply(GameState state) {
        if (effect != null) {
            effect.apply(state);
        }
    }
}
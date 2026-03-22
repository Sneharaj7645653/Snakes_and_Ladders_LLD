package com.snakeladder.model;

import java.util.List;

public class Board {
    private final int size;
    private final List<Cell> cells;

    public Board(int size, List<Cell> cells) {
        this.size = size;
        this.cells = cells;
    }

    public Cell getCell(int position) {
        if (position < 0 || position >= cells.size()) return null;
        return cells.get(position);
    }

    public int getSize() { return size; }
}
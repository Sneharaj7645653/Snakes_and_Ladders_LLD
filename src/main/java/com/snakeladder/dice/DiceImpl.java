package com.snakeladder.dice;

import java.util.Random;

public class DiceImpl implements Dice {
    private final int faces;
    private final Random random;

    public DiceImpl(int faces) {
        this.faces = faces;
        this.random = new Random();
    }

    @Override
    public int roll() {
        return random.nextInt(faces) + 1;
    }
}
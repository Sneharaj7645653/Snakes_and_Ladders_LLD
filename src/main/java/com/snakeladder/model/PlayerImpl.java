package com.snakeladder.model;

import com.snakeladder.dice.Dice;

public class PlayerImpl implements Player {
    private final String name;
    private int position;

    public PlayerImpl(String name) {
        this.name = name;
        this.position = 0;
    }

    @Override
    public int getPosition() { return position; }

    @Override
    public void setPosition(int position) { this.position = position; }

    @Override
    public String getName() { return name; }

    @Override
    public int rollDice(Dice dice) {
        return dice.roll();
    }
}
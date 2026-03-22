package com.snakeladder.model;

import com.snakeladder.dice.Dice;

public interface Player {
    int getPosition();
    void setPosition(int position);
    String getName();
    int rollDice(Dice dice);
}
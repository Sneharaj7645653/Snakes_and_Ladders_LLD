package com.snakeladder.factory;

import com.snakeladder.dice.DiceImpl;
import com.snakeladder.engine.*;
import com.snakeladder.model.*;

import java.util.ArrayList;
import java.util.List;

public class GameFactory {

    public static Game createStandardGame(int n, List<String> playerNames, String difficulty) {
        int boardSize = n*n;
        List<Cell> cells = new ArrayList<>();
        for (int i = 0; i <= boardSize; i++) cells.add(new Cell(i, null));

        CellEffectFactory effectFactory = new CellEffectFactory();
        effectFactory.applyEffectsToBoard(cells, boardSize, n);

        Board board = new Board(boardSize, cells);

        List<Player> players = new ArrayList<>();
        for (String name : playerNames) {
            players.add(new PlayerImpl(name));
        }

        RuleEngine ruleEngine = RuleFactory.createRuleEngine(RuleFactory.Difficulty.valueOf(difficulty.toUpperCase()));

        GameState state = new GameState(board, players);

        return new Game(state, ruleEngine, new DiceImpl(6));
    }
}
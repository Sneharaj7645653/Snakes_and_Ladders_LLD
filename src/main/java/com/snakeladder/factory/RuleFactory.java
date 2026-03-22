package com.snakeladder.factory;

import com.snakeladder.engine.RuleEngine;
import com.snakeladder.rules.*;

public class RuleFactory {
    public enum Difficulty { EASY, HARD }

    public static RuleEngine createRuleEngine(Difficulty difficulty) {
        RuleEngine engine = new RuleEngine();

        engine.registerRule(new CellEffectRule());

        if (difficulty == Difficulty.EASY) {
            engine.registerRule(new EasyMovementRule());
            engine.registerRule(new InfiniteSixRule());
        } else {
            engine.registerRule(new HardMovementRule());
            engine.registerRule(new LimitedSixRule());
        }

        return engine;
    }
}
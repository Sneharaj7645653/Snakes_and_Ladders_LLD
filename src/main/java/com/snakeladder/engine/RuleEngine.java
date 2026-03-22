package com.snakeladder.engine;

import com.snakeladder.event.GameEvent;
import com.snakeladder.rules.Rule;
import java.util.ArrayList;
import java.util.List;

public class RuleEngine {
    private final List<Rule> rules;

    public RuleEngine() {
        this.rules = new ArrayList<>();
    }

    public void registerRule(Rule rule) {
        rules.add(rule);
    }

    public void process(GameEvent event, GameState state) {
        for (Rule rule : rules) {
            rule.onEvent(event, state);
        }
    }
}
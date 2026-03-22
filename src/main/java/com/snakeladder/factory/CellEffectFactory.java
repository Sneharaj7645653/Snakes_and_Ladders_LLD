package com.snakeladder.factory;

import com.snakeladder.effect.*;
import com.snakeladder.model.Cell;
import java.util.*;

public class CellEffectFactory {

    private final List<Class<? extends CellEffect>> registeredEffects = new ArrayList<>();
    private final Random random = new Random();

    public CellEffectFactory() {
        registeredEffects.add(SnakeEffect.class);
        registeredEffects.add(LadderEffect.class);
    }

    public void applyEffectsToBoard(List<Cell> cells, int totalCells, int effectsPerType) {
        Set<Integer> occupied = new HashSet<>();

        occupied.add(0);
        occupied.add(totalCells);

        for (Class<? extends CellEffect> effectClass : registeredEffects) {
            int count = 0;
            while (count < effectsPerType) {
                int pos1 = getRandomUnoccupied(totalCells, occupied);
                int pos2 = getRandomUnoccupied(totalCells, occupied);

                CellEffect effect = createInstance(effectClass, pos1, pos2);

                if (effect != null) {
                    int entryPos = (effect instanceof SnakeEffect) ? Math.max(pos1, pos2) : Math.min(pos1, pos2);

                    cells.set(entryPos, new Cell(entryPos, effect));

                    occupied.add(pos1);
                    occupied.add(pos2);
                    count++;
                }
            }
        }
    }

    private int getRandomUnoccupied(int max, Set<Integer> occupied) {
        int pos;
        do {
            pos = random.nextInt(max);
        } while (occupied.contains(pos));
        return pos;
    }

    private CellEffect createInstance(Class<? extends CellEffect> clazz, int p1, int p2) {
        try {
            int high = Math.max(p1, p2);
            int low = Math.min(p1, p2);

            if (clazz == SnakeEffect.class) return new SnakeEffect(high, low);
            else if (clazz == LadderEffect.class) return new LadderEffect(low, high);

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}
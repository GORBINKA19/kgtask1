package ru.vsu.cs.cg26.kanin_i_s.minion_kremlin;

import java.awt.Color;
import java.awt.Graphics;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

class Fir {
    private final int x;
    private final int y;
    private final Color foliage;

    Fir(int x, int y) {
        this(x, y, new Color(0x204F32));
    }

    Fir(int x, int y, Color foliage) {
        this.x = x;
        this.y = y;
        this.foliage = foliage;
    }

    static Fir[] randomForest() {
        List<Fir> trees = new ArrayList<>();
        addRow(trees, 80, 485, BlackFir::new);
        addRow(trees, 105, 527, Fir::new);
        return trees.toArray(new Fir[0]);
    }

    private static void addRow(List<Fir> trees, int firstX, int y,
                               java.util.function.BiFunction<Integer, Integer, Fir> createTree) {
        ThreadLocalRandom random = ThreadLocalRandom.current();
        for (int slot = 0; slot < 10; slot++) {
            if (random.nextBoolean()) {
                int x = firstX + slot * 75 + (slot >= 5 ? 165 : 0);
                trees.add(createTree.apply(x, y));
            }
        }
    }

    void draw(Graphics g) {
        g.setColor(new Color(0x70462B));
        g.fillRect(x - 9, y - 18, 18, 18);

        g.setColor(foliage);
        g.fillPolygon(new int[]{x - 36, x, x + 36}, new int[]{y - 18, y - 66, y - 18}, 3);
        g.fillPolygon(new int[]{x - 27, x, x + 27}, new int[]{y - 40, y - 82, y - 40}, 3);
        g.fillPolygon(new int[]{x - 18, x, x + 18}, new int[]{y - 60, y - 96, y - 60}, 3);
    }
}

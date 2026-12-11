package ru.vsu.cs.cg26.kanin_i_s.minion_kremlin;

import java.awt.Color;
import java.awt.Graphics;

final class Tower {
    private static final int LOWER_WIDTH = 140;
    private static final int UPPER_WIDTH = 104;
    private static final int UPPER_HEIGHT = 80;
    private static final int WALL_TOP = 330;

    private final int x;
    private final int y;
    private final Wall lower;
    private final Wall upper;
    private final TiledRoof roof = new TiledRoof();

    Tower(int x, int y) {
        this.x = x;
        this.y = y;

        int lowerY = y + UPPER_HEIGHT;
        lower = new Wall(x, lowerY, LOWER_WIDTH, WALL_TOP - lowerY);
        upper = new Wall(x + (LOWER_WIDTH - UPPER_WIDTH) / 2,
                y, UPPER_WIDTH, UPPER_HEIGHT);
    }

    void draw(Graphics g) {
        lower.draw(g);
        upper.draw(g);
        roof.draw(g, x + LOWER_WIDTH / 2, y, UPPER_WIDTH + 12, 72);


        g.setColor(new Color(0xD18B73));
        g.fillRect(x - 4, y + UPPER_HEIGHT - 4, LOWER_WIDTH + 8, 8);


        g.setColor(new Color(0x853E35));
        for (int i = 0; i < 5; i++) {
            g.fillRect(x + 21 + i * 22, y + UPPER_HEIGHT + 35, 10, 34);
        }


        g.setColor(new Color(0x743A34));
        g.drawLine(x, WALL_TOP - 1, x + LOWER_WIDTH - 1, WALL_TOP - 1);
        g.setColor(new Color(0xD18B73));



        int diameter = 34;
        g.setColor(Color.BLACK);
        g.fillOval(x + (LOWER_WIDTH - diameter) / 2,
                y + (UPPER_HEIGHT - diameter) / 2, diameter, diameter);
    }
}
package ru.vsu.cs.cg26.kanin_i_s.minion_kremlin;

import java.awt.Color;
import java.awt.Graphics;
import java.util.Random;

final class Wall {
    private static final int BRICK_WIDTH = 40;
    private static final int BRICK_HEIGHT = 18;

    private static final Color[] SHADES = {
            new Color(0x9E4037),
            new Color(0xB34D41),
            new Color(0xC25B4B)
    };

    private final int x, y, width, height;
    private final Color[][] colors;

    Wall(int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;

        int rows = (height + BRICK_HEIGHT - 1) / BRICK_HEIGHT;
        int columns = (width + BRICK_WIDTH - 1) / BRICK_WIDTH + 1;
        colors = new Color[rows][columns];

        Random random = new Random();
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < columns; col++) {
                colors[row][col] = SHADES[random.nextInt(SHADES.length)];
            }
        }
    }

    void draw(Graphics g) {
        Graphics wall = g.create();
        wall.clipRect(x, y, width, height);

        wall.setColor(new Color(0x743A34));
        wall.fillRect(x, y, width, height);

        for (int row = 0; row < colors.length; row++) {
            int offset = (row % 2) * (BRICK_WIDTH / 2);
            for (int col = 0; col < colors[row].length; col++) {
                wall.setColor(colors[row][col]);
                wall.fillRect(x + col * BRICK_WIDTH - offset,
                        y + row * BRICK_HEIGHT,
                        BRICK_WIDTH - 2, BRICK_HEIGHT - 2);
            }
        }
        wall.dispose();
    }
}
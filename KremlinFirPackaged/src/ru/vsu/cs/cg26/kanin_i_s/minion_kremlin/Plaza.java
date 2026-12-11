package ru.vsu.cs.cg26.kanin_i_s.minion_kremlin;

import java.awt.Color;
import java.awt.Graphics;

final class Plaza {
    private static final int ROWS = 12;
    private static final int FIRST_WEIGHT = 4;
    private static final Color STONE = new Color(7106153);
    private static final Color JOINTS = new Color(4277055);

    void draw(Graphics g, int x, int y, int width, int height) {
        Graphics plaza = g.create();
        plaza.clipRect(x, y, width, height);

        plaza.setColor(JOINTS);
        plaza.fillRect(x, y, width, height);
        plaza.setColor(STONE);

        int totalWeight = 114;
        int accumulatedWeight = 0;
        int rowTop = y;

        for (int row = 0; row < ROWS; row++) {
            accumulatedWeight += FIRST_WEIGHT + row;
            int rowBottom = y + height * accumulatedWeight / totalWeight;
            int rowHeight = rowBottom - rowTop;
            int stoneWidth = rowHeight * 3;
            int offset = (row % 2) * (stoneWidth / 2);

            for (int left = x - offset; left < x + width; left += stoneWidth) {
                drawStone(plaza, left, rowTop, stoneWidth - 1, rowHeight - 1);
            }

            rowTop = rowBottom;
        }

        plaza.dispose();
    }

    private void drawStone(Graphics g, int x, int y, int width, int height) {
        int corner = height / 3;
        g.fillPolygon(
                new int[]{x + corner, x + width, x + width, x + width - corner, x, x},
                new int[]{y, y, y + height - corner, y + height, y + height, y + corner},
                6
        );
    }
}
package ru.vsu.cs.cg26.kanin_i_s.minion_kremlin;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Polygon;
import java.awt.RenderingHints;

final class TiledRoof {
    private static final Color FILL = new Color(0x244634);
    private static final Color TRIM = new Color(0x78A472);
    private static final int TILE_RADIUS = 9;
    private static final int TILE_WIDTH = 2 * TILE_RADIUS;

    void draw(Graphics g, int centerX, int baseY, int width, int height) {
        int left = centerX - width / 2;
        int right = left + width;
        int top = baseY - height;
        Polygon triangle = new Polygon(
                new int[]{left, centerX, right},
                new int[]{baseY, top, baseY}, 3);

        Graphics2D roof = (Graphics2D) g.create();
        try {
            roof.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);
            roof.setColor(FILL);
            roof.fill(triangle);

            Graphics2D tiles = (Graphics2D) roof.create();
            try {
                tiles.clip(triangle);
                tiles.setColor(TRIM);
                for (int row = 0, tileBase = top; tileBase <= baseY;
                        row++, tileBase += TILE_RADIUS) {
                    int start = centerX - (width / TILE_WIDTH + 1) * TILE_WIDTH;
                    int offset = (row % 2) * TILE_RADIUS;
                    for (int tileLeft = start + offset; tileLeft < right;
                            tileLeft += TILE_WIDTH) {
                        tiles.drawArc(tileLeft, tileBase - TILE_RADIUS,
                                TILE_WIDTH, TILE_WIDTH, 180, 180);
                    }
                }
            } finally {
                tiles.dispose();
            }

            roof.setColor(TRIM);
            roof.setStroke(new BasicStroke(2f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            roof.draw(triangle);
        } finally {
            roof.dispose();
        }
    }
}

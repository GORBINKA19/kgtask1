package ru.vsu.cs.cg26.kanin_i_s.minion_kremlin;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;

final class Minion {
    private final int x;
    private final int y;

    Minion(int x, int y) {
        this.x = x;
        this.y = y;
    }

    void draw(Graphics g) {
        Graphics2D figure = (Graphics2D) g.create();
        try {
            figure.translate(x, y);
            figure.scale(2.5, 2.5);

            figure.setColor(new Color(0xF5CE45));
            figure.fillRoundRect(0, 0, 56, 76, 28, 28);
            figure.setColor(new Color(0x3270AD));
            figure.fillRoundRect(0, 51, 56, 25, 12, 12);

            figure.setColor(Color.DARK_GRAY);
            figure.fillRect(0, 25, 56, 6);
            figure.fillOval(14, 14, 28, 28);
            figure.fillRect(9, 74, 15, 7);
            figure.fillRect(32, 74, 15, 7);
            figure.drawArc(22, 38, 12, 9, 180, 180);

            figure.setColor(Color.WHITE);
            figure.fillOval(18, 18, 20, 20);
            figure.setColor(Color.BLACK);
            figure.fillOval(25, 25, 6, 6);

        } finally {
            figure.dispose();
        }
    }
}

package ru.vsu.cs.cg26.kanin_i_s.minion_kremlin;

import java.awt.Color;
import java.awt.Graphics;

final class Fir {
    private final int x;
    private final int y;

    Fir(int x, int y) {
        this.x = x;
        this.y = y;
    }

    void draw(Graphics g) {
        g.setColor(new Color(0x70462B));
        g.fillRect(x - 9, y - 18, 18, 18);

        g.setColor(new Color(0x204F32));
        g.fillPolygon(new int[]{x - 36, x, x + 36}, new int[]{y - 18, y - 66, y - 18}, 3);
        g.fillPolygon(new int[]{x - 27, x, x + 27}, new int[]{y - 40, y - 82, y - 40}, 3);
        g.fillPolygon(new int[]{x - 18, x, x + 18}, new int[]{y - 60, y - 96, y - 60}, 3);
    }
}

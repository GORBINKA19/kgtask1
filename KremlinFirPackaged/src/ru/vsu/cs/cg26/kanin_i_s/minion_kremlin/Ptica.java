package ru.vsu.cs.cg26.kanin_i_s.minion_kremlin;

import java.awt.Color;
import java.awt.Graphics2D;

final class Ptica {
    private final int x;
    private final int y;
    private final int w;

    public Ptica(int x, int y, int w) {
        this.x = x;
        this.y = y;
        this.w = w;
    }

    public void draw(Graphics2D g) {
        int h = w / 2;
        g.setColor(Color.BLACK);
        g.drawArc(x - w, y - h / 2, w, h, 0, 90);
        g.drawArc(x, y - h / 2, w, h, 180, -90);
    }
}

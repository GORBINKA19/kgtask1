package ru.vsu.cs.cg26.kanin_i_s.minion_kremlin;

import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;

final class Scene extends JPanel {
    private static final int WIDTH = 1000;
    private static final int HEIGHT = 720;
    private static final int SKY_HEIGHT = 330;

    private final Fir fir = new Fir(500, 485);
    private final Ptica ptica = new Ptica(720, 140, 40);

    Scene() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        g.setColor(new Color(0x398BD0));
        g.fillRect(0, 0, WIDTH, SKY_HEIGHT);

        g.setColor(new Color(0x51534F));
        g.fillRect(0, SKY_HEIGHT, WIDTH, HEIGHT - SKY_HEIGHT);

        g.setColor(new Color(0x576947));
        g.fillRect(0, 419, WIDTH, 120);

        ptica.draw((Graphics2D) g);
        fir.draw(g);
    }
}

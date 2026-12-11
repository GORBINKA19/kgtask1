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


    private final Ptica ptica = new Ptica(720, 140, 40);
    private final Wall wall = new Wall(0, 330, 1000, 120);
    private final Plaza plaza = new Plaza();
    private final Tower tower = new Tower(430, 145);
    private final Fir[] trees = Fir.randomForest();
    private final Minion minion = new Minion(430, 447);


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
        tower.draw(g);
        wall.draw(g);
        g.setColor(new Color(0xD18B73));
        g.fillRect(0, 326, 1000, 8);
        plaza.draw(g, 0, 539, WIDTH, HEIGHT - 539);
        for (Fir tree : trees) {
            tree.draw(g);
        }
        minion.draw(g);

    }
}

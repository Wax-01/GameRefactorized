package com.balitechy.spacewar.main;

import java.awt.Graphics;
import java.util.LinkedList;

import com.balitechy.spacewar.view.BulletView;

public class BulletController {

    private final LinkedList<Bullet> bl = new LinkedList<>();

    public void tick() {
        for (int i = 0; i < bl.size(); i++) {
            Bullet b = bl.get(i);
            if (b.getY() < 0) {
                removeBullet(b);
                i--; // importante: ajustar índice al remover
            } else {
                b.tick();
            }
        }
    }

    public void render(Graphics g, BulletView view) {
        for (Bullet b : bl) {
            view.render(g, b);
        }
    }

    public void addBullet(Bullet bullet) {
        bl.add(bullet);
    }

    public void removeBullet(Bullet bullet) {
        bl.remove(bullet);
    }
}

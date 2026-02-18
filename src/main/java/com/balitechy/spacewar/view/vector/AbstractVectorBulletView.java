package com.balitechy.spacewar.view.vector;

import java.awt.Color;
import java.awt.Graphics;

import com.balitechy.spacewar.main.Bullet;
import com.balitechy.spacewar.view.BulletView;

public abstract class AbstractVectorBulletView implements BulletView {

    protected abstract Color strokeColor();

    @Override
    public void render(Graphics g, Bullet bullet) {
        int x = (int) bullet.getX() + Bullet.WIDTH / 2;
        int y = (int) bullet.getY();

        g.setColor(strokeColor());

        // Línea discontinua
        for (int i = 0; i < Bullet.HEIGHT; i += 6) {
            g.drawLine(x, y + i, x, y + i + 3);
        }
    }
}

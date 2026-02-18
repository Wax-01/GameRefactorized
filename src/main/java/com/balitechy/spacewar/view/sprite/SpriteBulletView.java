package com.balitechy.spacewar.view.sprite;

import java.awt.Graphics;
import java.awt.image.BufferedImage;

import com.balitechy.spacewar.main.Bullet;
import com.balitechy.spacewar.main.Game;
import com.balitechy.spacewar.view.BulletView;

public class SpriteBulletView implements BulletView {

    private final BufferedImage image;

    public SpriteBulletView(Game game) {
        this.image = game.getSprites().getImage(35, 52, Bullet.WIDTH, Bullet.HEIGHT);
    }

    @Override
    public void render(Graphics g, Bullet bullet) {
        g.drawImage(image, (int) bullet.getX(), (int) bullet.getY(), null);
    }
}

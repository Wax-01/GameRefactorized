package com.balitechy.spacewar.view;

import java.awt.Graphics;
import com.balitechy.spacewar.main.Bullet;

public interface BulletView {
    void render(Graphics g, Bullet bullet);
}

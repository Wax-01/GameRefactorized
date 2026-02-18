package com.balitechy.spacewar.view.sprite;

import java.awt.Canvas;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.io.IOException;

import com.balitechy.spacewar.main.SpritesImageLoader;
import com.balitechy.spacewar.view.BackgroundRenderer;

public class BitmapBackgroundRenderer implements BackgroundRenderer {

    private final BufferedImage background;

    public BitmapBackgroundRenderer() throws IOException {
        SpritesImageLoader bg = new SpritesImageLoader("/bg.png");
        bg.loadImage();
        // si tu bg.png es 640x480, esto está bien
        this.background = bg.getImage(0, 0, 640, 480);
    }

    @Override
    public void render(Graphics g, Canvas c) {
        g.drawImage(background, 0, 0, c.getWidth(), c.getHeight(), null);
    }
}

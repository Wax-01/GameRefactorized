package com.balitechy.spacewar.view.vector;

import java.awt.Canvas;
import java.awt.Color;
import java.awt.Graphics;
import java.io.IOException;

import com.balitechy.spacewar.view.BackgroundRenderer;

public abstract class AbstractVectorBackgroundRenderer implements BackgroundRenderer {

    protected abstract Color backgroundColor();
    protected abstract Color strokeColor();

    @Override
    public void render(Graphics g, Canvas c) throws IOException {
        int w = c.getWidth();
        int h = c.getHeight();

        g.setColor(backgroundColor());
        g.fillRect(0, 0, w, h);

        // Planeta
        g.setColor(strokeColor());
        int radius = 180;
        g.drawOval(-radius / 2, -radius / 2, radius, radius);
    }
}

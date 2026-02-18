package com.balitechy.spacewar.view.vector;

import java.awt.Canvas;
import java.awt.Color;
import java.awt.Graphics;
import java.io.IOException;

import com.balitechy.spacewar.view.BackgroundRenderer;

public class VectorBackgroundRenderer implements BackgroundRenderer {

    @Override
    public void render(Graphics g, Canvas c) throws IOException {

        int w = c.getWidth();
        int h = c.getHeight();

        // Fondo blanco
        g.setColor(Color.WHITE);
        g.fillRect(0, 0, w, h);

        // Círculo grande (planeta)
        g.setColor(Color.BLACK);
        int radius = 180;
        g.drawOval(-radius / 2, -radius / 2, radius, radius);
    }
}


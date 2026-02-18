package com.balitechy.spacewar.view.vector;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Polygon;

import com.balitechy.spacewar.main.Player;
import com.balitechy.spacewar.view.PlayerView;

public class VectorPlayerView implements PlayerView {

    @Override
    public void render(Graphics g, Player player) {

        int x = (int) player.getX();
        int y = (int) player.getY();

        int drawW = Player.WIDTH;
        int drawH = Player.HEIGHT * 2; // altura alargada pero proporcionada

        // -------- Triángulo externo --------
        int topX = x + drawW / 2;
        int topY = y - (drawH - Player.HEIGHT);

        int leftX = x + 4;
        int leftY = y + Player.HEIGHT;

        int rightX = x + drawW - 4;
        int rightY = y + Player.HEIGHT;

        int[] outerX = { topX, rightX, leftX };
        int[] outerY = { topY, rightY, leftY };

        // -------- Triángulo interno (misma forma escalada) --------
        double scale = 0.65;

        int cx = (topX + leftX + rightX) / 3;
        int cy = (topY + leftY + rightY) / 3;

        int[] innerX = new int[3];
        int[] innerY = new int[3];

        for (int i = 0; i < 3; i++) {
            innerX[i] = (int) Math.round(cx + (outerX[i] - cx) * scale);
            innerY[i] = (int) Math.round(cy + (outerY[i] - cy) * scale);
        }

        g.setColor(Color.BLACK);
        g.drawPolygon(new Polygon(outerX, outerY, 3));
        g.drawPolygon(new Polygon(innerX, innerY, 3));
    }
}


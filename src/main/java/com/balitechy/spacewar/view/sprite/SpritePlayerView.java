package com.balitechy.spacewar.view.sprite;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.image.BufferedImage;

import com.balitechy.spacewar.main.Game;
import com.balitechy.spacewar.main.Player;
import com.balitechy.spacewar.view.PlayerView;

public class SpritePlayerView implements PlayerView {

    private final BufferedImage image;

    public SpritePlayerView(Game game) {
        this.image = game.getSprites().getImage(219, 304, Player.WIDTH, Player.HEIGHT);
    }

    @Override
    public void render(Graphics g, Player player) {
        g.setColor(Color.white);
        g.drawImage(image, (int) player.getX(), (int) player.getY(), null);
    }
}

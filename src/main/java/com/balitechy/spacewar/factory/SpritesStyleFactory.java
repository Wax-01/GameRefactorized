package com.balitechy.spacewar.factory;

import java.io.IOException;

import com.balitechy.spacewar.main.Game;
import com.balitechy.spacewar.view.BackgroundRenderer;
import com.balitechy.spacewar.view.BulletView;
import com.balitechy.spacewar.view.PlayerView;
import com.balitechy.spacewar.view.sprite.BitmapBackgroundRenderer;
import com.balitechy.spacewar.view.sprite.SpriteBulletView;
import com.balitechy.spacewar.view.sprite.SpritePlayerView;

public class SpritesStyleFactory implements VisualStyleFactory {

    @Override
    public PlayerView createPlayerView(Game game) {
        return new SpritePlayerView(game);
    }

    @Override
    public BulletView createBulletView(Game game) {
        return new SpriteBulletView(game);
    }

    @Override
    public BackgroundRenderer createBackgroundRenderer() throws IOException {
        return new BitmapBackgroundRenderer();
    }
}

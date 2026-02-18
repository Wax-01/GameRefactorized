package com.balitechy.spacewar.factory;

import java.io.IOException;

import com.balitechy.spacewar.main.Game;
import com.balitechy.spacewar.view.BackgroundRenderer;
import com.balitechy.spacewar.view.BulletView;
import com.balitechy.spacewar.view.PlayerView;
import com.balitechy.spacewar.view.vector.VectorBackgroundRenderer;
import com.balitechy.spacewar.view.vector.VectorBulletView;
import com.balitechy.spacewar.view.vector.VectorPlayerView;

public class VectorStyleFactory implements VisualStyleFactory {

    @Override
    public PlayerView createPlayerView(Game game) {
        return new VectorPlayerView();
    }

    @Override
    public BulletView createBulletView(Game game) {
        return new VectorBulletView();
    }

    @Override
    public BackgroundRenderer createBackgroundRenderer() throws IOException {
        return new VectorBackgroundRenderer();
    }
}

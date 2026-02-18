package com.balitechy.spacewar.factory;

import java.io.IOException;

import com.balitechy.spacewar.main.Game;
import com.balitechy.spacewar.view.BackgroundRenderer;
import com.balitechy.spacewar.view.BulletView;
import com.balitechy.spacewar.view.PlayerView;
import com.balitechy.spacewar.view.vector.colorful.ColorfulVectorBackgroundRenderer;
import com.balitechy.spacewar.view.vector.colorful.ColorfulVectorBulletView;
import com.balitechy.spacewar.view.vector.colorful.ColorfulVectorPlayerView;

public class ColorfulVectorStyleFactory implements VisualStyleFactory {

    @Override
    public PlayerView createPlayerView(Game game) {
        return new ColorfulVectorPlayerView();
    }

    @Override
    public BulletView createBulletView(Game game) {
        return new ColorfulVectorBulletView();
    }

    @Override
    public BackgroundRenderer createBackgroundRenderer() throws IOException {
        return new ColorfulVectorBackgroundRenderer();
    }
}

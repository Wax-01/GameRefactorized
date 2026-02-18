package com.balitechy.spacewar.factory;

import java.io.IOException;

import com.balitechy.spacewar.main.Game;
import com.balitechy.spacewar.view.BackgroundRenderer;
import com.balitechy.spacewar.view.BulletView;
import com.balitechy.spacewar.view.PlayerView;

/**
 * Abstract Factory: crea los "productos" visuales del juego
 * (jugador, balas y fondo) sin que el núcleo conozca implementaciones concretas.
 */
public interface VisualStyleFactory {

    PlayerView createPlayerView(Game game);

    BulletView createBulletView(Game game);

    BackgroundRenderer createBackgroundRenderer() throws IOException;
}

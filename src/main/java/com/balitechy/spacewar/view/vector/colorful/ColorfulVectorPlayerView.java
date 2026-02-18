package com.balitechy.spacewar.view.vector.colorful;

import java.awt.Color;
import com.balitechy.spacewar.view.vector.AbstractVectorPlayerView;

public class ColorfulVectorPlayerView extends AbstractVectorPlayerView {
    @Override
    protected Color strokeColor() {
        return new Color(0, 128, 255); // azul
    }
}

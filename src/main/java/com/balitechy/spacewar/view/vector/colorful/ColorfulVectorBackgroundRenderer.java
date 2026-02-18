package com.balitechy.spacewar.view.vector.colorful;

import java.awt.Color;
import com.balitechy.spacewar.view.vector.AbstractVectorBackgroundRenderer;

public class ColorfulVectorBackgroundRenderer extends AbstractVectorBackgroundRenderer {
    @Override
    protected Color backgroundColor() {
        return new Color(255, 255, 240); // blanco cálido
    }

    @Override
    protected Color strokeColor() {
        return new Color(0, 150, 0); // verde
    }
}

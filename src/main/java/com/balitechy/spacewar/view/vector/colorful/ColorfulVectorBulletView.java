package com.balitechy.spacewar.view.vector.colorful;

import java.awt.Color;
import com.balitechy.spacewar.view.vector.AbstractVectorBulletView;

public class ColorfulVectorBulletView extends AbstractVectorBulletView {
    @Override
    protected Color strokeColor() {
        return new Color(255, 0, 128); // magenta
    }
}

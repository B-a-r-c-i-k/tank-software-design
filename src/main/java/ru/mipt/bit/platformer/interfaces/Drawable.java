package ru.mipt.bit.platformer.interfaces;

import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.GridPoint2;
import com.badlogic.gdx.math.Rectangle;

public interface Drawable extends Object {
    Rectangle getRectangle();
    void dispose();
    TextureRegion getGraphics();

    @Override
    GridPoint2 getCoordinates();
}

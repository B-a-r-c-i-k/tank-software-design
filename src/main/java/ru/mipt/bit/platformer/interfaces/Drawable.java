package ru.mipt.bit.platformer.interfaces;

import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.GridPoint2;
import com.badlogic.gdx.math.Rectangle;

public interface Drawable extends GameObject {
    Rectangle getRectangle();
    void dispose();
    TextureRegion getGraphics();

    @Override
    GridPoint2 getCoordinates();

    void draw(Batch batch);
}

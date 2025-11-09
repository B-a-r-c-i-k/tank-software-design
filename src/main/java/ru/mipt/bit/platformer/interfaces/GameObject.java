package ru.mipt.bit.platformer.interfaces;

import com.badlogic.gdx.math.GridPoint2;

public interface GameObject {
    void setCoordinates(GridPoint2 coordinates);
    GridPoint2 getCoordinates();
}

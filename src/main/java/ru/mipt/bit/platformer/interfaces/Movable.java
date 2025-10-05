package ru.mipt.bit.platformer.interfaces;

import com.badlogic.gdx.math.GridPoint2;

public interface Movable extends Object {
    GridPoint2 getDestinationCoordinates();

    void setDestinationCoordinates(GridPoint2 destinationCoordinates);

    void setRotation(float rotation);

    float getRotation();

//    void move();

    float getMovementProgress();

    void setMovementProgress(float v);

    void move(float deltaTime);

    void updateDestinationCoordinates(GridPoint2 deltaCoordinates);
}

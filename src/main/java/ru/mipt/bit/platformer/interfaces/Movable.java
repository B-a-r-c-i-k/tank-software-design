package ru.mipt.bit.platformer.interfaces;

import com.badlogic.gdx.math.GridPoint2;
import ru.mipt.bit.platformer.keys.Direction;

public interface Movable extends GameObject {
    GridPoint2 getDestinationCoordinates();

    void setDestinationCoordinates(GridPoint2 destinationCoordinates);

    void setRotation(float rotation);

    float getRotation();

//    void move();

    float getMovementProgress();

    void setMovementProgress(float v);

    void move(float deltaTime);

    void calculateNextMove(Direction direction);

    void updateDestinationCoordinates(GridPoint2 deltaCoordinates);
}

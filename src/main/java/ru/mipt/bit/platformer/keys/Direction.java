package ru.mipt.bit.platformer.keys;

import com.badlogic.gdx.math.GridPoint2;

public enum Direction {
    UpKey (new GridPoint2(0, 1), 90f),
    LeftKey (new GridPoint2(-1, 0), -180f),
    DownKey (new GridPoint2(0, -1), -90f),
    RightKey (new GridPoint2(1, 0), 0f);

    GridPoint2 direction;
    float rotation;

    public GridPoint2 getDirection() {
        return direction;
    }

    public float getRotation() {
        return rotation;
    }

    Direction(GridPoint2 direction, float rotation) {
        this.direction = direction;
        this.rotation = rotation;
    }
}

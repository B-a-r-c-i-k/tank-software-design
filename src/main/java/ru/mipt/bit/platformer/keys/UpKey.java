package ru.mipt.bit.platformer.keys;

import com.badlogic.gdx.Gdx;
import ru.mipt.bit.platformer.interfaces.Key;
import ru.mipt.bit.platformer.interfaces.Movable;

import static com.badlogic.gdx.Input.Keys.UP;
import static com.badlogic.gdx.Input.Keys.W;

public class UpKey implements Key {
    Direction direction;
    Movable object;

    public UpKey(Direction direction, Movable object) {
        this.direction = direction;
        this.object = object;
    }

    @Override
    public boolean isPressed() {
        return Gdx.input.isKeyPressed(UP) || Gdx.input.isKeyPressed(W);
    }

    @Override
    public void process() {
        object.updateDestinationCoordinates(direction.getDirection());
        object.setRotation(direction.getRotation());
        object.setMovementProgress(0f);
    }
}

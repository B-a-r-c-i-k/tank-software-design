package ru.mipt.bit.platformer.objects;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.GridPoint2;
import com.badlogic.gdx.math.Rectangle;
import ru.mipt.bit.platformer.MapHolder;
import ru.mipt.bit.platformer.interfaces.Drawable;
import ru.mipt.bit.platformer.interfaces.Movable;
import ru.mipt.bit.platformer.keys.Direction;
import ru.mipt.bit.platformer.util.TileMovement;

import static com.badlogic.gdx.math.MathUtils.isEqual;
import static ru.mipt.bit.platformer.GameDesktopLauncher.MOVEMENT_SPEED;
import static ru.mipt.bit.platformer.util.GdxGameUtils.continueProgress;
import static ru.mipt.bit.platformer.util.GdxGameUtils.createBoundingRectangle;

public class Tank implements Drawable, Movable {
    private Texture texture;
    private TextureRegion graphics;
    private Rectangle rectangle;
    private GridPoint2 coordinates;
    private GridPoint2 destinationCoordinates;
    private float movementProgress;
    private float rotation;
    private TileMovement tileMovement;

    public Tank(Texture texture, GridPoint2 coordinates, TileMovement tileMovement) {
        this.texture = texture;
        graphics = new TextureRegion(texture);
        rectangle = createBoundingRectangle(graphics);
        destinationCoordinates = coordinates;
        this.coordinates = new GridPoint2(destinationCoordinates);
        movementProgress = 1f;
        rotation = 0f;
        this.tileMovement = tileMovement;
    }


    @Override
    public float getMovementProgress() {
        return movementProgress;
    }

    @Override
    public void setMovementProgress(float movementProgress) {
        this.movementProgress = movementProgress;
    }

    @Override
    public GridPoint2 getDestinationCoordinates() {
        return destinationCoordinates;
    }

    @Override
    public void setDestinationCoordinates(GridPoint2 destinationCoordinates) {
        this.destinationCoordinates = destinationCoordinates;
    }

    @Override
    public void setRotation(float rotation) {
        this.rotation = rotation;
    }

    @Override
    public float getRotation() {
        return rotation;
    }

    @Override
    public void setCoordinates(GridPoint2 coordinates) {
        this.coordinates = coordinates;
    }

    @Override
    public GridPoint2 getCoordinates() {
        return coordinates;
    }

    @Override
    public void updateDestinationCoordinates(GridPoint2 deltaCoordinates) {
        destinationCoordinates.x += deltaCoordinates.x;
        destinationCoordinates.y += deltaCoordinates.y;
    }

    public GridPoint2 calculateNewDestinationCoordinates(GridPoint2 deltaCoordinates) {
        GridPoint2 newCoordinates = new GridPoint2(destinationCoordinates);
        newCoordinates.x += deltaCoordinates.x;
        newCoordinates.y += deltaCoordinates.y;
        return newCoordinates;
    }

    @Override
    public TextureRegion getGraphics() {
        return graphics;
    }

    @Override
    public Rectangle getRectangle() {
        return rectangle;
    }

    @Override
    public void dispose() {
        texture.dispose();
    }

    @Override
    public void move(float deltaTime) {
        tileMovement.moveRectangleBetweenTileCenters(getRectangle(), getCoordinates(), getDestinationCoordinates(), getMovementProgress());

        setMovementProgress(continueProgress(getMovementProgress(), deltaTime, MOVEMENT_SPEED));
        if (isEqual(getMovementProgress(), 1f)) {
            // record that the player has reached his/her destination
            setCoordinates(getDestinationCoordinates());
        }
    }

    @Override
    public void calculateNextMove(Direction direction) {
        if (isEqual(movementProgress, 1f)) {
            if (!checkObstacle(calculateNewDestinationCoordinates(direction.getDirection()))) {
                updateDestinationCoordinates(direction.getDirection());
                setMovementProgress(0f);
            }
            setRotation(direction.getRotation());
        }
    }

    private boolean checkObstacle(GridPoint2 newCoordinates) {
        for (Tree obstacle : MapHolder.getInstance().getObstacles()) {
            if (obstacle.getCoordinates().equals(newCoordinates))
                return true;
        }
        return false;
    }
}

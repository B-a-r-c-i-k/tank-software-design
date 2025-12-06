package ru.mipt.bit.platformer.objects;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.badlogic.gdx.math.GridPoint2;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Interpolation;
import ru.mipt.bit.platformer.controller.CellController;
import ru.mipt.bit.platformer.interfaces.Drawable;
import ru.mipt.bit.platformer.interfaces.Movable;
import ru.mipt.bit.platformer.keys.Direction;
import ru.mipt.bit.platformer.util.TileMovement;

import static com.badlogic.gdx.math.MathUtils.isEqual;
import static ru.mipt.bit.platformer.GameDesktopLauncher.MOVEMENT_SPEED;
import static ru.mipt.bit.platformer.util.GdxGameUtils.*;

public class Tank implements Drawable, Movable {
    private Texture texture;
    private TextureRegion graphics;
    private Rectangle rectangle;
    private GridPoint2 coordinates;
    private GridPoint2 destinationCoordinates;
    private float movementProgress;
    private float rotation;
    private Direction currentDirection;
    private TileMovement tileMovement;
    private int health;

    public Tank(Texture texture, GridPoint2 coordinates, TileMovement tileMovement) {
        this.texture = texture;
        graphics = new TextureRegion(texture);
        rectangle = createBoundingRectangle(graphics);
        destinationCoordinates = coordinates;
        this.coordinates = new GridPoint2(destinationCoordinates);
        movementProgress = 1f;
        rotation = 0f;
        currentDirection = Direction.RightKey;
        this.tileMovement = tileMovement;
        health = 100;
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

    public boolean isMoving() {
        return !isEqual(movementProgress, 1f);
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
    public void draw(Batch batch) {
        tileMovement.moveRectangleBetweenTileCenters(getRectangle(), getCoordinates(), getDestinationCoordinates(), getMovementProgress());
        drawTextureRegionUnscaled(batch, getGraphics(), getRectangle(), getRotation());
    }

    @Override
    public void move(float deltaTime) {
        setMovementProgress(continueProgress(getMovementProgress(), deltaTime, MOVEMENT_SPEED));
        if (isEqual(getMovementProgress(), 1f)) {
            CellController.getInstance().completeMovement(coordinates, destinationCoordinates);
            setCoordinates(getDestinationCoordinates());
        }
    }

    @Override
    public void calculateNextMove(Direction direction) {
        if (isEqual(getMovementProgress(), 1f)) {
            if (CellController.getInstance().canMoveTo(calculateNewDestinationCoordinates(direction.getDirection()))) {
                updateDestinationCoordinates(direction.getDirection());
                CellController.getInstance().reserveMovement(coordinates, destinationCoordinates);
                setMovementProgress(0f);
            }
            setRotation(direction.getRotation());
            currentDirection = direction;
        }
    }

    public Bullet shoot(Texture bulletTexture, TiledMapTileLayer groundLayer) {
        if (!isEqual(getMovementProgress(), 1f)) {
            return null;
        }

        GridPoint2 bulletStart = new GridPoint2(coordinates);
        GridPoint2 nextCell = new GridPoint2(coordinates);
        nextCell.x += currentDirection.getDirection().x;
        nextCell.y += currentDirection.getDirection().y;

        if (!CellController.getInstance().isInsideField(nextCell)) {
            return null;
        }

        Bullet bullet = new Bullet(bulletTexture, bulletStart, currentDirection, new TileMovement(groundLayer, Interpolation.smooth), this);
        return bullet;
    }

    public int getHealth() {
        return health;
    }

    public boolean takeDamage(int damage) {
        health -= damage;
        return health > 0;
    }
}

package ru.mipt.bit.platformer.objects;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.GridPoint2;
import com.badlogic.gdx.math.Rectangle;
import ru.mipt.bit.platformer.controller.CellController;
import ru.mipt.bit.platformer.interfaces.Drawable;
import ru.mipt.bit.platformer.keys.Direction;
import ru.mipt.bit.platformer.util.TileMovement;

import static com.badlogic.gdx.math.MathUtils.isEqual;
import static ru.mipt.bit.platformer.GameDesktopLauncher.MOVEMENT_SPEED;
import static ru.mipt.bit.platformer.util.GdxGameUtils.*;

public class Bullet implements Drawable {
    private Texture texture;
    private TextureRegion graphics;
    private Rectangle rectangle;
    private GridPoint2 coordinates;
    private GridPoint2 destinationCoordinates;
    private float movementProgress;
    private Direction direction;
    private TileMovement tileMovement;
    private boolean isDestroyed;
    private Tank shooter;
    private int damage;
    private CellController cellController;

    public Bullet(Texture texture, GridPoint2 startCoordinates, Direction direction, TileMovement tileMovement, Tank shooter, CellController cellController) {
        this(texture, startCoordinates, direction, tileMovement, shooter, 10, cellController);
    }

    public Bullet(Texture texture, GridPoint2 startCoordinates, Direction direction, TileMovement tileMovement, Tank shooter, int damage, CellController cellController) {
        this.texture = texture;
        this.graphics = new TextureRegion(texture);
        this.rectangle = createBoundingRectangle(graphics);
        this.direction = direction;
        this.shooter = shooter;
        this.damage = damage;
        this.tileMovement = tileMovement;
        this.cellController = cellController;

        this.coordinates = new GridPoint2(startCoordinates);
        this.destinationCoordinates = new GridPoint2(startCoordinates.x + direction.getDirection().x, 
                                                     startCoordinates.y + direction.getDirection().y);
        this.movementProgress = 0f;
        this.isDestroyed = false;
    }

    public void live(float deltaTime) {
        if (isDestroyed) {
            return;
        }

        setMovementProgress(continueProgress(getMovementProgress(), deltaTime, MOVEMENT_SPEED * 2f));
        
        if (isEqual(getMovementProgress(), 1f)) {
            GridPoint2 nextCell = new GridPoint2(destinationCoordinates.x + direction.getDirection().x,
                                                 destinationCoordinates.y + direction.getDirection().y);
            
            if (cellController.canMoveTo(nextCell)) {

                cellController.completeMovement(coordinates, destinationCoordinates);
                setCoordinates(getDestinationCoordinates());

                cellController.reserveMovement(destinationCoordinates, nextCell);
                setDestinationCoordinates(nextCell);
                setMovementProgress(0f);
            } else {
                destroy();
            }
        }
    }

    public void destroy() {
        if (!isDestroyed) {
            isDestroyed = true;

            cellController.unregisterOccupiedCell(coordinates);
            cellController.unregisterOccupiedCell(destinationCoordinates);
        }
    }

    public boolean isDestroyed() {
        return isDestroyed;
    }

    public Tank getShooter() {
        return shooter;
    }

    public int getDamage() {
        return damage;
    }

    public float getMovementProgress() {
        return movementProgress;
    }

    public void setMovementProgress(float movementProgress) {
        this.movementProgress = movementProgress;
    }

    public GridPoint2 getDestinationCoordinates() {
        return destinationCoordinates;
    }

    public void setDestinationCoordinates(GridPoint2 destinationCoordinates) {
        this.destinationCoordinates = destinationCoordinates;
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
    public Rectangle getRectangle() {
        return rectangle;
    }

    @Override
    public TextureRegion getGraphics() {
        return graphics;
    }

    @Override
    public void dispose() {
        texture.dispose();
    }

    @Override
    public void draw(Batch batch) {
        if (!isDestroyed) {
            tileMovement.moveRectangleBetweenTileCenters(getRectangle(), getCoordinates(), getDestinationCoordinates(), getMovementProgress());
            drawTextureRegionUnscaled(batch, getGraphics(), getRectangle(), direction.getRotation());
        }
    }
}


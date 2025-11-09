package ru.mipt.bit.platformer.objects;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.badlogic.gdx.math.GridPoint2;
import com.badlogic.gdx.math.Rectangle;
import ru.mipt.bit.platformer.interfaces.Drawable;

import static ru.mipt.bit.platformer.util.GdxGameUtils.*;

public class Tree implements Drawable {
    private Texture texture;
    private TextureRegion graphics;
    private GridPoint2 coordinates;
    private Rectangle rectangle;

    public Tree(Texture greenTexture, GridPoint2 obstacleCoordinates) {
        this.texture = greenTexture;
        this.graphics = new TextureRegion(greenTexture);
        this.coordinates = obstacleCoordinates;
        this.rectangle = createBoundingRectangle(graphics);
    }

    public void moveAtTileCenter(TiledMapTileLayer groundLayer) {
        moveRectangleAtTileCenter(groundLayer, rectangle, coordinates);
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
        drawTextureRegionUnscaled(batch, getGraphics(), getRectangle(), 0f);
    }
}

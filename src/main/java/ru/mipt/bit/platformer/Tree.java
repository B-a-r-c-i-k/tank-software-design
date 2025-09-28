package ru.mipt.bit.platformer;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.badlogic.gdx.math.GridPoint2;
import com.badlogic.gdx.math.Rectangle;

import static ru.mipt.bit.platformer.util.GdxGameUtils.createBoundingRectangle;
import static ru.mipt.bit.platformer.util.GdxGameUtils.moveRectangleAtTileCenter;

public class Tree {
    private Texture texture;
    private TextureRegion graphics;
    private GridPoint2 coordinates = new GridPoint2();
    private Rectangle rectangle = new Rectangle();

    public Tree(Texture greenTexture, GridPoint2 obstacleCoordinates) {
        this.texture = greenTexture;
        this.graphics = new TextureRegion(greenTexture);
        this.coordinates = obstacleCoordinates;
        this.rectangle = createBoundingRectangle(graphics);
    }

    public void moveTreeAtTileCenter(TiledMapTileLayer groundLayer) {
        moveRectangleAtTileCenter(groundLayer, rectangle, coordinates);
    }

    public GridPoint2 getCoordinates() {
        return coordinates;
    }

    public Rectangle getRectangle() {
        return rectangle;
    }

    public TextureRegion getGraphics() {
        return graphics;
    }

    public void dispose() {
        texture.dispose();
    }
}

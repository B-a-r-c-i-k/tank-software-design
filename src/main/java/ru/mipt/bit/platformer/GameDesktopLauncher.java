package ru.mipt.bit.platformer;

import com.badlogic.gdx.ApplicationListener;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3Application;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3ApplicationConfiguration;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.maps.MapRenderer;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.badlogic.gdx.maps.tiled.TmxMapLoader;
import com.badlogic.gdx.math.GridPoint2;
import com.badlogic.gdx.math.Interpolation;
import ru.mipt.bit.platformer.keys.*;
import ru.mipt.bit.platformer.objects.Tank;
import ru.mipt.bit.platformer.objects.Tree;
import ru.mipt.bit.platformer.util.TileMovement;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Random;

import static com.badlogic.gdx.graphics.GL20.GL_COLOR_BUFFER_BIT;
import static ru.mipt.bit.platformer.util.GdxGameUtils.*;

public class GameDesktopLauncher implements ApplicationListener {

    public static final float MOVEMENT_SPEED = 0.4f;

    private Batch batch;

    private TiledMap level;
    private MapRenderer levelRenderer;
    private TiledMapTileLayer groundLayer;
    private MapHolder mapHolder = MapHolder.getInstance();

    public void createMap(String filename) throws IOException {
        if (filename != null && !filename.isEmpty()) {
            loadMapFromFile(filename);
        } else {
            generateRandomMap(10, 6);
        }
    }

    private void loadMapFromFile(String filename) throws IOException {
        InputStream inputStream = GameDesktopLauncher.class.getResourceAsStream(filename);
        BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));
        String line;
        int rowIndex = 0;

        while ((line = reader.readLine()) != null) {
            for (int colIndex = 0; colIndex < line.length(); colIndex++) {
                char cellChar = line.charAt(colIndex);
                switch (cellChar) {
                    case 'T':
                        mapHolder.addObstacle(
                                new Tree(
                                    new Texture("images/greenTree.png"),
                                    new GridPoint2(colIndex, rowIndex)
                                )
                        );
                        break;
                    case 'X':
                        mapHolder.setTank(
                                new Tank(
                                        new Texture("images/tank_blue.png"),
                                        new GridPoint2(colIndex, rowIndex),
                                        new TileMovement(groundLayer, Interpolation.smooth)
                                )
                        );
                        break;
                }
            }
            rowIndex++;
        }
        reader.close();
    }

    private void generateRandomMap(int width, int height) {
        Random rand = new Random();
        int numTrees = rand.nextInt((width * height / 4) - (width * height / 8)) + (width * height / 8);

        while (mapHolder.getObstacles().size() < numTrees) {
            GridPoint2 coordinates = new GridPoint2(rand.nextInt(width), rand.nextInt(height));
            boolean overlaps = false;

            for (Tree tree : mapHolder.getObstacles()) {
                if (tree.getCoordinates().equals(coordinates)) {
                    overlaps = true;
                    break;
                }
            }

            if (!overlaps) {
                mapHolder.addObstacle(
                    new Tree(
                        new Texture("images/greenTree.png"),
                        coordinates
                    )
                );
            }
        }

        // (TODO) добавить уникальность
        mapHolder.setTank(
            new Tank(
                new Texture("images/tank_blue.png"),
                new GridPoint2(rand.nextInt(width), rand.nextInt(height)),
                new TileMovement(groundLayer, Interpolation.smooth)
            )
        );
    }

    @Override
    public void create() {
        batch = new SpriteBatch();

        // load level tiles
        level = new TmxMapLoader().load("level.tmx");
        levelRenderer = createSingleLayerMapRenderer(level, batch);
        groundLayer = getSingleLayer(level);

        try {
            createMap("/map/map.txt");
//            createMap(null);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        for (Tree tree : MapHolder.instance.getObstacles()) {
            tree.moveAtTileCenter(groundLayer);
        }
    }

    @Override
    public void render() {
        clearScreen();

        KeyHandler.handle(
                new UpKey(Direction.UpKey, mapHolder.getTank()),
                new LeftKey(Direction.LeftKey, mapHolder.getTank()),
                new DownKey(Direction.DownKey, mapHolder.getTank()),
                new RightKey(Direction.RightKey, mapHolder.getTank())
        );

        mapHolder.getTank().move(Gdx.graphics.getDeltaTime());

        drawLevel();
    }

    private void drawLevel() {
        levelRenderer.render();
        batch.begin();
        drawTextureRegionUnscaled(batch, mapHolder.getTank().getGraphics(),
                mapHolder.getTank().getRectangle(), mapHolder.getTank().getRotation());
        for (Tree tree : mapHolder.getObstacles()) {
            drawTextureRegionUnscaled(batch, tree.getGraphics(), tree.getRectangle(), 0f);
        }
        batch.end();
    }

    private static void clearScreen() {
        Gdx.gl.glClearColor(0f, 0f, 0.2f, 1f);
        Gdx.gl.glClear(GL_COLOR_BUFFER_BIT);
    }

    @Override
    public void resize(int width, int height) {
        // do not react to window resizing
    }

    @Override
    public void pause() {
        // game doesn't get paused
    }

    @Override
    public void resume() {
        // game doesn't get paused
    }

    @Override
    public void dispose() {
        // dispose of all the native resources (classes which implement com.badlogic.gdx.utils.Disposable)
        mapHolder.disposeObjects();
        level.dispose();
        batch.dispose();
    }

    public static void main(String[] args) {
        Lwjgl3ApplicationConfiguration config = new Lwjgl3ApplicationConfiguration();
        // level width: 10 tiles x 128px, height: 8 tiles x 128px
        config.setWindowedMode(1280, 1024);
        new Lwjgl3Application(new GameDesktopLauncher(), config);
    }
}

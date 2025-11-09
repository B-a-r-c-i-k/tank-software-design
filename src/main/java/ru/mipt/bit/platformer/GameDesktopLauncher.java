package ru.mipt.bit.platformer;

import com.badlogic.gdx.ApplicationListener;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3Application;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3ApplicationConfiguration;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.maps.MapRenderer;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.badlogic.gdx.maps.tiled.TmxMapLoader;
import ru.mipt.bit.platformer.command.ToggleHealthBarsCommand;
import ru.mipt.bit.platformer.controller.CellController;
import ru.mipt.bit.platformer.controller.TankAIController;
import ru.mipt.bit.platformer.interfaces.MapGenerationStrategy;
import ru.mipt.bit.platformer.keys.*;
import ru.mipt.bit.platformer.mapgenerators.FileMapGenerationStrategy;
import ru.mipt.bit.platformer.mapgenerators.RandomMapGenerationStrategy;
import ru.mipt.bit.platformer.objects.Tank;
import ru.mipt.bit.platformer.objects.Tree;

import java.io.IOException;

import static com.badlogic.gdx.graphics.GL20.GL_COLOR_BUFFER_BIT;
import static ru.mipt.bit.platformer.util.GdxGameUtils.createSingleLayerMapRenderer;
import static ru.mipt.bit.platformer.util.GdxGameUtils.getSingleLayer;

public class GameDesktopLauncher implements ApplicationListener {

    public static final float MOVEMENT_SPEED = 0.4f;

    private Batch batch;

    private TiledMap level;
    private MapRenderer levelRenderer;
    private TiledMapTileLayer groundLayer;
    private MapGenerationStrategy mapStrategy;
    private ToggleHealthBarsCommand toggleHealthBarsCommand;
    private MapHolder mapHolder = MapHolder.getInstance();

    private TankAIController tankAIController;

    @Override
    public void create() {
        batch = new SpriteBatch();

        level = new TmxMapLoader().load("level.tmx");
        levelRenderer = createSingleLayerMapRenderer(level, batch);
        groundLayer = getSingleLayer(level);

        try {
//            setMapGenerationStrategy("/map/map.txt");
            setMapGenerationStrategy(null);
            generateMap();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        CellController.getInstance().registerMapObjects();
        CellController.getInstance().setFieldSize(10, 7);

        toggleHealthBarsCommand = new ToggleHealthBarsCommand(
                MapHolder.getInstance().getHealthBarControllers()
        );

        tankAIController = new TankAIController();

        for (Tree tree : MapHolder.instance.getObstacles()) {
            tree.moveAtTileCenter(groundLayer);
        }
    }

    public void setMapGenerationStrategy(String filename) {
        if (filename != null && !filename.isEmpty()) {
            this.mapStrategy = new FileMapGenerationStrategy(filename);
        } else {
            this.mapStrategy = new RandomMapGenerationStrategy(10, 7);
        }
    }

    private void generateMap() throws IOException {
        mapStrategy.generate(MapHolder.instance, groundLayer);
    }

    @Override
    public void render() {
        clearScreen();

        KeyHandler.handle(
                new UpKey(Direction.UpKey, mapHolder.getPlayerTank()),
                new LeftKey(Direction.LeftKey, mapHolder.getPlayerTank()),
                new DownKey(Direction.DownKey, mapHolder.getPlayerTank()),
                new RightKey(Direction.RightKey, mapHolder.getPlayerTank())
        );

        if (Gdx.input.isKeyJustPressed(Input.Keys.L)) {
            toggleHealthBarsCommand.execute();
        }

        tankAIController.calculateMoveAI();

        mapHolder.getPlayerTank().move(Gdx.graphics.getDeltaTime());
        for (Tank tank : mapHolder.getTanks()) {
            tank.move(Gdx.graphics.getDeltaTime());
        }
        drawLevel();
    }

    private void drawLevel() {
        levelRenderer.render();
        batch.begin();

        mapHolder.getPlayerTank().draw(batch);
//        mapHolder.getTanks().forEach(tank -> tank.draw(batch));
        mapHolder.getHealthBarControllers().forEach(healthBar -> healthBar.draw(batch));
        mapHolder.getObstacles().forEach(tree -> tree.draw(batch));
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

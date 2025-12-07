package ru.mipt.bit.platformer;

import com.badlogic.gdx.ApplicationListener;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3Application;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3ApplicationConfiguration;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.maps.MapRenderer;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.badlogic.gdx.maps.tiled.TmxMapLoader;
import com.badlogic.gdx.math.GridPoint2;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import ru.mipt.bit.platformer.command.ShootCommand;
import ru.mipt.bit.platformer.command.ToggleHealthBarsCommand;
import ru.mipt.bit.platformer.config.GameConfig;
import ru.mipt.bit.platformer.controller.CellController;
import ru.mipt.bit.platformer.controller.TankAIController;
import ru.mipt.bit.platformer.interfaces.GameObject;
import ru.mipt.bit.platformer.interfaces.MapGenerationStrategy;
import ru.mipt.bit.platformer.interfaces.Observer;
import ru.mipt.bit.platformer.keys.*;
import ru.mipt.bit.platformer.mapgenerators.FileMapGenerationStrategy;
import ru.mipt.bit.platformer.mapgenerators.RandomMapGenerationStrategy;
import ru.mipt.bit.platformer.objects.Bullet;
import ru.mipt.bit.platformer.objects.Tank;
import ru.mipt.bit.platformer.objects.Tree;
import ru.mipt.bit.platformer.util.TileMovement;

import java.io.IOException;

import static com.badlogic.gdx.graphics.GL20.GL_COLOR_BUFFER_BIT;
import static ru.mipt.bit.platformer.util.GdxGameUtils.createSingleLayerMapRenderer;
import static ru.mipt.bit.platformer.util.GdxGameUtils.getSingleLayer;

public class GameDesktopLauncher implements ApplicationListener, Observer {

    public static final float MOVEMENT_SPEED = 0.4f;

    private Batch batch;

    private TiledMap level;
    private MapRenderer levelRenderer;
    private TiledMapTileLayer groundLayer;
    private MapGenerationStrategy mapStrategy;
    private ToggleHealthBarsCommand toggleHealthBarsCommand;
    
    private MapHolder mapHolder;

    private CellController cellController;

    private TileMovement tileMovement;

    private TankAIController tankAIController;

    @Override
    public void create() {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(GameConfig.class);

        this.batch = context.getBean(Batch.class);
        this.mapHolder = context.getBean(MapHolder.class);
        this.cellController = context.getBean(CellController.class);
        this.tileMovement = context.getBean(TileMovement.class);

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
        cellController.registerMapObjects();
        cellController.setFieldSize(10, 8);

        mapHolder.addObserver(this);

        toggleHealthBarsCommand = new ToggleHealthBarsCommand(
                mapHolder.getHealthBarControllers()
        );

        tankAIController = new TankAIController(groundLayer, mapHolder, cellController);

        for (Tree tree : mapHolder.getObstacles()) {
            tree.moveAtTileCenter(groundLayer);
        }
    }

    public void setMapGenerationStrategy(String filename) {
        if (filename != null && !filename.isEmpty()) {
            this.mapStrategy = new FileMapGenerationStrategy(filename);
        } else {
            this.mapStrategy = new RandomMapGenerationStrategy(10, 8);
        }
    }

    private void generateMap() throws IOException {
        mapStrategy.generate(mapHolder, groundLayer, cellController, tileMovement);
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

        if (Gdx.input.isKeyJustPressed(Input.Keys.SPACE)) {
            new ShootCommand(
                mapHolder.getPlayerTank(), 
                groundLayer, 
                mapHolder, 
                cellController
            ).execute();
        }

        if (Gdx.input.isKeyJustPressed(Input.Keys.L)) {
            toggleHealthBarsCommand.execute();
        }

        tankAIController.calculateMoveAI();

        float deltaTime = Gdx.graphics.getDeltaTime();
        if (mapHolder.getPlayerTank() != null) {
            mapHolder.getPlayerTank().move(deltaTime);
        }
        
        for (Tank tank : mapHolder.getTanks()) {
            tank.move(deltaTime);
        }

        for (Bullet bullet : new java.util.ArrayList<>(mapHolder.getBullets())) {
            bullet.live(deltaTime);
            
            checkBulletCollisions(bullet);
            
            if (bullet.isDestroyed()) {
                mapHolder.removeBullet(bullet);
                bullet.dispose();
            }
        }

        drawLevel();
    }

    private void drawLevel() {
        levelRenderer.render();
        batch.begin();

        if (mapHolder.getPlayerTank() != null) {
            mapHolder.getPlayerTank().draw(batch);
        }
        mapHolder.getTanks().forEach(tank -> tank.draw(batch));
        mapHolder.getHealthBarControllers().forEach(healthBar -> healthBar.draw(batch));
        mapHolder.getObstacles().forEach(tree -> tree.draw(batch));
        mapHolder.getBullets().forEach(bullet -> bullet.draw(batch));
        batch.end();
    }

    private void checkBulletCollisions(Bullet bullet) {
        if (bullet.isDestroyed()) {
            return;
        }

        GridPoint2 bulletPos = bullet.getCoordinates();
        GridPoint2 bulletDest = bullet.getDestinationCoordinates();
        
        if (mapHolder.getPlayerTank() != null && 
            !bullet.getShooter().equals(mapHolder.getPlayerTank())) {
            GridPoint2 playerPos = mapHolder.getPlayerTank().getCoordinates();
            if (playerPos.equals(bulletPos) || playerPos.equals(bulletDest)) {
                bullet.destroy();
                boolean isAlive = mapHolder.getPlayerTank().takeDamage(bullet.getDamage());
                if (!isAlive) {
                    mapHolder.removeTank(mapHolder.getPlayerTank(), cellController);
                }
                return;
            }
        }

        for (Tank tank : new java.util.ArrayList<>(mapHolder.getTanks())) {
            if (!bullet.getShooter().equals(tank)) {
                GridPoint2 tankPos = tank.getCoordinates();
                if (tankPos.equals(bulletPos) || tankPos.equals(bulletDest)) {
                    bullet.destroy();
                    boolean isAlive = tank.takeDamage(bullet.getDamage());
                    if (!isAlive) {
                        mapHolder.removeTank(tank, cellController);
                    }
                    return;
                }
            }
        }

        for (Tree obstacle : mapHolder.getObstacles()) {
            GridPoint2 obstaclePos = obstacle.getCoordinates();
            if (obstaclePos.equals(bulletPos) || obstaclePos.equals(bulletDest)) {
                bullet.destroy();
                return;
            }
        }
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

    @Override
    public void onObjectAdded(GameObject object) {
        if (object instanceof Bullet) {
            Bullet bullet = (Bullet) object;
            if (!bullet.getCoordinates().equals(bullet.getShooter().getCoordinates())) {
                cellController.registerOccupiedCell(bullet.getCoordinates());
            }
        } else if (object instanceof ru.mipt.bit.platformer.objects.Tree) {
            cellController.registerOccupiedCell(object.getCoordinates());
        }
    }

    @Override
    public void onObjectRemoved(GameObject object) {
    }
}

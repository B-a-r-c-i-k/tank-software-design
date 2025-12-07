package ru.mipt.bit.platformer.mapgenerators;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.badlogic.gdx.math.GridPoint2;
import ru.mipt.bit.platformer.MapHolder;
import ru.mipt.bit.platformer.controller.CellController;
import ru.mipt.bit.platformer.interfaces.MapGenerationStrategy;
import ru.mipt.bit.platformer.objects.Tank;
import ru.mipt.bit.platformer.objects.Tree;
import ru.mipt.bit.platformer.util.TileMovement;

import java.util.Random;

public class RandomMapGenerationStrategy implements MapGenerationStrategy {
    private final int width;
    private final int height;
    private final Random rand;

    public RandomMapGenerationStrategy(int width, int height) {
        this.width = width;
        this.height = height;
        this.rand = new Random();
    }

    public void generate(MapHolder mapHolder, TiledMapTileLayer groundLayer, CellController cellController, TileMovement tileMovement) {
        generateObstacles(mapHolder, cellController);
        generateTanks(mapHolder, groundLayer, cellController, tileMovement);
    }

    private void generateObstacles(MapHolder mapHolder, CellController cellController) {
        int numTrees = rand.nextInt(12);

        for (int i = 0; i < numTrees; i++) {
            GridPoint2 treePosition = mapHolder.findFreePosition(width, height, cellController);
            mapHolder.addObstacle(
                    new Tree(
                            new Texture("images/greenTree.png"),
                            treePosition
                    )
            );
        }
    }

    private void generateTanks(MapHolder mapHolder, TiledMapTileLayer groundLayer, CellController cellController, TileMovement tileMovement) {
        GridPoint2 playerTankPosition = mapHolder.findFreePosition(width, height, cellController);
        mapHolder.setPlayerTank(
                new Tank(
                        new Texture("images/tank_blue.png"),
                        playerTankPosition,
                        tileMovement,
                        cellController
                )
        );

        int numTanks = rand.nextInt(5);

        for (int i = 0; i < numTanks; i++) {
            GridPoint2 tankPosition = mapHolder.findFreePosition(width,  height, cellController);
            mapHolder.addTank(
                    new Tank(
                            new Texture("images/tank_blue.png"),
                            tankPosition,
                            tileMovement,
                            cellController
                    )
            );
        }
    }
}

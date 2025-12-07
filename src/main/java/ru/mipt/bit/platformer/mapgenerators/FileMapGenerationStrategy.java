package ru.mipt.bit.platformer.mapgenerators;


import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.badlogic.gdx.math.GridPoint2;
import ru.mipt.bit.platformer.GameDesktopLauncher;
import ru.mipt.bit.platformer.MapHolder;
import ru.mipt.bit.platformer.controller.CellController;
import ru.mipt.bit.platformer.interfaces.MapGenerationStrategy;
import ru.mipt.bit.platformer.objects.Tank;
import ru.mipt.bit.platformer.objects.Tree;
import ru.mipt.bit.platformer.util.TileMovement;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

public class FileMapGenerationStrategy implements MapGenerationStrategy {
    private final String filename;

    public FileMapGenerationStrategy(String filename) {
        this.filename = filename;
    }

    @Override
    public void generate(MapHolder mapHolder, TiledMapTileLayer groundLayer, CellController cellController, TileMovement tileMovement) throws IOException {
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
                        mapHolder.setPlayerTank(
                                new Tank(
                                        new Texture("images/tank_blue.png"),
                                        new GridPoint2(colIndex, rowIndex),
                                        tileMovement,
                                        cellController
                                )
                        );
                        break;
                    case 'E':
                        mapHolder.addTank(
                                new Tank(
                                        new Texture("images/tank_blue.png"),
                                        new GridPoint2(colIndex, rowIndex),
                                        tileMovement,
                                        cellController
                                )
                        );
                }
            }
            rowIndex++;
        }
        reader.close();
    }
}

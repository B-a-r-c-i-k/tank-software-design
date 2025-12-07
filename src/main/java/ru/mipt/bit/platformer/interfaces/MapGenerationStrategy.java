package ru.mipt.bit.platformer.interfaces;

import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import ru.mipt.bit.platformer.MapHolder;
import ru.mipt.bit.platformer.controller.CellController;
import ru.mipt.bit.platformer.util.TileMovement;

import java.io.IOException;

public interface MapGenerationStrategy {
    void generate(MapHolder mapHolder, TiledMapTileLayer groundLayer, CellController cellController, TileMovement tileMovement) throws IOException;
}

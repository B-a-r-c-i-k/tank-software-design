package ru.mipt.bit.platformer.interfaces;

import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import ru.mipt.bit.platformer.MapHolder;

import java.io.IOException;

public interface MapGenerationStrategy {
    void generate(MapHolder mapHolder, TiledMapTileLayer groundLayer) throws IOException;
}

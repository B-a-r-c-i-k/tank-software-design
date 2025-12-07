package ru.mipt.bit.platformer.config;

import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.badlogic.gdx.maps.tiled.TmxMapLoader;
import com.badlogic.gdx.math.Interpolation;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import ru.mipt.bit.platformer.MapHolder;
import ru.mipt.bit.platformer.controller.CellController;
import ru.mipt.bit.platformer.util.GdxGameUtils;
import ru.mipt.bit.platformer.util.TileMovement;

@Configuration
public class GameConfig {

    @Bean
    public MapHolder mapHolder() {
        return new MapHolder();
    }

    @Bean
    public CellController cellController(MapHolder mapHolder) {
        return new CellController(mapHolder);
    }

    @Bean
    public Batch batch() {
        return new SpriteBatch();
    }

    @Bean
    public TiledMap tiledMap() {
        return new TmxMapLoader().load("level.tmx");
    }

    @Bean
    public TiledMapTileLayer groundLayer(TiledMap tiledMap) {
        return GdxGameUtils.getSingleLayer(tiledMap);
    }

    @Bean
    public TileMovement tileMovement(TiledMapTileLayer groundLayer) {
        return new TileMovement(groundLayer, Interpolation.smooth);
    }
}


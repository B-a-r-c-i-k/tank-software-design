package ru.mipt.bit.platformer.command;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import ru.mipt.bit.platformer.MapHolder;
import ru.mipt.bit.platformer.controller.CellController;
import ru.mipt.bit.platformer.interfaces.Command;
import ru.mipt.bit.platformer.objects.Bullet;
import ru.mipt.bit.platformer.objects.Tank;

public class ShootCommand implements Command {
    private Tank tank;
    private TiledMapTileLayer groundLayer;
    private MapHolder mapHolder;
    private CellController cellController;

    public ShootCommand(Tank tank, TiledMapTileLayer groundLayer, MapHolder mapHolder, CellController cellController) {
        this.tank = tank;
        this.groundLayer = groundLayer;
        this.mapHolder = mapHolder;
        this.cellController = cellController;
    }

    @Override
    public void execute() {
        Bullet bullet = tank.shoot(new Texture("images/bullet.png"), groundLayer);
        if (bullet != null) {
            mapHolder.addBullet(bullet);
            if (!bullet.getCoordinates().equals(tank.getCoordinates())) {
                cellController.registerOccupiedCell(bullet.getCoordinates());
            }
        }
    }
}


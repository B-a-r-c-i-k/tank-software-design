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

    public ShootCommand(Tank tank, TiledMapTileLayer groundLayer) {
        this.tank = tank;
        this.groundLayer = groundLayer;
    }

    @Override
    public void execute() {
        Bullet bullet = tank.shoot(new Texture("images/bullet.png"), groundLayer);
        if (bullet != null) {
            MapHolder.getInstance().addBullet(bullet);
            if (!bullet.getCoordinates().equals(tank.getCoordinates())) {
                CellController.getInstance().registerOccupiedCell(bullet.getCoordinates());
            }
        }
    }
}


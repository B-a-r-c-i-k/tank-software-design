package ru.mipt.bit.platformer.controller;

import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import ru.mipt.bit.platformer.MapHolder;
import ru.mipt.bit.platformer.command.MoveCommand;
import ru.mipt.bit.platformer.command.ShootCommand;
import ru.mipt.bit.platformer.keys.Direction;
import ru.mipt.bit.platformer.objects.Tank;

import java.util.Random;

public class TankAIController {
    private Random rand = new Random();
    private static final double SHOOT_PROBABILITY = 0.35;
    private TiledMapTileLayer groundLayer;
    private MapHolder mapHolder;
    private CellController cellController;

    public TankAIController(TiledMapTileLayer groundLayer, MapHolder mapHolder, CellController cellController) {
        this.groundLayer = groundLayer;
        this.mapHolder = mapHolder;
        this.cellController = cellController;
    }

    public void calculateMoveAI() {
        for (Tank tank : mapHolder.getTanks()) {
            if (!tank.isMoving()) {
                if (rand.nextDouble() < SHOOT_PROBABILITY) {
                    ShootCommand shootCommand = new ShootCommand(tank, groundLayer, mapHolder, cellController);
                    shootCommand.execute();
                } else {
                    Direction randomDirection = getRandomDirection();
                    MoveCommand command = new MoveCommand(tank, randomDirection);
                    command.execute();
                }
            }
        }
    }

    private Direction getRandomDirection() {
        Direction[] directions = Direction.values();
        return directions[rand.nextInt(directions.length)];
    }
}

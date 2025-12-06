package ru.mipt.bit.platformer.controller;

import com.badlogic.gdx.graphics.Texture;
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

    public TankAIController(TiledMapTileLayer groundLayer) {
        this.groundLayer = groundLayer;
    }

    public void calculateMoveAI() {
        for (Tank tank : MapHolder.instance.getTanks()) {
            if (!tank.isMoving()) {
                if (rand.nextDouble() < SHOOT_PROBABILITY) {
                    ShootCommand shootCommand = new ShootCommand(tank, groundLayer);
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

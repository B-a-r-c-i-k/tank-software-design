package ru.mipt.bit.platformer.controller;

import ru.mipt.bit.platformer.MapHolder;
import ru.mipt.bit.platformer.command.MoveCommand;
import ru.mipt.bit.platformer.keys.Direction;
import ru.mipt.bit.platformer.objects.Tank;

import java.util.Random;

public class TankAIController {
    private Random rand = new Random();

    public void calculateMoveAI() {
        for (Tank tank : MapHolder.instance.getTanks()) {
            if (!tank.isMoving()) {
                Direction randomDirection = getRandomDirection();
                MoveCommand command = new MoveCommand(tank, randomDirection);

                command.execute();
            }
        }
    }

    private Direction getRandomDirection() {
        Direction[] directions = Direction.values();
        return directions[rand.nextInt(directions.length)];
    }
}

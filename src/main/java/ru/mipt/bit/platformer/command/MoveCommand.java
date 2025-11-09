package ru.mipt.bit.platformer.command;

import ru.mipt.bit.platformer.interfaces.Command;
import ru.mipt.bit.platformer.keys.Direction;
import ru.mipt.bit.platformer.objects.Tank;

public class MoveCommand implements Command {
    private Tank tank;
    private Direction direction;

    public MoveCommand(Tank tank, Direction direction) {
        this.tank = tank;
        this.direction = direction;
    }

    @Override
    public void execute() {
        tank.calculateNextMove(direction);
    }
}
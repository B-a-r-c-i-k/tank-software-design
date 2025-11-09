package ru.mipt.bit.platformer.command;

import ru.mipt.bit.platformer.controller.HealthBarController;
import ru.mipt.bit.platformer.interfaces.Command;

import java.util.List;

public class ToggleHealthBarsCommand implements Command {
    private List<HealthBarController> healthBarControllers;

    public ToggleHealthBarsCommand(List<HealthBarController> healthBarControllers) {
        this.healthBarControllers = healthBarControllers;
    }

    @Override
    public void execute() {
        for (HealthBarController decorator : healthBarControllers) {
            decorator.setShowHealthBar(!decorator.isShowHealthBar());
        }
    }
}

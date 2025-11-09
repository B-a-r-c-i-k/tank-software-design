package ru.mipt.bit.platformer;

import com.badlogic.gdx.math.GridPoint2;
import ru.mipt.bit.platformer.controller.CellController;
import ru.mipt.bit.platformer.controller.HealthBarController;
import ru.mipt.bit.platformer.interfaces.GameObject;
import ru.mipt.bit.platformer.objects.Tank;
import ru.mipt.bit.platformer.objects.Tree;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class MapHolder {
    private List<Tree> obstacles = new ArrayList<>();
    private List<Tank> tanks = new ArrayList<>();
    private Tank playerTank;
    private List<HealthBarController> healthBarControllers = new ArrayList<>();
    public static MapHolder instance = new MapHolder();

    private MapHolder() {}

    public static MapHolder getInstance() {
        return instance;
    }

    public void addObstacle(Tree obstacle) {
        obstacles.add(obstacle);
    }

    public void setObstacles(List<Tree> obstacles) {
        this.obstacles = obstacles;
    }

    public List<Tree> getObstacles() {
        return obstacles;
    }

    public void setPlayerTank(Tank playerTank) {
        this.playerTank = playerTank;
        healthBarControllers.add(new HealthBarController(playerTank));
    }

    public Tank getPlayerTank() {
        return playerTank;
    }

    public void addTank(Tank tank) {
        tanks.add(tank);
        healthBarControllers.add(new HealthBarController(tank));
    }

    public List<Tank> getTanks() {
        return tanks;
    }

    public List<HealthBarController> getHealthBarControllers() {
        return healthBarControllers;
    }

    public List<GameObject> getAllGameObjects() {
        List<GameObject> objects = new ArrayList<>();
        objects.addAll(obstacles);
        objects.addAll(tanks);
        if (playerTank != null) {
            objects.add(playerTank);
        }
        return objects;
    }

    public void disposeObjects() {
        obstacles.forEach(Tree::dispose);
        healthBarControllers.forEach(HealthBarController::dispose);
//        tanks.forEach(Tank::dispose);
        playerTank.dispose();
    }

    public GridPoint2 findFreePosition(int width, int height) {
        Random rand = new Random();
        while (true) {
            GridPoint2 coordinates = new GridPoint2(rand.nextInt(width), rand.nextInt(height));

            if (CellController.getInstance().isFreePosition(coordinates)) {
                return coordinates;
            }
        }
    }
}
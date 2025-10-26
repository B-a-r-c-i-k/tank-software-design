package ru.mipt.bit.platformer;

import ru.mipt.bit.platformer.objects.Tank;
import ru.mipt.bit.platformer.objects.Tree;

import java.util.ArrayList;
import java.util.List;

public class MapHolder {
    private List<Tree> obstacles = new ArrayList<>();
    private Tank tank;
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

    public void setTank(Tank tank) {
        this.tank = tank;
    }

    public Tank getTank() {
        return tank;
    }

    public void disposeObjects() {
        obstacles.forEach(Tree::dispose);
        tank.dispose();
    }
}
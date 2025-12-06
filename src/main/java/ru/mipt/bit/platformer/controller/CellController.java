package ru.mipt.bit.platformer.controller;

import com.badlogic.gdx.math.GridPoint2;
import ru.mipt.bit.platformer.MapHolder;
import ru.mipt.bit.platformer.interfaces.GameObject;

import java.util.HashSet;
import java.util.Set;

public class CellController {
    private static CellController instance = new CellController();
    private Set<GridPoint2> occupiedCells = new HashSet<>();
    private Set<GridPoint2> reservedCells = new HashSet<>();
    private int width;
    private int height;

    private CellController() {}

    public static CellController getInstance() {
        return instance;
    }

    public void registerMapObjects() {
        for (GameObject object : MapHolder.getInstance().getAllGameObjects()) {
            registerOccupiedCell(object.getCoordinates());
        }
    }

    public void setFieldSize(int width, int height) {
        this.width = width;
        this.height = height;
    }

    public void registerOccupiedCell(GridPoint2 position) {
        occupiedCells.add(position);
    }

    public boolean canMoveTo(GridPoint2 targetCell) {
        return !occupiedCells.contains(targetCell) && !reservedCells.contains(targetCell) && isInsideField(targetCell) && !hasStaticObstacle(targetCell);
    }

    // Метод для проверки, есть ли статический препятствие (дерево) на данной клетке,
    //  потому что пуля может удалить резервацию на этой клетке
    private boolean hasStaticObstacle(GridPoint2 targetCell) {
        return MapHolder.getInstance().getObstacles().stream().anyMatch(obstacle -> obstacle.getCoordinates().equals(targetCell));
    }

    public boolean isFreePosition(GridPoint2 targetCell) {
        return !occupiedCells.contains(targetCell);
    }

    public boolean isInsideField(GridPoint2 targetCell) {
        return targetCell.x >= 0 && targetCell.y >= 0 && targetCell.x < width && targetCell.y < height;
    }

    public void reserveMovement(GridPoint2 oldPosition, GridPoint2 newPosition) {
        reservedCells.add(oldPosition);
        reservedCells.add(newPosition);
    }

    public void completeMovement(GridPoint2 oldPosition, GridPoint2 newPosition) {
        occupiedCells.remove(oldPosition);
        occupiedCells.add(newPosition);

        reservedCells.remove(oldPosition);
        reservedCells.remove(newPosition);
    }

    public void unregisterOccupiedCell(GridPoint2 position) {
        occupiedCells.remove(position);
        reservedCells.remove(position);
    }
}
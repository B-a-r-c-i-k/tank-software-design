package ru.mipt.bit.platformer.controller;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.GridPoint2;
import com.badlogic.gdx.math.Rectangle;
import ru.mipt.bit.platformer.interfaces.Drawable;
import ru.mipt.bit.platformer.objects.Tank;

public class HealthBarController implements Drawable {
    private Tank tank;
    private boolean showHealthBar;
    private ShapeRenderer shapeRenderer;

    public HealthBarController(Tank tank) {
        this.tank = tank;
        this.showHealthBar = false;
        this.shapeRenderer = new ShapeRenderer();
    }

    public void setShowHealthBar(boolean showHealthBar) {
        this.showHealthBar = showHealthBar;
    }

    public boolean isShowHealthBar() {
        return showHealthBar;
    }

    @Override
    public void draw(Batch batch) {
        tank.draw(batch);

        if (showHealthBar) {
            drawHealthBar(batch);
        }
    }

    private void drawHealthBar(Batch batch) {
        batch.end();

        shapeRenderer.setProjectionMatrix(batch.getProjectionMatrix());
        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);

        Rectangle tankRect = tank.getRectangle();
        float barWidth = tankRect.width;
        float barHeight = 5f;
        float barX = tankRect.x;
        float barY = tankRect.y + tankRect.height + 2f;
        float healthRatio = (float) tank.getHealth() / 100f;
        float healthWidth = barWidth * healthRatio;

        if (healthRatio > 0.6f) {
            shapeRenderer.setColor(Color.GREEN);
        } else if (healthRatio > 0.3f) {
            shapeRenderer.setColor(Color.YELLOW);
        } else {
            shapeRenderer.setColor(Color.RED);
        }
        shapeRenderer.rect(barX, barY, barWidth, barHeight);

        shapeRenderer.setColor(Color.BLACK);
        shapeRenderer.end();
        shapeRenderer.begin(ShapeRenderer.ShapeType.Line);
        shapeRenderer.rect(barX, barY, healthWidth, barHeight);

        shapeRenderer.end();
        batch.begin();
    }

    public Tank getTank() {
        return tank;
    }

    @Override
    public void setCoordinates(GridPoint2 coordinates) {
        tank.setCoordinates(coordinates);
    }

    @Override
    public GridPoint2 getCoordinates() {
        return tank.getCoordinates();
    }

    @Override
    public Rectangle getRectangle() {
        return tank.getRectangle();
    }

    @Override
    public TextureRegion getGraphics() {
        return tank.getGraphics();
    }

    @Override
    public void dispose() {
        tank.dispose();
        shapeRenderer.dispose();
    }
}
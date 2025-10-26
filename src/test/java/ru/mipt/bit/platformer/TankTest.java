//package ru.mipt.bit.platformer;
//
//import com.badlogic.gdx.graphics.Texture;
//import com.badlogic.gdx.math.GridPoint2;
//import org.junit.jupiter.api.Test;
//import ru.mipt.bit.platformer.objects.Tank;
//import ru.mipt.bit.platformer.objects.Tree;
//import ru.mipt.bit.platformer.util.TileMovement;
//
//import static org.junit.jupiter.api.Assertions.assertEquals;
//import static org.mockito.Mockito.mock;
//
//public class TankTest {
//    @Test
//    public void moveTest() {
//        Tank tank = new Tank(mock(Texture.class), new GridPoint2(0, 0), mock(TileMovement.class), mock(Tree.class));
//        tank.setMovementProgress(1f);
//        tank.setDestinationCoordinates(new GridPoint2(1, 1));
//        tank.move(0);
//        assertEquals(tank.getCoordinates(), new GridPoint2(1,1));
//
//    }
//}

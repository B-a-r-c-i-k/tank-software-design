//package ru.mipt.bit.platformer;
//
//import com.badlogic.gdx.Gdx;
//import com.badlogic.gdx.Input;
//import com.badlogic.gdx.graphics.Texture;
//import com.badlogic.gdx.math.GridPoint2;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import ru.mipt.bit.platformer.interfaces.Key;
//import ru.mipt.bit.platformer.interfaces.Movable;
//import ru.mipt.bit.platformer.interfaces.Object;
//import ru.mipt.bit.platformer.keys.*;
//import ru.mipt.bit.platformer.objects.Tank;
//import ru.mipt.bit.platformer.objects.Tree;
//import ru.mipt.bit.platformer.util.TileMovement;
//
//import static com.badlogic.gdx.Input.Keys.*;
//import static org.junit.jupiter.api.Assertions.assertEquals;
//import static org.junit.jupiter.api.Assertions.assertTrue;
//import static org.mockito.Mockito.when;
//import static org.mockito.Mockito.mock;
//
//class KeyTest {
//    int []arrows = {W, D, S, A};
//    Movable object = new Tank(mock(Texture.class), mock(GridPoint2.class), mock(TileMovement.class), mock(Tree.class));
//    Key []keys = {
//            new UpKey(Direction.UpKey, object),
//            new RightKey(Direction.RightKey, object),
//            new DownKey(Direction.DownKey, object),
//            new LeftKey(Direction.LeftKey, object),
//    };
//
//    @Test
//    void testIsPressedWhenArrowPressed() {
//        Input input = mock(Input.class);
//        Gdx.input = input;
//        for (int i = 0; i < 4; ++i) {
//            when(input.isKeyPressed(arrows[i])).thenReturn(true);
//            assertTrue(keys[i].isPressed());
//        }
//    }
//
//    @Test
//    void testIsPressedWhenButtonPressed() {
//        int []arrows = {W, D, S, A};
//        Movable object = mock(Movable.class);
//        Key []keys = {
//                new UpKey(Direction.UpKey, object),
//                new RightKey(Direction.RightKey, object),
//                new DownKey(Direction.DownKey, object),
//                new LeftKey(Direction.LeftKey, object),
//        };
//        Input input = mock(Input.class);
//        Gdx.input = input;
//        for (int i = 0; i < 4; ++i) {
//            when(input.isKeyPressed(arrows[i])).thenReturn(true);
//            assertTrue(keys[i].isPressed());
//        }
//    }
//
////    @Test
////    void testProcess() {
////        Direction []directions = {Direction.UpKey, Direction.RightKey,
////                Direction.DownKey, Direction.LeftKey};
////        Key []keys = {
////                new UpKey(Direction.UpKey, object),
////                new RightKey(Direction.RightKey, object),
////                new DownKey(Direction.DownKey, object),
////                new LeftKey(Direction.LeftKey, object),
////        };
////        Input input = mock(Input.class);
////        Gdx.input = input;
////        for (int i = 0; i < 4; ++i) {
////            when(input.isKeyPressed(arrows[i])).thenReturn(true);
////        }
////        for (int i = 0; i < 4; ++i) {
////            Key []sliceKeys = new Key[i + 1];
////            System.arraycopy(keys, 0, sliceKeys, 0, i + 1);
////            KeyHandler.handle(sliceKeys);
////            assertEquals(object.getMovementProgress(), 1);
////            assertEquals(directions[i].getRotation(), object.getRotation());
////            assertEquals(0, object.getMovementProgress());
////        }
////    }
//}
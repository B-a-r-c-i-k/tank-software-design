package ru.mipt.bit.platformer.keys;

import ru.mipt.bit.platformer.interfaces.Key;

public class KeyHandler {
    public static void handle(Key...keys) {
        for (Key key : keys) {
            if (key.isPressed()) {
                key.process();
            }
        }
    }
}

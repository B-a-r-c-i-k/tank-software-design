package ru.mipt.bit.platformer.interfaces;

public interface Observer {
    void onObjectAdded(GameObject object);

    void onObjectRemoved(GameObject object);
}


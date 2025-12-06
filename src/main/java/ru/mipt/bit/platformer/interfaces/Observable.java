package ru.mipt.bit.platformer.interfaces;


public interface Observable {
    void addObserver(Observer observer);

    void removeObserver(Observer observer);

    void notifyObjectAdded(GameObject object);
    
    void notifyObjectRemoved(GameObject object);
}


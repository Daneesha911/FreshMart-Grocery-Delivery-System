package lk.freshmart.patterns.observer;

import java.util.ArrayList;
import java.util.List;

public class K2703185OrderNotificationManager {

    private List<K2703185OrderObserver> observers;

    public K2703185OrderNotificationManager() {
        observers = new ArrayList<>();
    }

    // Register an observer
    public void addObserver(K2703185OrderObserver observer) {
        observers.add(observer);
    }

    // Remove an observer
    public void removeObserver(K2703185OrderObserver observer) {
        observers.remove(observer);
    }

    // Notify all registered observers
    public void notifyObservers(int orderId, String newStatus) {

        for (K2703185OrderObserver observer : observers) {
            observer.update(orderId, newStatus);
        }
    }
}

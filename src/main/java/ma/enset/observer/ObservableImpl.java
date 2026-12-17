package ma.enset.observer;

import java.util.ArrayList;
import java.util.List;

public class ObservableImpl implements Observable {

    private final List<Observer> observers = new ArrayList<>();
    private int state;

    @Override
    public void subscribe(Observer observer) {
        if (observer == null) {
            throw new IllegalArgumentException("Observateur nul interdit");
        }
        if (!observers.contains(observer)) {
            observers.add(observer);
        }
    }

    @Override
    public void unsubscribe(Observer observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers() {
        // Copie defensive : un observateur peut se desabonner pendant la notification.
        for (Observer observer : new ArrayList<>(observers)) {
            observer.update(this);
        }
    }

    public void setState(int state) {
        this.state = state;
        notifyObservers();
    }

    public int getState() {
        return state;
    }

    public int nombreObservateurs() {
        return observers.size();
    }
}

package ma.enset.observer;

/**
 * Sujet observable (patron Observer, variante "pull").
 */
public interface Observable {
    void subscribe(Observer observer);

    void unsubscribe(Observer observer);

    void notifyObservers();
}

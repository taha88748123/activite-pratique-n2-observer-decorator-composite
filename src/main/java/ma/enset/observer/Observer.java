package ma.enset.observer;

/**
 * Observateur : recoit une reference vers le sujet notificateur et recupere
 * l'etat dont il a besoin (variante pull). Interface fonctionnelle -> lambdas.
 */
@FunctionalInterface
public interface Observer {
    void update(Observable observable);
}

package ma.enset.observer;

import java.util.ArrayList;
import java.util.List;

/**
 * Observateur qui conserve un historique des etats recus (taille bornee)
 * et affiche la moyenne.
 */
public class ObserverImpl2 implements Observer {

    private static final int TAILLE_MAX = 100;
    private final List<Integer> history = new ArrayList<>();

    @Override
    public void update(Observable o) {
        if (o instanceof ObservableImpl observable && history.size() < TAILLE_MAX) {
            history.add(observable.getState());
            double sum = history.stream().mapToInt(Integer::intValue).sum();
            System.out.println("+++++++++++++++++++++++++++++++++++++");
            System.out.println("Observer 2. Moyenne = " + (sum / history.size()));
            System.out.println("Observer 2. Historique = " + history);
            System.out.println("+++++++++++++++++++++++++++++++++++++");
        }
    }

    public List<Integer> getHistory() {
        return List.copyOf(history);
    }
}

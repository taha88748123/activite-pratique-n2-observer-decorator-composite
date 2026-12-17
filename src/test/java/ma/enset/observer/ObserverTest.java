package ma.enset.observer;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ObserverTest {

    private PrintStream originalOut;
    private ByteArrayOutputStream capture;

    @BeforeEach
    void captureConsole() {
        originalOut = System.out;
        capture = new ByteArrayOutputStream();
        System.setOut(new PrintStream(capture, true, StandardCharsets.UTF_8));
    }

    @AfterEach
    void restoreConsole() {
        System.setOut(originalOut);
    }

    private String sortie() {
        return capture.toString(StandardCharsets.UTF_8);
    }

    @Test
    void notifieTousLesObservateursAbonnes() {
        ObservableImpl observable = new ObservableImpl();
        List<Integer> recus = new ArrayList<>();
        Observer lambda = o -> recus.add(((ObservableImpl) o).getState());

        observable.subscribe(new ObserverImpl1());
        observable.subscribe(lambda);
        observable.setState(50);

        assertEquals(List.of(50), recus);
        assertTrue(sortie().contains("Observer 1 : 50"));
    }

    @Test
    void desabonnementEtVariantePull() {
        ObservableImpl observable = new ObservableImpl();
        List<Integer> recus = new ArrayList<>();
        Observer lambda = o -> recus.add(((ObservableImpl) o).getState());

        observable.subscribe(lambda);
        observable.setState(10);
        observable.unsubscribe(lambda);
        observable.setState(20);

        assertEquals(List.of(10), recus);
        assertEquals(0, observable.nombreObservateurs());
    }

    @Test
    void observeur2ConserveHistoriqueEtCalculeMoyenne() {
        ObservableImpl observable = new ObservableImpl();
        ObserverImpl2 observer2 = new ObserverImpl2();
        observable.subscribe(observer2);

        observable.setState(10);
        observable.setState(20);
        observable.setState(30);

        assertEquals(List.of(10, 20, 30), observer2.getHistory());
        assertTrue(sortie().contains("Moyenne = 20"));
    }

    @Test
    void abonnementNullRefuseEtPasDeDoublon() {
        ObservableImpl observable = new ObservableImpl();
        assertThrows(IllegalArgumentException.class, () -> observable.subscribe(null));

        Observer observer = o -> { };
        observable.subscribe(observer);
        observable.subscribe(observer);
        assertEquals(1, observable.nombreObservateurs());
    }

    @Test
    void unObservateurPeutSeDesabonnerPendantLaNotification() {
        ObservableImpl observable = new ObservableImpl();
        List<String> appels = new ArrayList<>();
        Observer[] holder = new Observer[1];
        holder[0] = o -> {
            appels.add("A");
            observable.unsubscribe(holder[0]);
        };
        observable.subscribe(holder[0]);
        observable.subscribe(o -> appels.add("B"));

        observable.setState(1);
        observable.setState(2);

        assertEquals(List.of("A", "B", "B"), appels);
        assertFalse(appels.isEmpty());
    }
}

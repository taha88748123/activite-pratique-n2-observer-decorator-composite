package ma.enset.observer;

public class ObserverImpl1 implements Observer {
    @Override
    public void update(Observable o) {
        if (o instanceof ObservableImpl observable) {
            System.out.println("+++++++++++++++++++++++++++++++++++++");
            System.out.println("Observer 1 : " + observable.getState());
            System.out.println("+++++++++++++++++++++++++++++++++++++");
        }
    }
}

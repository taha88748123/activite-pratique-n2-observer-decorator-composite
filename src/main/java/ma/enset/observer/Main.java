package ma.enset.observer;

public class Main {

    public static void main(String[] args) {
        ObservableImpl observable = new ObservableImpl();
        Observer observer1 = new ObserverImpl1();
        Observer observer2 = new ObserverImpl2();

        observable.subscribe(observer1);
        observable.subscribe(observer2);

        // Troisieme observateur sous forme de lambda (interface fonctionnelle)
        observable.subscribe(o -> {
            if (o instanceof ObservableImpl obs) {
                System.out.println("+++++++++++++++++++++++++++++++++++++");
                System.out.println("Observer 3 (lambda) : " + obs.getState() * 3);
                System.out.println("+++++++++++++++++++++++++++++++++++++");
            }
        });

        observable.setState(50);
        observable.setState(100);

        observable.unsubscribe(observer1);
        observable.setState(150);
    }
}

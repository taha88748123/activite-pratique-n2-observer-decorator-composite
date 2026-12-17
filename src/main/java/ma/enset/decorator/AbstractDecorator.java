package ma.enset.decorator;

import ma.enset.decorator.components.Boisson;

/**
 * Decorateur abstrait : herite du composant (conformite de type) et en
 * agrege une instance (delegation). Les decorateurs concrets peuvent ainsi
 * s'empiler recursivement.
 */
public abstract class AbstractDecorator extends Boisson {

    protected Boisson boisson;

    protected AbstractDecorator(Boisson boisson) {
        if (boisson == null) {
            throw new IllegalArgumentException("La boisson ne peut pas etre nulle");
        }
        this.boisson = boisson;
    }
}

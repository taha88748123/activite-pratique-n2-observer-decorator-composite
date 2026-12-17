package ma.enset.decorator.components;

/**
 * Composant abstrait du patron Decorator.
 */
public abstract class Boisson {
    protected String description;

    public String getDescription() {
        return description;
    }

    public abstract double cout();
}

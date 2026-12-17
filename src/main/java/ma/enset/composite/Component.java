package ma.enset.composite;

/**
 * Composant abstrait du patron Composite : declare l'interface commune
 * aux feuilles (File) et aux composites (Folder).
 */
public abstract class Component {

    protected final String name;
    protected int level;

    protected Component(String name) {
        this.name = name;
        this.level = 0;
    }

    public String getName() {
        return name;
    }

    public int getLevel() {
        return level;
    }

    public abstract void print();

    /**
     * Met a jour le niveau d'indentation. Un composite propage le nouveau
     * niveau a tous ses descendants.
     */
    protected void setLevel(int level) {
        this.level = level;
    }

    protected String tabs() {
        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < level; i++) {
            builder.append("\t");
        }
        return builder.toString();
    }
}

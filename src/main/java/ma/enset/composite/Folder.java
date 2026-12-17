package ma.enset.composite;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Composite du patron Composite : contient des enfants de type Component
 * (feuilles ou autres composites) et propage l'operation print().
 */
public class Folder extends Component {

    private final List<Component> children = new ArrayList<>();

    public Folder(String name) {
        super(name);
    }

    @Override
    public void print() {
        System.out.println(tabs() + "Dossier : " + name);
        for (Component child : children) {
            child.print();
        }
    }

    public Component addChild(Component component) {
        if (component == null) {
            throw new IllegalArgumentException("Enfant nul interdit");
        }
        component.setLevel(this.level + 1);
        children.add(component);
        return component;
    }

    @Override
    protected void setLevel(int level) {
        super.setLevel(level);
        for (Component child : children) {
            child.setLevel(level + 1);
        }
    }

    public boolean removeChild(Component component) {
        return children.remove(component);
    }

    public List<Component> getChildren() {
        return Collections.unmodifiableList(children);
    }
}

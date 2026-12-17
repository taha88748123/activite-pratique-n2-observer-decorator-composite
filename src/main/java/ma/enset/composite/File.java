package ma.enset.composite;

/**
 * Feuille du patron Composite : ne contient aucun enfant.
 */
public class File extends Component {

    public File(String name) {
        super(name);
    }

    @Override
    public void print() {
        System.out.println(tabs() + "Fichier : " + name);
    }
}

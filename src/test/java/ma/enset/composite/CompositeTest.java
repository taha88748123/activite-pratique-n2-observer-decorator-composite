package ma.enset.composite;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CompositeTest {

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
    void afficheArborescenceAvecIndentation() {
        Folder root = new Folder("root");
        root.addChild(new File("README.md"));
        Folder src = (Folder) root.addChild(new Folder("src"));
        Folder java = (Folder) src.addChild(new Folder("java"));
        java.addChild(new File("Main.java"));

        root.print();

        String[] lignes = sortie().replace("\r", "").split("\n");
        assertEquals("Dossier : root", lignes[0]);
        assertEquals("\tFichier : README.md", lignes[1]);
        assertEquals("\tDossier : src", lignes[2]);
        assertEquals("\t\tDossier : java", lignes[3]);
        assertEquals("\t\t\tFichier : Main.java", lignes[4]);
    }

    @Test
    void unCompositePeutContenirPlusieursNiveauxEtEtreSupprime() {
        Folder root = new Folder("root");
        Folder a = new Folder("a");
        Folder b = new Folder("b");
        File file = new File("f.txt");
        a.addChild(b);
        b.addChild(file);
        root.addChild(a);

        assertEquals(3, file.getLevel());
        assertTrue(root.removeChild(a));
        assertFalse(root.removeChild(a));
        assertEquals(0, root.getChildren().size());
    }

    @Test
    void leClientTraiteUniformementFeuillesEtComposites() {
        Component fichier = new File("isole.txt");
        Component dossier = new Folder("isole");
        fichier.print();
        dossier.print();
        assertTrue(sortie().contains("Fichier : isole.txt"));
        assertTrue(sortie().contains("Dossier : isole"));
    }

    @Test
    void enfantNullRefuse() {
        Folder folder = new Folder("root");
        assertThrows(IllegalArgumentException.class, () -> folder.addChild(null));
    }
}

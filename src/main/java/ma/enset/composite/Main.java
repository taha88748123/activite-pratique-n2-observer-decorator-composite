package ma.enset.composite;

public class Main {

    public static void main(String[] args) {
        Folder root = new Folder("root");
        root.addChild(new File("README.md"));
        root.addChild(new File("pom.xml"));

        Folder src = (Folder) root.addChild(new Folder("src"));
        src.addChild(new File(".env"));
        src.addChild(new File("document.pdf"));

        Folder java = (Folder) src.addChild(new Folder("java"));
        java.addChild(new File("Main.java"));
        java.addChild(new File("Service.java"));

        // Le client traite de facon uniforme un fichier ou un dossier complet
        root.print();
    }
}

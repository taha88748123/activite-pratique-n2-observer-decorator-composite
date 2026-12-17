# Activité Pratique N°2 – Observer, Decorator & Composite

> Module Design Patterns – ENSET Mohammedia – Implémentation inspirée du TP
> `TP2-DesignPattern-Observer-Decorator-Composite` de charly-zoungrana et des vidéos
> *Pattern Observer* et *Pattern Decorator* du Pr. Mohamed YOUSSFI.

## 1. Observer

Plusieurs objets doivent réagir au changement d'état d'un sujet sans que celui-ci
dépende de leurs classes concrètes.

![Diagramme Observer](docs/diagramme-observer.png)

- `Observable` / `Observer` : abstractions du sujet et de l'observateur (variante *pull*).
- `ObservableImpl` : maintient la liste des observateurs, notifie à chaque `setState`.
- `ObserverImpl1` : affiche l'état ; `ObserverImpl2` : conserve un historique (borné à 100) et affiche la moyenne.
- Un 3ᵉ observateur est créé à la volée avec une **lambda** (`Observer` est `@FunctionalInterface`).
- `unsubscribe` retire un observateur ; la notification itère sur une copie défensive.

Exécution : `java -cp target/classes ma.enset.observer.Main`

## 2. Decorator

Ajouter dynamiquement des responsabilités à un objet sans modifier son code ni créer
une sous-classe par combinaison.

![Diagramme Decorator](docs/diagramme-decorator.png)

- `Boisson` (composant abstrait) : `getDescription()`, `cout()`.
- `Expresso` (12 DH), `Deca` (8 DH), `Sumatra` (6 DH).
- `AbstractDecorator` hérite de `Boisson` **et** agrège une `Boisson` (double relation).
- `ChocolatDecorator` (+1,2 DH), `CaramelDecorator` (+0,8 DH) s'empilent récursivement.

Exemple : `new CaramelDecorator(new ChocolatDecorator(new Sumatra()))`
→ *« Sumatra au chocolat au caramel »* pour `6 + 1,2 + 0,8 = 8,0 DH`.

Exécution : `java -cp target/classes ma.enset.decorator.Main`

## 3. Composite

Manipuler de façon uniforme des objets simples (fichiers) et des groupes (dossiers)
organisés en arbre.

![Diagramme Composite](docs/diagramme-composite.png)

- `Component` : nom, niveau d'indentation, `print()`, `tabs()`.
- `File` : feuille ; `Folder` : composite contenant `List<Component>` et propageant `print()`.
- `addChild` met à jour le niveau de l'enfant et **propage récursivement** le niveau aux
  sous-dossiers déjà constitués (corrige le cas d'un dossier rempli avant d'être attaché).

Exécution : `java -cp target/classes ma.enset.composite.Main`

## 4. Structure

```text
Activite_Pratique_N2_Observer_Decorator_Composite/
├── pom.xml
├── README.md
├── docs/ (3 diagrammes PNG)
└── src
    ├── main/java/ma/enset
    │   ├── observer/   (Observable, ObservableImpl, Observer, ObserverImpl1/2, Main)
    │   ├── decorator/  (AbstractDecorator, ChocolatDecorator, CaramelDecorator, components/*, Main)
    │   └── composite/  (Component, File, Folder, Main)
    └── test/java/ma/enset
        ├── observer/ObserverTest.java
        ├── decorator/DecoratorTest.java
        └── composite/CompositeTest.java
```

## 5. Tests

```bash
mvn test
```

13 tests JUnit 5 couvrent : notification, désabonnement, lambda, historique/moyenne,
désabonnement pendant une notification, calcul des coûts et empilement des décorateurs,
arborescence et indentation des composites, propagation des niveaux, validations.

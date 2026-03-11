# TP Java n<sup>o</sup> 2

## Les principes du concept d'objet - amélioration de la calculette (2)

### Objectif
Mettre en oeuvre les notions d'**encapsulation**, de **communication** entre objets et d'**héritage** par amélioration de la calculette.

## Pré-requis
Cours - les principes du concept d'objet

### Travail demandé

**La calculette syntaxique (2)**  
On se propose de reprendre la calculette du TP précédent en dégageant la notion d'opération et plus particulièrement d'opération mathématique. Nous souhaitons réaliser une classe `Calculator` utilisant une classe `MathematicalOperation` chargée de la gestion des opérations, en particulier de leur analyse. La superclasse `Operation` est, pour sa part, chargée du stockage des opérations, qu'elles soient mathématiques ou non. En utilisant le diagramme de classes suivant, ainsi que de la documentation générée pour les classes `Operation`, `MathematicalOperation` et `Calculator`, réaliser une calculette fonctionnellement identique à celle du TP précédent.

![Diagramme de classes](tp02/classes.png)

### Conditions
- JDK 1.8
- Système d'exploitation Linux, Mac OS X ou Ms-Windows
- L'outil de modélisation/génération de code : [ArgoUML](http://argouml-fr.tigris.org/)

### Critères d'évaluation
- Qualité et organisation des documents rendus (codes sources, fichier LISEZMOI, etc.)
- Autonomie

### Spécification testable
- Entrées attendues : mêmes expressions que TP1.
- Sorties attendues : résultat calculé via `MathematicalOperation`.
- Cas limites : opération nulle/invalide, opérateur non pris en charge.
- Comportement en cas d'erreur : lever/propager une exception métier et afficher un message compréhensible.

### Jeux de tests minimaux obligatoires
- `2+3` -> `5.0`
- `-1.5-2.5` -> `-4.0`
- `abc` -> exception métier
- `2 ? 3` -> exception métier

### Squelette minimal officiel
- Classes minimales fournies : `Operation`, `MathematicalOperation`, `Calculator`, `CalculatorException`, `Main`.

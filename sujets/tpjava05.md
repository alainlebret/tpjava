# TP Java n<sup>o</sup> 5

## Interface graphique avec Swing - amélioration de la calculette (5)

### Objectif
Apprendre à réaliser des interfaces graphiques en Java (version Swing).

## Pré-requis
Cours - interface graphique avec Swing

### Travail demandé

**La calculette syntaxique (5)**  
On se propose de reprendre la calculette du TP précédent. On souhaite que cette dernière bénéficie à présent d'une interface homme-machine graphique mais qui utilise les classes Swing, et dont l'aspect minimal est indiqué sur la figure suivante.

![IHM](tp05/calculette.png)

Utiliser les classes `Calculator`, `Operation` et `MathematicalOperation` sans les modifier afin de profiter des avantages de la programmation objet, puis créer une nouvelle classe nommée `SwingUI` héritant cette fois-ci de `JFrame`, et utilisant la classe `Calculator` comme l'indique le diagramme de classes suivant.

![Diagramme de classes](tp05/classes.png)

Facultatif : améliorer l'ergonomie de l'interface graphique.

### Conditions
- JDK 1.8
- Système d'exploitation Linux, Mac OS X ou Ms-Windows
- L'outil de modélisation/génération de code : [ArgoUML](http://argouml-fr.tigris.org/)

### Critères d'évaluation
- Qualité et organisation des documents rendus (codes sources, fichier LISEZMOI, etc.)
- Autonomie

### Spécification testable
- Entrées attendues : saisie utilisateur via Swing.
- Sorties attendues : affichage du résultat et historique.
- Cas limites : saisie invalide, fermeture fenêtre.
- Comportement en cas d'erreur : message utilisateur, interface toujours réactive.

### Jeux de tests minimaux obligatoires
- `4/2` -> `2.0`
- entrée invalide -> message d'erreur.
- fermeture de la fenêtre -> arrêt propre.

### Squelette minimal officiel
- Classes minimales fournies : `SwingUI` + modèle calculatrice du TP précédent.

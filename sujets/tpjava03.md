# TP Java n<sup>o</sup> 3

## Collectionner un nombre fixe d'objets - amélioration de la Calculette (3)

### Objectif
Apprendre à utiliser les tableaux en Java.

## Pré-requis
Cours - collectionner un nombre fixe d'objets

### Travail demandé

**La calculette syntaxique (3)**  
On se propose de reprendre la calculette du TP précédent. On souhaite que cette dernière conserve en mémoire la liste des cinq dernières opérations effectuées, et que l'affichage des résultats fasse apparaître ces opérations. 
Les objets de type `MathematicalOperation` utilisés par `Calculator` seront stockés dans un tableau tel que les documents fournis le proposent.

![Diagramme de classes](tp03/classes.png)

### Conditions
- JDK 1.8
- Système d'exploitation Linux, Mac OS X ou Ms-Windows
- L'outil de modélisation/génération de code : [ArgoUML](http://argouml-fr.tigris.org/)

### Critères d'évaluation
- Qualité et organisation des documents rendus (codes sources, fichier LISEZMOI, etc.)
- Autonomie

### Spécification testable
- Entrées attendues : suite d'opérations valides.
- Sorties attendues : affichage des `N` dernières opérations (tampon circulaire).
- Cas limites : dépassement de capacité, opération invalide, mémoire initialement vide.
- Comportement en cas d'erreur : conserver l'application active et signaler l'erreur.

### Jeux de tests minimaux obligatoires
- Capacité `5`, puis `6` opérations : seule la plus ancienne est écrasée.
- Vérifier présence de la dernière opération.
- Vérifier absence de la plus ancienne après dépassement.

### Squelette minimal officiel
- Classes minimales fournies : `Calculator(int memorySize)`, `MathematicalOperation` (reprendre `Operation` du TP2 si nécessaire).

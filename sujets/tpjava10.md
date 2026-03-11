# TP Java n<sup>o</sup> 10

## Lancer une application extérieure - amélioration de la calculette (10)

### Objectif
Apprendre à lancer une application extérieure en Java.

## Pré-requis
Cours - exécution d'une application externe en Java

### Travail demandé

**1\. Réalisation de la classe `Executor`**

On se propose de réaliser une classe `Executor` telle que décrite dans le cours. La tester.

**2\. Amélioration de la Calculette (10)**

On se propose de reprendre la calculette, et de rajouter dans l'interface graphique cliente une possibilité de lancer un éditeur de texte à l'aide de la classe `Executor`.

### Conditions
- JDK 1.8
- 2 machines connectées en réseau TCP/IP
- Système d'exploitation Linux, Mac OS X ou Ms-Windows
- L'outil de modélisation/génération de code : [ArgoUML](http://argouml-fr.tigris.org/)

### Critères d'évaluation
- Qualité et organisation des documents rendus (codes sources, fichier LISEZMOI, etc.)
- Autonomie

### Spécification testable
- Entrées attendues : commande externe autorisée, timeout de sécurité.
- Sorties attendues : capture stdout/stderr, code de fin exploitable.
- Cas limites : commande vide, commande inexistante, processus trop long.
- Comportement en cas d'erreur : message explicite, pas de plantage, arrêt forcé au timeout.

### Jeux de tests minimaux obligatoires
- Exécuter une commande simple et vérifier la sortie.
- Commande vide -> rejet immédiat.
- Processus long -> interruption par timeout.

### Squelette minimal officiel
- Classes minimales fournies : `Executor`, `Main`.

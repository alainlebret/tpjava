# TP Java n<sup>o</sup> 7

## Travailler en réseau avec UDP - amélioration de la calculette (7)

### Objectif
Apprendre à mettre en oeuvre une communication réseau UDP.

## Pré-requis
Cours - Java et les réseaux

### Travail demandé

**1\. Mettre en oeuvre une communication réseau UDP**

Tester les classes `UdpSender` et `UdpReceiver` sur deux machines distinctes connectées en réseau (vérifier que celles-ci bénéficient du support de la pile de protocoles TCP/IP).

**2\. Amélioration de la Calculette (7)**

On se propose de reprendre la calculette du TP précédent pour déporter le calcul sur une machine distante. Ainsi, `SwingCalculator` est désassociée de `BackupCalculator` et se voit composée des classes `UdpSender` et `UdpReceiver` comme le montre le diagramme de classes suivant :

![Diagramme de classes 1](tp07/classes1.png)

De la même manière, `BackupCalculator` se voit composée des classes `UdpSender` et `UdpReceiver` pour répondre aux demandes de `SwingCalculator`, comme le montre le diagramme de classes suivant :

![Diagramme de classes 2](tp07/classes2.png)

### Conditions
- JDK 1.8
- 2 machines connectées en réseau TCP/IP
- Système d'exploitation Linux, Mac OS X ou Ms-Windows
- L'outil de modélisation/génération de code : [ArgoUML](http://argouml-fr.tigris.org/)

### Critères d'évaluation
- Qualité et organisation des documents rendus (codes sources, fichier LISEZMOI, etc.)
- Autonomie

### Spécification testable
- Entrées attendues : message UDP terminé par `@`, hôte et port valides.
- Sorties attendues : message reçu sans le marqueur de fin.
- Cas limites : destinataire inconnu, trame sans `@`, message trop long.
- Comportement en cas d'erreur : message explicite et retour sûr (chaîne vide).

### Jeux de tests minimaux obligatoires
- Envoi/réception d'un message simple sur localhost.
- Message sans `@` -> erreur contrôlée.
- Message > taille maximale autorisée -> rejet.

### Squelette minimal officiel
- Classes minimales fournies : `UdpSender`, `UdpReceiver`.

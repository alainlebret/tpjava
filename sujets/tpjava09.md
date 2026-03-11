# TP Java n<sup>o</sup> 9

## Travailler en réseau avec TCP - amélioration de la calculette (9)

### Objectif
Apprendre à utiliser les _threads_ en Java.

## Pré-requis
Cours - utiliser les _threads_ en Java

### Travail demandé

**Amélioration de la Calculette (9)**

On se propose de reprendre la calculette précédente. Dans celle-ci, un client distant peut demander la résolution d'une opération au serveur. Nous souhaitons rajouter la gestion de plusieurs clients à la fois en implémentant `Runnable` dans la classe `Service`, puis en confiant l'exécution des services à un `ExecutorService` côté `TcpServer`. Il sera nécessaire de modifier aussi la classe `TcpServer` comme l'indique le diagramme de classes côté serveur suivant :

![Diagramme de classes côté serveur](tp09/classes1.png)

### Conditions
- JDK 1.8
- 2 machines connectées en réseau TCP/IP
- Système d'exploitation Linux, Mac OS X ou Ms-Windows
- L'outil de modélisation/génération de code : [ArgoUML](http://argouml-fr.tigris.org/)

### Critères d'évaluation
- Qualité et organisation des documents rendus (codes sources, fichier LISEZMOI, etc.)
- Autonomie

### Spécification testable
- Entrées attendues : plusieurs clients TCP simultanés.
- Sorties attendues : chaque client reçoit sa réponse sans bloquer les autres.
- Cas limites : arrêt serveur, client qui coupe la connexion, surcharge de clients.
- Comportement en cas d'erreur : service isolé par client, serveur restant stable.

### Jeux de tests minimaux obligatoires
- Deux clients concurrents envoyant chacun une opération.
- Vérifier réception de deux réponses valides.
- Arrêt serveur -> fermeture propre de l'écoute et du pool.

### Squelette minimal officiel
- Classes minimales fournies : `TcpServer` + `ExecutorService`, `Service` runnable.

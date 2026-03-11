# TP Java n<sup>o</sup> 8

## Travailler en réseau avec TCP - amélioration de la calculette (8)

### Objectif
Apprendre à mettre en oeuvre une communication réseau TCP.

## Pré-requis
Cours - Java et les réseaux

### Travail demandé

**Amélioration de la Calculette (8)**

On se propose de reprendre la calculette du TP N<sup>o</sup> 6 afin de déporter le calcul sur une machine distante. On pourra côté serveur suivre le diagramme de classes suivant :

![Diagramme de classes côté serveur](tp08/classes1.png)

Et côté client, suivre :

![Diagramme de classes côté client](tp08/classes2.png)

### Conditions
- JDK 1.8
- 2 machines connectées en réseau TCP/IP
- Système d'exploitation Linux, Mac OS X ou Ms-Windows
- L'outil de modélisation/génération de code : [ArgoUML](http://argouml-fr.tigris.org/)

### Critères d'évaluation
- Qualité et organisation des documents rendus (codes sources, fichier LISEZMOI, etc.)
- Autonomie

### Spécification testable
- Entrées attendues : connexion TCP client -> serveur, requête texte d'opération.
- Sorties attendues : réponse serveur contenant le résultat.
- Cas limites : serveur indisponible, déconnexion client, requête invalide.
- Comportement en cas d'erreur : fermeture propre des sockets et message utilisateur.

### Jeux de tests minimaux obligatoires
- Requête `1+2` via TCP -> réponse contenant `3.0`.
- Requête `fin` -> fin de service mono-client.
- Déconnexion/reconnexion client contrôlée.

### Squelette minimal officiel
- Classes minimales fournies : `TcpServer` (mono-client), `TcpClient`.

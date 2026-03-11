[//]: # (---------------------------------------------------------------------)

<!-- $size: 4:3 -->
<!-- page_number: true -->
# TP Programmation Java
## *TP n°3*

[//]: # (---------------------------------------------------------------------)

---

## Exercice 1

- Classe `File` ou interface `FilenameFilter`
- La méthode `list()` sans paramètre permet de lister les dossiers
- Existe-t-il un lien entre `File` et `FilenameFilter` ?
- Oui : une version de `list` prend un `FilenameFilter` en paramètre

On crée une classe `FilteredContentFolderList` implémentant
`FilenameFilter`

[//]: # (---------------------------------------------------------------------)

---

## Exercice 1

![](exercice3_old/ressources/FilenameFilter.png)

[//]: # (---------------------------------------------------------------------)

---

## Exercice 2

Flux de caractères d'entrée (étendant `Reader`) :

- `CharArrayReader` : lecture dans un tableau de caractères
- `BufferedReader` : lecture avec un tampon
- `LineNumberReader` : permet de connaître le numéro de ligne
- `InputStreamReader` : lecture dans un flux d'octets
- `FileReader` : lecture dans un fichier
- `PipedReader` : lecture dans un tube
- `StringReader` : lecture dans une chaîne de caractères
- `FilterReader` : ajoute un traitement sur le flux d'entrée
- `PushbackReader` : permet de remettre des caractères dans le flux

[//]: # (---------------------------------------------------------------------)

---

## Exercice 2 : flux d'entrées (caractères)

```java
Reader r;
int c;

r = new StringReader("essai");
while ((c = r.read()) != −1) {
  System.out.println((char) c);
}
```  

[//]: # (---------------------------------------------------------------------)

---

## Exercice 2 : expressions régulières
### Exemples
- Chaîne spécifique : `bon`
- Chaîne avec des caractères spécifiques : `*[@/:]*`
- Chaîne avec alphabet uniquement : `*[a-z]*`
- Chaîne sans chiffres : `*[^0-9]*`
- Courriel : `^([a-zA-Z0-9_\-\.]+)@([a-zA-Z0-9_\-\.]+)\.([a-zA-Z]{2,5})$`

[//]: # (---------------------------------------------------------------------)

---

## Exercice 2 : expressions régulières

```java
String in = "azerty/2018/jsaigne@ensicaen.fr:80"; 

String[] parts = in.split("[/@:]"); 
// "azerty", "2018", "jsaigne", "ensicaen.fr", "80"
String out = in.replaceAll("[@/:]", " "); 
// "azerty 2018 jsaigne ensicaen.fr 80"

String charsToRemove = "/@:";
for (int i = 0; i < charsToRemove.length(); i++) {
    str = in.replace(charsToRemove.charAt(i) + "", "");
}
// "azerty2018jsaigneensicaen.fr80"
```

[//]: # (---------------------------------------------------------------------)

---

## Exercice 2 : implémentation

![](exercice3_old/ressources/WordOccurrences.svg)

- `HashMap<K, V> map;` avec Clé `K` : mots et Valeur `V` : nbre mots
- `HashMap<String, Integer> map;`

[//]: # (---------------------------------------------------------------------)

---

## Exercice 3 : rot13

![](exercice3_old/ressources/FilterOutputStream.png)

[//]: # (---------------------------------------------------------------------)

---

## Exercice 3 : rot13

![](exercice3_old/ressources/Rot13.svg)

[//]: # (---------------------------------------------------------------------)

---

## Exercice 4 : deux solutions pour les threads

![](exercice5/ressources/threads.svg)

[//]: # (---------------------------------------------------------------------)

---

## États des threads

- **Nouveau** : création
- **En cours** : invoque la méthode `run()`
- **Terminé** : le _thread_ a effectué toutes ses tâches
- **En attente** : le _thread_ est en pause (méthode `sleep()` par exemple)
- **Bloqué** : l'ordonnanceur place un _thread_ en sommeil pour en utiliser un autre


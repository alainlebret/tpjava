# Génériques

Les génériques (version 5 et plus) :
- permettent d'enrichir le polymorphisme
- renforcent le typage statique
- évitent l'utilisation du transtypage (cast)

----

- Sans générique, c'est le programmeur qui doit être certain de gérer le bon type
- Supposons une liste d'entiers :

```java
List liste = new ArrayList();
liste.add(1);
Integer entier = (Integer) liste.get(0);

liste.add(1d);
Integer entier = (Integer) liste.get(0); // compile, mais ClassCastException
```

----

- Avec générique :

```java
List<Integer> liste = new ArrayList<>();
liste.add(1d); // ne compile pas
```

Mieux : la conversion n'est plus nécessaire :

```java
liste.add(1);
Integer entier = list.get(0); // Plus besoin du transtypage
```

## Introduction à la programmation Java

L'ensemble des documents provient du cours d'introduction à la programmation Java présenté de 1996 à 2007 en BTS informatique industrielle (transformé en BTS IRIS, puis nouvellement en BTS SN-IR). Le dossier `divers` contient quelques codes associés aux TP Java dans lesquels j'interviens à l'ENSICAEN depuis 2016. 

(c) Alain Lebret, 2020 

### Licences

- Les documents (cours, sujets de travaux pratiques et images<sup>[1]</sup>) sont fournis sous licence Creative Commons [CC BY-NC-SA 4.0](https://creativecommons.org/licenses/by-nc-sa/4.0/) [![License: CC BY-NC-SA 4.0](https://img.shields.io/badge/License-CC%20BY--NC--SA%204.0-lightgrey.svg)](http://creativecommons.org/licenses/by-nc-sa/4.0/) 

- Les éléments de solutions et les exemples de code sont quant à eux proposés sous licence [Apache 2.0](http://www.apache.org/licenses/LICENSE-2.0) [![License](https://img.shields.io/badge/License-Apache%202.0-blue.svg)](https://opensource.org/licenses/Apache-2.0)

### Liste des TP présents sur ce serveur

- :one: [Utiliser la classe String &mdash; une calculette syntaxique (1)](sujets/tpjava01.md) (_[correction](correction/corrige_tp01)_)
- :two: [Les principes du concept d'objet &mdash; amélioration de la calculette (2)](sujets/tpjava02.md) (_[correction](correction/corrige_tp02)_)
- :three: [Collectionner un nombre fixe d'objets &mdash; amélioration de la calculette (3)](sujets/tpjava03.md) (_[correction](correction/corrige_tp04)_)
- :four: [Interface graphique avec AWT &mdash; amélioration de la calculette (4)](sujets/tpjava04.md) (_[correction](correction/corrige_tp04)_ ou _[version MVP](correction/corrige_tp04_mvp)_)
- :five: [Interface graphique avec Swing &mdash; amélioration de la calculette (5)](sujets/tpjava05.md) (_[correction](correction/corrige_tp05)_ ou _[version MVP](correction/corrige_tp05_mvp)_)
- :six: [Travailler avec les fichiers &mdash; amélioration de la calculette (6)](sujets/tpjava06.md) (_[correction](correction/corrige_tp06)_)
- :seven: [Travailler en réseau avec UDP &mdash; amélioration de la calculette (7)](sujets/tpjava07.md) (_[correction](correction/corrige_tp07)_)
- :eight: [Travailler en réseau avec TCP &mdash; amélioration de la calculette (8)](sujets/tpjava08.md) (_[correction](correction/corrige_tp08)_)
- :nine: [Utiliser les threads &mdash; amélioration de la calculette (9)](sujets/tpjava09.md) (_[correction](correction/corrige_tp09)_)
- :keycap_ten: [Lancer une application externe &mdash; amélioration de la calculette (10)](sujets/tpjava10.md) (_[correction](correction/corrige_tp10)_)

### Exécution et tests

Pré-requis :

- Java (JDK)
- Maven 3.9+

Mode standard (sans tests réseau TP8/TP9) :

```bash
./run_tests.sh
mvn test
```

Mode complet (avec tests réseau TP8/TP9) :

```bash
INCLUDE_NETWORK_TESTS=1 ./run_tests.sh
mvn -Pwith-network-tests test
```

Remarque : les tests réseau nécessitent un environnement autorisant l'ouverture de sockets (hors sandbox restrictive).

-----

## Programming in Java

All the documents come from my course presented from 1996 to 2007. The folder `divers` contains Java code from some laboratory works at the ENSICAEN (since 2016). 

(c) Alain Lebret, 2020 

### Licensing

- The documents (courses, laboratory work handouts and images<sup>[1]</sup>) are provided under the Creative Commons [CC BY-NC-SA 4.0](https://creativecommons.org/licenses/by-nc-sa/4.0/) license [![License: CC BY-NC-SA 4.0](https://img.shields.io/badge/License-CC%20BY--NC--SA%204.0-lightgrey.svg)](http://creativecommons.org/licenses/by-nc-sa/4.0/) 

- The code samples are licensed under the [Apache 2.0](http://www.apache.org/licenses/LICENSE-2.0) license [![License](https://img.shields.io/badge/License-Apache%202.0-blue.svg)](https://opensource.org/licenses/Apache-2.0)

### List of laboratory works (in _french_)

- :one: [Using class String &mdash; a simple syntaxic calculator (1)](sujets/tpjava01.md) (_[solution](correction/corrige_tp01)_)
- :two: [Some concepts &mdash; improving the simple syntaxic calculator (2)](sujets/tpjava02.md) (_[solution](correction/corrige_tp02)_)
- :three: [Fixed collection of objects &mdash; improving the simple syntaxic calculator (3)](sujets/tpjava03.md) (_[solution](correction/corrige_tp03)_)
- :four: [GUI using AWT &mdash; improving the simple syntaxic calculator (4)](sujets/tpjava04.md) (_[solution](correction/corrige_tp04)_ or _[MVP version](correction/corrige_tp04_mvp)_)
- :five: [GUI using Swing &mdash; improving the simple syntaxic calculator (5)](sujets/tpjava05.md) (_[solution](correction/corrige_tp05)_ or _[MVP version](correction/corrige_tp05_mvp)_)
- :six: [Working with files &mdash; improving the simple syntaxic calculator (6)](sujets/tpjava06.md) (_[solution](correction/corrige_tp06)_)
- :seven: [Networking with UDP &mdash; improving the simple syntaxic calculator (7)](sujets/tpjava07.md) (_[solution](correction/corrige_tp07)_)
- :eight: [Networking with TCP &mdash; improving the simple syntaxic calculator (8)](sujets/tpjava08.md) (_[solution](correction/corrige_tp08)_)
- :nine: [Using threads &mdash; improving the simple syntaxic calculator (9)](sujets/tpjava09.md) (_[solution](correction/corrige_tp09)_)
- :keycap_ten: [Running an external program &mdash; improving the simple syntaxic calculator (10)](sujets/tpjava10.md) (_[solution](correction/corrige_tp10)_)

### Build and tests

Prerequisites:

- Java (JDK)
- Maven 3.9+

Standard mode (without TP8/TP9 network tests):

```bash
./run_tests.sh
mvn test
```

Full mode (including TP8/TP9 network tests):

```bash
INCLUDE_NETWORK_TESTS=1 ./run_tests.sh
mvn -Pwith-network-tests test
```

Note: network tests require an environment where opening sockets is allowed (no restrictive sandbox).

[1] : les diagrammes UML ont été réalisés avec PlantUml (voir [https://plantuml.com/fr/](https://plantuml.com/fr/)). /
 UML diagrams have been created using PlantUml (see [https://plantuml.com/en/](https://plantuml.com/en/)).

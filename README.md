# Analyse syntaxique d'expressions arithmétiques

Mini-projet de POO — DIC1 Génie Informatique, ESP/UCAD (2025-2026) — Pr I. Fall.

Analyseur syntaxique descendant récursif pour la grammaire :

```
E -> S ;
S -> P | P + S
P -> T | T * P
T -> C | ( S )
C -> 0 | 1 | 2 | 3 | 4 | 5 | 6 | 7 | 8 | 9
```

où `E` = expression, `S` = somme, `P` = produit, `T` = terme, `C` = chiffre.

Le principe est d'associer **une méthode à chaque symbole non terminal**
(`expression()`, `somme()`, `produit()`, `terme()`, `chiffre()`), toutes dans
une même classe. L'arbre syntaxique n'est jamais construit explicitement.

## Structure du projet

```
src/
├── version1/       Analyseur booléen (sans gestion du débordement)
│   ├── Source.java
│   ├── Analyseur.java
│   └── Principale.java        -> teste "2+3;"
├── version2/       Analyseur booléen (débordement géré par booléens)
│   ├── Source.java
│   ├── Analyseur.java
│   └── Principale.java        -> teste "2+3;", "2+3$4;", "2+3"
├── interpreteur/   §7 Interpréteur : évaluation via une pile
│   ├── Source.java
│   ├── Pile.java
│   ├── Interpreteur.java
│   └── Principale.java
└── compilateur/    §8 Compilateur : génération de code à pile
    ├── Source.java
    ├── Compilateur.java
    └── Principale.java
docs/               Documentation API (Javadoc) — ouvrir docs/index.html
run.sh              Compile et exécute les quatre programmes
RAPPORT.md          Rapport explicatif
```

> La **troisième version** (gestion par exceptions) est explicitement marquée
> « À IGNORER » dans l'énoncé ; elle n'est donc pas incluse.

## Compilation et exécution

Le plus simple :

```sh
./run.sh
```

Ou manuellement :

```sh
mkdir -p out
javac -d out src/version1/*.java src/version2/*.java \
             src/interpreteur/*.java src/compilateur/*.java

java -cp out version1.Principale
java -cp out version2.Principale
java -cp out interpreteur.Principale
java -cp out compilateur.Principale
```

## Documentation API

La documentation de toutes les classes est générée avec Javadoc dans `docs/`.
Ouvrir **`docs/index.html`** dans un navigateur.

Pour la régénérer :

```sh
javadoc -d docs -encoding UTF-8 -charset UTF-8 -author \
        -sourcepath src -subpackages version1:version2:interpreteur:compilateur
```

## Résultats attendus

| Programme      | Entrée        | Sortie                                   |
|----------------|---------------|------------------------------------------|
| Version 1      | `2+3;`        | Expression syntaxiquement correcte       |
| Version 2      | `2+3$4;`      | *déclarée correcte* (voir RAPPORT)       |
| Version 2      | `2+3`         | déclarée correcte, **sans exception**    |
| Interpréteur   | `(2+3)*4;`    | `Resultat = 20`                          |
| Compilateur    | `(2+3)*4;`    | `EMPILER 2 / EMPILER 3 / ADDITIONNER / EMPILER 4 / MULTIPLIER` |

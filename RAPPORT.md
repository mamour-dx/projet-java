# Rapport — Analyse syntaxique d'expressions arithmétiques

**Mini-projet de POO — DIC1 Génie Informatique — ESP/UCAD 2025-2026**

## 1. Objectif

Écrire un analyseur syntaxique d'expressions arithmétiques reconnaissant la
grammaire :

```
E -> S ;
S -> P | P + S
P -> T | T * P
T -> C | ( S )
C -> 0 | 1 | ... | 9
```

La technique employée est l'**analyse descendante récursive** : à chaque symbole
non terminal correspond une méthode (`expression`, `somme`, `produit`, `terme`,
`chiffre`). Chaque méthode « reconnaît » la portion de chaîne engendrée par son
symbole et signale les erreurs. L'arbre syntaxique n'est jamais construit ;
l'appel imbriqué des méthodes le représente implicitement.

## 2. La classe `Source`

Elle encapsule la chaîne à analyser et l'indice du caractère courant, avec deux
opérations :

- `premier()` : consulte le caractère courant **sans** le consommer (lecture
  anticipée d'un caractère, nécessaire pour choisir la bonne règle) ;
- `suivant()` : avance le pointeur (consomme le caractère courant).

Ce découplage entre « regarder » et « avancer » est ce qui permet aux méthodes
d'analyse de décider quelle alternative de la grammaire appliquer.

## 3. Première version — méthodes booléennes

Chaque méthode d'analyse renvoie un `boolean` : `true` si la portion analysée
est correcte, `false` sinon. Une erreur détectée au plus bas niveau
(`chiffre()`) remonte de proche en proche jusqu'à `analyseur()`, qui affiche le
verdict.

Correspondance règle → méthode :

| Règle              | Méthode        | Logique |
|--------------------|----------------|---------|
| `E -> S ;`         | `expression()` | `somme()` puis vérifier `;` |
| `S -> P \| P + S`  | `somme()`      | `produit()` ; si `+`, recommencer une `somme()` |
| `P -> T \| T * P`  | `produit()`    | `terme()` ; si `*`, recommencer un `produit()` |
| `T -> C \| ( S )`  | `terme()`      | si `(` : `somme()` puis `)` ; sinon `chiffre()` |
| `C -> 0..9`        | `chiffre()`    | vérifier que le caractère est un chiffre |

Dans cette version, `Source` **ne gère pas le débordement** : lire au-delà de la
fin de la chaîne lève une `StringIndexOutOfBoundsException`. C'est volontaire et
sert à motiver la seconde version.

Essai demandé — `"2+3;"` → *Expression syntaxiquement correcte.*

## 4. Seconde version — débordement et intérêt de la règle `E`

Deux expériences sont demandées.

### 4.1 Lancer l'analyse par `somme()` : la chaîne `"2+3$4;"`

On remplace `expression()` par `somme()` dans `analyseur()`. Résultat : la chaîne
`"2+3$4;"` (où `$` a été tapé à la place de `*`) est déclarée **correcte**, alors
qu'elle ne l'est pas.

**Explication.** `somme()` analyse `"2+3"` avec succès, puis rencontre `$` :
comme `$` n'est ni `+` (dans `somme`) ni `*` (dans `produit`), les méthodes
considèrent que le produit/la somme est terminé et renvoient `true`. Or, en
lançant l'analyse par `somme()`, **personne ne vérifie ce qui reste** après la
somme. Le suffixe `$4;` est donc ignoré.

C'est précisément le rôle de la règle `E -> S ;` (méthode `expression()`) :
exiger un **point-virgule terminal** garantit que toute la chaîne a bien été
consommée. La règle `expression`, qui semblait inutile, sert donc de « garde »
de fin d'expression.

### 4.2 La chaîne `"2+3"` sans point-virgule

Avec la `Source` de la version 1, analyser `"2+3"` (via `expression()`) provoque
une `StringIndexOutOfBoundsException` : après avoir consommé `3`, l'analyseur
cherche le `;` au-delà de la fin de la chaîne.

**Correction.** On modifie `Source` pour **propager le débordement à l'aide de
booléens** :

- `premier()` retourne un caractère sentinelle `FIN` (`'\0'`) lorsque la fin est
  dépassée, au lieu de lever une exception ;
- `suivant()` retourne `false` en cas de débordement.

Le sentinelle `FIN` ne correspond à aucun symbole de la grammaire : il fait donc
naturellement échouer les tests (`!= ';'`, `!= ')'`, pas un chiffre) sans jamais
provoquer d'exception. L'analyse se termine proprement.

> **Note.** La *troisième version* (remplacement des booléens par des
> exceptions) est explicitement marquée « À IGNORER » dans l'énoncé et n'a donc
> pas été réalisée.

## 5. Interpréteur (§7)

On transforme l'analyseur en **interpréteur** : en plus de vérifier la syntaxe,
il calcule la valeur de l'expression. La modification consiste, comme l'indique
l'énoncé, à ajouter **une seule instruction** (manipulant une `Pile`) à chaque
méthode :

- `chiffre()` : `pile.empiler(c - '0')` — empile la valeur du chiffre ;
- `produit()` : après un `*`, `pile.empiler(pile.depiler() * pile.depiler())` ;
- `somme()`   : après un `+`, `pile.empiler(pile.depiler() + pile.depiler())`.

La méthode `terme()` n'a besoin d'aucune instruction supplémentaire : dans le cas
`( S )`, la valeur est déjà empilée par `somme()`, et dans le cas `C` elle l'est
par `chiffre()`.

Le principe : chaque méthode empile la valeur qu'elle calcule. À la fin, le
résultat est **seul au sommet de la pile** ; `interpreteur()` n'a plus qu'à
l'afficher.

La classe `Pile` implémente une pile d'entiers (LIFO) avec `empiler`, `depiler`,
`sommet` et `estVide`.

Exemples vérifiés : `2+3;` → 5, `2+3*4;` → 14 (priorité du `*` respectée par la
grammaire), `(2+3)*4;` → 20, `2*(3+4)*5;` → 70.

## 6. Compilateur (§8)

On transforme l'interpréteur en **compilateur** : au lieu d'exécuter les
instructions sur la pile, on les **écrit** (ici sur l'écran). Concrètement, il
suffit de mettre chaque instruction de pile dans un `println()` :

| Interpréteur (exécute)                          | Compilateur (écrit)          |
|-------------------------------------------------|------------------------------|
| `pile.empiler(c - '0')`                         | `println("EMPILER " + …)`    |
| `pile.empiler(pile.depiler() * pile.depiler())` | `println("MULTIPLIER")`      |
| `pile.empiler(pile.depiler() + pile.depiler())` | `println("ADDITIONNER")`     |

Le compilateur produit alors une suite d'instructions pour une **machine à
pile** (code postfixé / notation polonaise inverse). Exemple : `(2+3)*4;` est
compilé en

```
EMPILER 2
EMPILER 3
ADDITIONNER
EMPILER 4
MULTIPLIER
```

qui, exécutée par une machine à pile, redonne bien 20.

## 7. Choix de conception

- **Un paquetage par version** (`version1`, `version2`, `interpreteur`,
  `compilateur`) : les quatre programmes coexistent et se compilent ensemble,
  tout en gardant des classes de mêmes noms (`Source`, `Principale`).
- **`premier()` / `suivant()` séparés** : indispensable à une analyse
  descendante récursive prédictive (il faut regarder le caractère avant de
  décider de le consommer).
- **Récursivité directe** pour `S -> P + S` et `P -> T * P`, calquée sur la
  grammaire (associativité à droite), ce qui n'affecte pas le résultat pour `+`
  et `*` qui sont associatifs.
- **Documentation** : toutes les classes et méthodes sont commentées en Javadoc
  (voir `docs/index.html`).

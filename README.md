# 🧱 Blocks World — Planification, contraintes et fouille de données en Java

> Un même problème classique de l'intelligence artificielle, le **monde des blocs**, abordé sous trois angles : **satisfaction de contraintes (CSP)**, **planification automatique** et **extraction de connaissances**. Tous les algorithmes sont écrits à la main en Java, sans bibliothèque d'IA.

![Java](https://img.shields.io/badge/Java-11%2B-orange?logo=openjdk)
![IA](https://img.shields.io/badge/IA-CSP%20%7C%20Planification%20%7C%20Data%20mining-blue)
![Swing](https://img.shields.io/badge/GUI-Swing-lightgrey)

<p align="center">
  <img src="docs/images/etat-initial.jpg" width="30%" alt="État initial">
  <img src="docs/images/etat-courant.jpg" width="30%" alt="État intermédiaire">
  <img src="docs/images/etat-final.jpg" width="30%" alt="État final">
  <br>
  <em>Exécution animée d'un plan trouvé par A* : de l'état initial (à gauche) à l'état but (à droite).</em>
</p>

---

## Sommaire

- [Le problème](#le-problème)
- [Ce que fait le projet](#ce-que-fait-le-projet)
- [Architecture](#architecture)
- [Modélisation du monde des blocs](#modélisation-du-monde-des-blocs)
- [Algorithmes implémentés](#algorithmes-implémentés)
- [Installation et exécution](#installation-et-exécution)
- [Structure du dépôt](#structure-du-dépôt)
- [Pistes d'amélioration](#pistes-damélioration)
- [Auteur](#auteur)

---

## Le problème

Le monde des blocs contient des **blocs numérotés** répartis sur un nombre fixe de **piles**. À partir d'une configuration initiale, il faut atteindre une configuration finale en respectant trois règles :

- on ne déplace **qu'un bloc à la fois** ;
- on ne déplace un bloc que **s'il n'a rien au-dessus** ;
- un bloc se pose **sur un autre bloc** ou **sur une pile vide**.

Simple en apparence, ce problème est un banc d'essai classique en IA : l'espace des états grandit très vite avec le nombre de blocs, ce qui oblige à choisir de bons algorithmes et de bonnes heuristiques.

## Ce que fait le projet

| Volet | Question posée | Ce qui est implémenté |
|---|---|---|
| 🧩 **Contraintes (CSP)** | Comment générer une configuration valide qui respecte des propriétés données (piles *régulières*, *croissantes*…) ? | Modélisation en variables et contraintes, puis résolution par **Backtracking**, **MAC** (arc-cohérence AC-1) et **MAC avec heuristiques** |
| 🗺️ **Planification** | Quelle suite de déplacements mène de l'état initial à l'état but ? | Génération automatique de toutes les actions, puis recherche par **BFS**, **DFS**, **Dijkstra** et **A\*** avec deux heuristiques maison |
| 📊 **Fouille de données** | Quelles régularités apparaissent dans des milliers de configurations aléatoires ? | Base booléenne de **10 000 états**, motifs fréquents par **Apriori**, puis **règles d'association** (fréquence ≥ 2/3, confiance ≥ 95 %) |
| 🖥️ **Visualisation** | À quoi ressemble le plan trouvé ? | Interface **Swing** qui rejoue le plan A* pas à pas (une action toutes les 2 s) |

## Architecture

Le dépôt est en deux couches : des **bibliothèques génériques** (dossier `TP/`), indépendantes du monde des blocs et réutilisables pour n'importe quel problème, et le **projet « fil rouge »** (dossier `fileRouge/`), qui les applique au monde des blocs.

```mermaid
flowchart LR
    subgraph TP["TP/ — bibliothèques génériques"]
        M["modelling<br/>Variable, Constraint,<br/>Implication, Difference…"]
        CP["cp<br/>Backtrack, MAC,<br/>HeuristicMAC, AC-1"]
        PL["planning<br/>BFS, DFS,<br/>Dijkstra, A*"]
        DM["datamining<br/>Apriori,<br/>règles d'association"]
        M --> CP
        M --> PL
        M --> DM
    end

    subgraph FR["fileRouge/ — application au monde des blocs"]
        BW["BlocksWorld<br/>(variables)"]
        C["Contraintes<br/>basiques · régulières · croissantes"]
        A["BlocksWorldAction<br/>(210 actions pour 5 blocs / 3 piles)"]
        H["Heuristic1 / Heuristic2"]
        X["BlocksWorldExtractionInformations<br/>(états → transactions)"]
    end

    BW --> C --> CP
    BW --> A --> PL
    H --> PL
    X --> DM
    PL --> GUI["MainGui<br/>(Swing)"]
```

Chaque bibliothèque repose sur des **interfaces** (`Constraint`, `Solver`, `Planner`, `Action`, `Goal`, `Heuristic`, `ItemsetMiner`…) : on peut changer d'algorithme ou d'heuristique sans toucher au modèle du problème.

## Modélisation du monde des blocs

Pour `n` blocs (numérotés `0` à `n-1`) et `m` piles (numérotées `-1` à `-m`), la classe `BlocksWorld` crée trois familles de variables :

| Variable | Domaine | Signification |
|---|---|---|
| `on_b` | `{-m, …, n-1} \ {b}` | ce sur quoi repose le bloc `b` : un autre bloc (valeur ≥ 0) ou une pile (valeur < 0) |
| `fixed_b` | `{true, false}` | le bloc `b` a un autre bloc posé sur lui, donc ne peut pas bouger |
| `free_p` | `{true, false}` | la pile `p` est vide |

### Contraintes

- **Basiques** (`BlocksWorldConstraints`) : deux blocs ne peuvent pas reposer au même endroit ; si `on_b = b'` alors `fixed_b'` est vrai ; si `on_b = p` alors `free_p` est faux.
- **Régulières** (`GenerateRegularConstraints`) : dans chaque pile, l'écart entre deux blocs consécutifs est constant (par exemple 0, 2, 4).
- **Croissantes** (`GenerateIncreasingConstraints`) : chaque bloc repose sur un bloc de numéro plus petit, ou sur une pile.

Ces familles se combinent librement, par exemple *basiques + régulières + croissantes*.

### Actions

`BlocksWorldAction` génère automatiquement toutes les actions possibles, chacune décrite par ses **préconditions** et ses **effets** (`BasicAction`, coût 1). Il y a quatre types de déplacement :

1. d'un bloc vers un autre bloc ;
2. d'un bloc vers une pile vide ;
3. d'une pile vers un bloc ;
4. d'une pile vers une autre pile vide.

Pour 5 blocs et 3 piles, cela donne **210 actions** sur un état de **13 variables**.

## Algorithmes implémentés

### Satisfaction de contraintes — package `cp`

| Classe | Principe |
|---|---|
| `BacktrackSolver` | Retour arrière classique : on affecte les variables une par une et on revient en arrière dès qu'une contrainte est violée |
| `ArcConsistency` | Cohérence de nœud, procédure `revise` et algorithme **AC-1** de filtrage des domaines |
| `MACSolver` | *Maintaining Arc Consistency* : AC-1 relancé à chaque nœud de la recherche pour élaguer plus tôt |
| `HeuristicMACSolver` | MAC guidé par une heuristique de choix de variable et une heuristique d'ordre des valeurs |
| `DomainSizeVariableHeuristic` | Choisit la variable au plus grand ou au plus petit domaine |
| `NbConstraintsVariableHeuristic` | Choisit la variable qui apparaît dans le plus (ou le moins) de contraintes |
| `RandomValueHeuristic` | Essaie les valeurs dans un ordre aléatoire, ce qui donne des configurations variées |

### Planification — package `planning`

| Classe | Principe | Plan optimal ? |
|---|---|---|
| `BFSPlanner` | Parcours en largeur | ✅ en nombre d'actions |
| `DFSPlanner` | Parcours en profondeur récursif | ❌ mais peu gourmand en mémoire |
| `DijkstraPlanner` | Coût uniforme | ✅ en coût |
| `AStarPlanner` | Dijkstra guidé par une heuristique `h` | ✅ si `h` est admissible |

Chaque planificateur peut **compter les nœuds explorés** (`activateNodeCount(true)`), ce qui permet de comparer les algorithmes sur un même problème, en plus du temps d'exécution et de la longueur du plan.

**Heuristiques pour A\*** :

- `Heuristic1` compte le nombre de variables (`on_*`, `fixed_*`, `free_*`) dont la valeur diffère de l'état but ;
- `Heuristic2` ne compte que les blocs mal placés (variables `on_*`), ce qui donne une estimation plus fine de la distance réelle.

### Fouille de données — package `datamining`

| Classe | Principe |
|---|---|
| `BooleanDatabase` | Base de transactions, où chaque transaction est un ensemble de variables booléennes vraies |
| `Apriori` | Motifs fréquents niveau par niveau : jointure des motifs de taille *k* puis élagage de ceux dont un sous-ensemble n'est pas fréquent |
| `BruteForceAssociationRuleMiner` | Pour chaque motif fréquent, essaie toutes les prémisses possibles et garde les règles `prémisse → conclusion` assez confiantes |

Appliqué au monde des blocs, `Maindatamining` tire **10 000 configurations aléatoires** (générateur `bwgenerator`), les traduit en transactions sur **48 variables booléennes** (`on_b,b'`, `on_table_b,p`, `fixed_b`, `free_p`), puis extrait les régularités structurelles de ces configurations.

## Installation et exécution

### Prérequis

- **JDK 11 ou plus récent** (les jars de tests sont compilés pour Java 11)
- Aucune autre dépendance : les jars nécessaires sont dans `TP/lib/` et `fileRouge/lib/`

### Compilation

Depuis la racine du dépôt (Linux, macOS ou Git Bash) :

```bash
mkdir -p out
javac -encoding UTF-8 -d out -cp "TP/lib/*:fileRouge/lib/*" \
      $(find TP/src fileRouge/src -name "*.java")
```

> Sous PowerShell ou cmd (Windows), remplacez `:` par `;` dans le classpath.

### Programmes à lancer

| Commande | Ce qu'elle montre |
|---|---|
| `java -cp "out:fileRouge/lib/*" blocksworldCode.MainGui` | 🖥️ Animation Swing du plan A* |
| `java -cp "out:fileRouge/lib/*" blocksworldCode.MainPlanner` | Comparaison BFS / DFS / Dijkstra / A* : nœuds explorés, longueur du plan, temps |
| `java -cp "out:fileRouge/lib/*" blocksworldCode.MainCsp1` | 3 solveurs CSP sur les contraintes *basiques + régulières* (5 blocs, 3 piles) |
| `java -cp "out:fileRouge/lib/*" blocksworldCode.MainCsp2` | Mêmes solveurs avec les contraintes *croissantes*, puis *croissantes + régulières* |
| `java -cp "out:fileRouge/lib/*" blocksworldCode.MainTestContaintes` | Affichage des contraintes générées et vérification sur un état donné |
| `java -cp "out:fileRouge/lib/*" blocksworldCode.Maindatamining` | Apriori et règles d'association sur 10 000 états aléatoires |

### Tests unitaires des bibliothèques

Chaque package de `TP/` a sa batterie de tests, fournie sous forme de jar :

```bash
java -cp "out:TP/lib/*" modelling.Test
java -cp "out:TP/lib/*" cp.Test
java -cp "out:TP/lib/*" planning.Test
java -cp "out:TP/lib/*" datamining.Test
```

Chaque commande affiche `All tests OK` si tout passe.

## Structure du dépôt

```
BlocksWorld-Project-IA/
├── TP/                              # Bibliothèques génériques d'IA
│   ├── src/
│   │   ├── modelling/               # Variables et contraintes (unaire, différence, implication)
│   │   ├── cp/                      # Solveurs CSP et heuristiques
│   │   ├── planning/                # Actions, buts et planificateurs
│   │   └── datamining/              # Motifs fréquents et règles d'association
│   └── lib/                         # Jars de tests unitaires
├── fileRouge/                       # Application au monde des blocs
│   ├── src/blocksworldCode/
│   │   ├── BlocksWorld.java         # Variables du monde
│   │   ├── BlocksWorldConstraints.java
│   │   ├── GenerateRegularConstraints.java
│   │   ├── GenerateIncreasingConstraints.java
│   │   ├── BlocksWorldAction.java   # Génération des 4 types d'actions
│   │   ├── Heuristic1.java / Heuristic2.java
│   │   ├── BlocksWorldExtractionInformations.java
│   │   └── Main*.java               # Points d'entrée (CSP, planification, GUI, data mining)
│   └── lib/                         # blocksworld.jar (modèle et GUI), bwgenerator.jar (états aléatoires)
├── docs/images/                     # Captures de l'interface
└── File_Rouge_Project.pdf           # Rapport du projet
```

## Pistes d'amélioration

- Remplacer la recherche linéaire du minimum dans Dijkstra et A* par une **file de priorité** (`PriorityQueue`), qui ferait passer chaque extraction de O(n) à O(log n).
- Implémenter **AC-3** à la place d'AC-1, pour ne réviser que les arcs touchés par une modification.
- Lire les états initial et final depuis un fichier ou la ligne de commande au lieu de les écrire en dur dans les `Main`.
- Ajouter un outil de build (**Maven** ou **Gradle**) et des tests **JUnit** propres au fil rouge.
- Produire un tableau comparatif automatique (nœuds explorés et temps) selon le nombre de blocs.

## Auteur

**Ali Azou** — [@AliAzou01](https://github.com/AliAzou01)

Projet académique d'intelligence artificielle (novembre 2023), que j'ai conçu et développé entièrement : modélisation du monde des blocs, solveurs de contraintes, planificateurs, fouille de données et interface graphique.

Le rapport complet, avec la méthodologie, le pseudo-code des heuristiques et les résultats, est disponible dans [`File_Rouge_Project.pdf`](File_Rouge_Project.pdf).

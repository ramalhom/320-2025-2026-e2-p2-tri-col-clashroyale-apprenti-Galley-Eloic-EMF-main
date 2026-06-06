# Guide élève pas à pas - Tri, collections et indexation

## Pourquoi ce guide
Ce guide t'aide à corriger ton service d'indexation étape par étape, sans te noyer.
L'objectif est de comprendre ce que tu fais, pas juste faire compiler.

Tu vas travailler uniquement dans:
- src/ch/emf/clashroyale/services/ServiceIndexation.java

---

## Vue d'ensemble (en 1 minute)
Ton service doit suivre ce cycle:
1. initialiserIndexation: je vide tout
2. indexer(carte): je stocke les cartes brutes
3. finaliserIndexation: je prépare tous les index triés
4. rapido1..rapido5: je lis les index rapidement, sans recalculer

Idée clé:
- préparer une fois
- réutiliser plusieurs fois

---

## Etape 0 - Fixer l'objectif de chaque rapport
Avant de coder, écris sur papier:
1. Rapido 1: nombre total de cartes
2. Rapido 2: toutes les cartes, triées par nom
3. Rapido 3: cartes avec effet de recul, triées recul desc puis nom asc
4. Rapido 4a: liste des raretés sans doublon
5. Rapido 4b: cartes d'une rareté donnée, triées par nom
6. Rapido 5: pourcentage de Sort

Si un rapport est "rapide", il ne doit pas refaire un gros tri à chaque clic.

---

## Etape 1 - Créer les bons attributs
Action:
- Ajoute des attributs privés pour stocker les résultats pré-calculés.

Minimum recommandé:
- cartes brutes
- listeToutesCartesTriees
- listeCartesAvecReculTriees
- listeRaretes
- mapRareteVersCartes
- nbSorts

Pourquoi:
- Sans ces attributs, tu vas recalculer en boucle.

Point de contrôle:
- Tu vois clairement quelles données sont "brutes" et lesquelles sont "indexées".

---

## Etape 2 - Bien vider dans initialiserIndexation
Action:
- Vider toutes les listes/maps.
- Remettre nbSorts à 0.

Pourquoi:
- Si tu réindexes plusieurs fois, il ne faut pas accumuler les anciennes données.

Point de contrôle:
- Après initialiserIndexation, l'état est propre.

---

## Etape 3 - indexer(carte) doit rester simple
Action:
- Dans indexer(carte), ajoute juste la carte brute.
- Ne trie pas ici.

Pourquoi:
- indexer est appelé beaucoup de fois.
- Le tri et les regroupements se font en fin d'import.

Point de contrôle:
- indexer ne fait qu'un ajout (opération simple).

---

## Etape 4 - Comprendre Comparator vs Comparable
Règle simple:
- Comparable: ordre naturel d'une classe
- Comparator: règle de tri externe, pratique pour cet exercice

Ici, utilise Comparator.

Exemple mental:
- Tri nom: comparer c1.nom à c2.nom
- Tri multicritère:
  1) comparer recul (descendant)
  2) si égalité, comparer nom (ascendant)

Erreur classique à éviter:
- Essayer de passer un Comparable à Collections.sort avec 2 arguments.

---

## Etape 5 - Construire les index dans finaliserIndexation
C'est l'étape la plus importante.

Action A: préparer la liste complète triée
- Copier les cartes brutes dans une nouvelle liste
- Trier par nom
- Stocker

Action B: préparer la liste recul triée
- Filtrer les cartes qui implémentent IEffetDeRecul
- Attention: garder celles avec recul = 0
- Trier recul décroissant puis nom croissant
- Stocker

Action C: préparer raretés + map
- Parcourir toutes les cartes
- Ajouter la rareté dans un Set pour éviter les doublons
- Alimenter la map Rarete -> liste de cartes
- Trier chaque liste de la map par nom
- Convertir le set des raretés en liste

Action D: compter les sorts
- Pendant le parcours, incrémenter nbSorts si carte est instance de Sort

Pourquoi:
- Tout est prêt une seule fois.
- Les méthodes rapido deviennent très simples et rapides.

Point de contrôle:
- finaliserIndexation contient la logique de préparation, pas les méthodes rapido.

---

## Etape 6 - Ecrire rapido1..rapido5 en lecture seule
Principe:
- Aucun gros traitement ici.
- On lit les structures pré-calculées.

Rapido 1:
- Retourner le nombre total de cartes

Rapido 2:
- Retourner une copie de la liste triée par nom

Rapido 3:
- Retourner une copie de la liste recul triée

Rapido 4a:
- Retourner une copie de la liste des raretés

Rapido 4b:
- Retourner une copie de la liste de la map pour la rareté demandée
- Si rareté absente, retourner une liste vide

Rapido 5:
- Si total = 0, retourner 0
- Sinon retourner nbSorts / total * 100

Pourquoi les copies:
- Tu protèges ton état interne contre les modifications externes.

---

## Etape 7 - Vérification fonctionnelle dans l'application
Check-list:
1. Importer puis indexer
2. Rapido 1: nombre plausible
3. Rapido 2: ordre alphabétique clair
4. Rapido 3: recul trié du plus grand au plus petit
5. Rapido 3: les cartes à recul 0 existent encore
6. Rapido 4: chaque rareté affiche des cartes triées
7. Rapido 5: pourcentage cohérent

Méthode de vérification rapide:
- Prends 3 cartes consécutives affichées et vérifie visuellement l'ordre.

---

## Etape 8 - Pièges fréquents (et comment les éviter)
1. Piège: trier la liste cartes directement
- Solution: trier une copie

2. Piège: oublier return dans une méthode
- Solution: vérifier chaque signature qui retourne une liste/double/int

3. Piège: recalculer le pourcentage dans la boucle
- Solution: compter d'abord, calculer à la fin

4. Piège: oublier le deuxième critère de tri
- Solution: recul desc puis nom asc

5. Piège: finaliserIndexation vide
- Solution: y mettre toute la préparation des index

---

## Etape 9 - Stratégie si tu bloques
Procédure anti-blocage:
1. Faire compiler
2. Faire passer Rapido 1
3. Faire Rapido 2
4. Faire Rapido 3
5. Faire Rapido 4
6. Faire Rapido 5

Ne corrige pas tout en même temps.
Corrige et teste par petits blocs.

---

## Mini auto-evaluation (avant rendu)
Coche chaque point:
- [ ] Mon code compile
- [ ] Je n'utilise pas Comparable au mauvais endroit
- [ ] finaliserIndexation prépare les structures
- [ ] Mes rapido ne font pas de gros tri
- [ ] Je retourne des copies de listes
- [ ] Rapido 3 trie bien selon les 2 critères
- [ ] Mon pourcentage est correct et gère total = 0

---

## Message final
Si tu arrives au bout de ce guide, tu auras non seulement corrigé l'exercice, mais surtout appris une méthode réutilisable pour tous les exercices de tri et collections:
- je sépare préparation et lecture
- je choisis les bonnes structures
- je protège mon état interne

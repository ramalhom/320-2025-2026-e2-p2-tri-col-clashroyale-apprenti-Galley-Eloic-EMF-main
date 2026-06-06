# Grille de correction - Remédiation tri et collections

## Barème global (20 points)
1. Compilation et robustesse: 4 points
2. Rapport 2 (tri alphabétique): 3 points
3. Rapport 3 (filtre + tri multicritère): 6 points
4. Rapport 4 (raretés + cartes par rareté triées): 4 points
5. Rapport 5 + encapsulation des retours: 3 points

## Détail des critères

### 1) Compilation et robustesse (4)
- 2 pts: code compile sans erreur.
- 1 pt: pas d'implémentation incomplète (retours manquants, comparateur invalide, etc.).
- 1 pt: gestion correcte des cas limites (ex: 0 carte pour le pourcentage).

### 2) Rapport 2 - toutes les cartes (3)
- 2 pts: tri strict par nom croissant.
- 1 pt: la liste interne n'est pas exposée (retour d'une copie).

### 3) Rapport 3 - cartes avec recul (6)
- 2 pts: filtre correct sur les cartes ayant `IEffetDeRecul`.
- 1 pt: les valeurs `0` sont bien conservées.
- 2 pts: tri multicritère correct:
  - recul décroissant
  - puis nom croissant en cas d'égalité
- 1 pt: pas de tri refait à chaque appel si index déjà finalisés.

### 4) Rapport 4 - raretés et filtrage (4)
- 2 pts: liste des raretés sans doublons.
- 2 pts: cartes de la rareté demandée triées alphabétiquement.

### 5) Rapport 5 + encapsulation (3)
- 2 pts: calcul correct du pourcentage `Sort / total * 100`.
- 1 pt: méthodes `rapido*` en lecture sur des structures pré-calculées, retours copiés.

## Erreurs typiques à surveiller (diagnostic pédagogique)
1. Confusion `Comparable` vs `Comparator`.
2. Tri direct de la collection interne (effet de bord).
3. `finaliserIndexation()` laissé vide alors que la consigne demande l'indexation.
4. Tri partiel ou absent dans `rapido4_CarteDeLaRarete`.
5. Calcul de pourcentage placé dans la boucle au lieu d'être calculé à la fin.

## Indices d'incompréhension conceptuelle
1. Raisonnement "si ça marche, je ne touche pas" sur une méthode de contrat (`finaliserIndexation`).
2. Mélange entre logique de préparation (indexation) et logique de restitution (rapports).
3. Manque d'attention au contrat de retour (copie vs référence interne).

## Feedback type à donner à l'élève
- Point fort: séparation globale MVC en place, intentions de tri visibles.
- Axe prioritaire: implémenter une vraie stratégie d'indexation et un tri multicritère correct.
- Objectif suivant: produire des méthodes `rapido*` déterministes, sans effets de bord et sans recalcul inutile.

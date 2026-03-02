# TP2 - Rétrospective
 
## Métriques mesurées
 
### Temps pour implémenter une issue
- **Minimum :** 6h
- **Maximum :** 11h
- **Moyenne :** 8h
 
### Temps pour intégrer une pull request (review + correctifs + merge)
- **Minimum :** 1h
- **Maximum :** 3h
- **Moyenne :** 1h30
 
### Nombre de personnes travaillant sur chaque issue
- **Minimum :** 1 personne
- **Maximum :** 2 personnes
- **Moyenne :** 1 personne
 
### Nombre de personnes qui review chaque pull request
- **Minimum :** 1 personne
- **Maximum :** 1 personne
- **Moyenne :** 1 personne
 
### Nombre d'issues en cours d'implémentation en même temps
- **Minimum :** 2
- **Maximum :** 4
- **Moyenne :** 3
 
### Nombre de pull requests en cours de review en même temps
- **Minimum :** 1
- **Maximum :** 1
- **Moyenne :** 1
 
---
 
## Réflexions
 
### 1. Temps des issues et pull requests
 
**Issues (moyenne 8h) :** Le temps était globalement raisonnable pour ce TP2. Cependant, la variation (6h à 11h) montre que certaines issues étaient mal découpées. Idéalement, nous devrions viser une durée plus uniforme de **4-6 heures par issue** pour faciliter la planification et réduire le risque de blocage.
 
**Pull Requests (moyenne 1h30) :** Le temps de review était correct. Cependant, avoir une seule personne par review crée un goulot d'étranglement. Un temps idéal serait **30min à 1h** avec 2 reviewers pour avoir un feedback plus rapide et diversifié.
 
**Problème identifié :** Une issue de 11h (maximum) est trop longue. Cela bloque le développeur pendant plus d'une journée et retarde l'intégration. Nous devrions **découper les grandes issues** en sous-tâches de 4-6h maximum.
 
---
 
### 2. Lien entre taille et temps
 
**Constat direct :** Plus une issue/PR est grande, plus le temps nécessaire augmente **exponentiellement**, pas linéairement. Une issue deux fois plus grosse prend souvent plus du double du temps à cause de la complexité croissante.
 
**Impact concret observé :**
- **Issues petites (6h)** : Review rapide (~1h), peu de bugs, intégration fluide
- **Issues grandes (11h)** : Review plus longue (~3h), plus de conflits de merge, risque de dérive des objectifs
 
**Effet sur la qualité :**
- **PR petites** : Code review de meilleure qualité (le reviewer peut se concentrer)
- **PR grandes** : Reviewer fatigué, commentaires superficiels, bugs manqués
 
**Conclusion :** Nous devons **limiter la taille des issues à 6h** pour maintenir un flux constant et une qualité de review élevée.
 
---
 
### 3. Améliorations du processus
 
#### a) Découpage des issues en sous-tâches (max 6h)
 
**Problème :** Issues de 11h créent des blocages et retardent l'intégration.
 
**Solution :** Limiter chaque issue à maximum 6 heures et utiliser des sous-tâches (checkboxes) pour les grandes features.
 
**Exemple :** Au lieu de "Implémenter filtrage produits (11h)", découper en :
- Créer ProductFilters (2h)
- Implémenter logique de filtrage dans Repository (2h)
- Ajouter route GET /products (2h)
- Écrire les tests (2h)
 
**Bénéfice attendu :** Réduire le temps moyen des issues de 8h à 5h, permettant des intégrations plus fréquentes.
 
---
 
#### b) Augmenter le nombre de reviewers (1 → 2)
 
**Problème :** 1 seul reviewer crée un goulot d'étranglement et limite la qualité du feedback.
 
**Solution :**
- Exiger 2 approbations avant de merger
- Rotation des reviewers pour partager les connaissances
- Utiliser GitHub CODEOWNERS pour assigner automatiquement
 
**Bénéfice attendu :**
- Feedback plus diversifié
- Détection de bugs améliorée
- Réduction du risque si un reviewer est absent
 
---
 
#### c) Checklist de review standardisée
 
**Problème :** Qualité de review variable, certains aspects oubliés.
 
**Solution :** Créer un template de PR avec checklist incluant :
- Code compile sans erreurs
- Tests unitaires écrits (couverture > 80%)
- Tests d'intégration pour les endpoints
- Conventions respectées
- Exception mappers utilisés
- Pas de code dupliqué
 
**Bénéfice attendu :** Review plus rapide (1h → 30min) et plus complète.
 
---
 
#### d) Limiter le Work In Progress (WIP)
 
**Problème :** 4 issues en même temps crée de la dispersion et des conflits de merge.
 
**Solution :**
- Limiter à maximum 2 issues en cours par personne
- Règle : Finir une issue avant d'en commencer une nouvelle
- Utiliser GitHub Project avec limite WIP
 
**Bénéfice attendu :**
- Moins de conflits de merge
- Concentration améliorée
- Intégrations plus rapides
 
---
 
#### e) Synchronisation quotidienne
 
**Problème :** Manque de communication sur l'avancement, découverte tardive de blocages.
 
**Solution :** Daily stand-up de 10 minutes (ou message Discord) où chacun partage :
1. Ce que j'ai fait hier
2. Ce que je fais aujourd'hui
3. Mes blocages éventuels
 
**Bénéfice attendu :**
- Détection rapide des problèmes
- Coordination améliorée
- Moins de travail en double

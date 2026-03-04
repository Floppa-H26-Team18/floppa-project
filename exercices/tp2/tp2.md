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
 
**Pull Requests (moyenne 1h30) :** Le temps de review reste raisonnable, mais confier chaque PR à un seul reviewer ralentit le processus. Impliquer deux reviewers ponctuellement permettrait de viser une fenêtre de 30min à 1h, tout en apportant un feedback plus rapide et diversifié.
 
---
 
### 2. Lien entre taille et temps
 
**Constat direct :** Plus une issue/PR est grande, plus le temps nécessaire augmente **exponentiellement**, pas linéairement. Une issue deux fois plus grosse prend souvent plus du double du temps à cause de la complexité croissante.
 
**Impact concret observé :**
- **Issues petites (6h)** : Review rapide (1h), peu de bugs, intégration fluide
- **Issues grandes (11h)** : Review plus longue (3h), plus de conflits de merge, risque de dérive des objectifs
 
**Effet sur la qualité :**
- **PR petites** : Code review de meilleure qualité (le reviewer peut se concentrer)
- **PR grandes** : Reviewer fatigué, commentaires superficiels, bugs manqués
 
**Conclusion :** Nous devons **limiter la taille des issues à 6h** pour maintenir un flux constant et une qualité de review élevée.
 
---
 
### 3. Améliorations du processus
 
#### a) Découpage des issues en sous-tâches (max 6h)
 
**Problème :** Issues de 11h créent des blocages et retardent l'intégration.
 
**Solution :** Limiter chaque issue à maximum 6 heures et utiliser des sous-tâches pour les grandes features.
 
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
- Exiger 2 approbations pour les grosses feature avant de merger
- Rotation des reviewers pour partager les connaissances
 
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
 
#### d) Limiter le Work In Progress 
 
**Problème :** 4 issues en même temps crée de la dispersion et des conflits de merge.
 
**Solution :**
- Limiter à maximum 2 issues en cours par personne
- Règle : Finir une issue avant d'en commencer une nouvelle
 
**Bénéfice attendu :**
- Moins de conflits de merge
- Concentration améliorée
- Intégrations plus rapides
 
---
 
#### e) Synchronisation quotidienne
 
**Problème :** Manque de communication sur l'avancement, découverte tardive de blocages.
 
**Solution :** Un petit Daily stand-up de 10 minutes (ou message Discord) où chacun partage :
1. Ce que j'ai fait hier
2. Ce que je fais aujourd'hui
3. Mes blocages éventuels
 
**Bénéfice attendu :**
- Détection rapide des problèmes
- Coordination améliorée
- Moins de travail en double

## Outil de formatage

### Plugin utilisé

**Nom :** Spotless Maven Plugin  
**Version :** 2.43.0  
**Style :** Google Java Format

### Configuration

Le plugin est configuré pour :
- Formater tous les fichiers Java dans `src/main/java` et `src/test/java`
- Utiliser le style Google Java Format
- Retirer les imports inutilisés
- Ordonner les imports (java, javax, org, com, ca.ulaval)
- Ajouter une ligne vide à la fin des fichiers
- Formater le fichier pom.xml

### Commandes

**Vérifier le formatage :**
```bash
mvn spotless:check
```

**Appliquer le formatage automatiquement :**
```bash
mvn spotless:apply
```

### Intégration CI/CD

Le formatage est vérifié automatiquement dans le pipeline CI via la commande `mvn spotless:check`.  
Tout commit qui ne respecte pas le formatage fera échouer le build.

### Diagrammes d'achitecture
**Explication**
Les ressources Jersey SellerResource, ProductResource reçoivent les requêtes HTTP et délèguent la logique aux services. Les services tels que SellerService, ProductService et OfferService appliquent les règles métier et coordonnent les repositories et les mappers. Les repositories (SellerRepository, ProductRepository, OfferRepository) stockent et retrouvent les objets du domaine en mémoire. Les objets du domaine (Seller, Product, Offer) représentent les entités principales de l'application. Les mappers convertissent les objets du domaine en DTOs et vice-versa. Les DTOs représentent les données échangées avec le client.

**Choix d'achitecture**
Nous avons adopté une structure par couches (api, service, domain, dto, repository) car elle sépare les responsabilités de chaque classe et facilite les tests unitaires. Les DTOs et les mappers sont placés dans des packages séparés car ils servent de pont entre la couche API et la couche domaine.

**Problèmes identifiées**
ProductService dépend directement de SellerRepository et OfferService dépend directement de ProductRepository. Un service ne devrait pas accéder au repository d'un autre module il devrait passer par le service correspondant. ProductService devrait dépendre de SellerService et OfferService devrait dépendre de ProductService. De plus, les offres sont stockées à la fois dans Product et dans OfferRepository, ce qui crée deux sources de vérité et un risque d'incohérence. Il faudrait choisir une seule source de vérité pour les offres.

### Déclaration d'utilisation de l'IA
Dans le cadre de ce travail pratique, nous avons eu recours à l’outil d’intelligence artificielle (ChatGPT) afin de nous assister dans le développement de certaines fonctionnalités.
L’utilisation de l’IA a porté sur différents aspects, notamment la création de l’offre, ainsi que sur la compréhension de l’implémentation des tests unitaires des ressources. Pour chacune de ces fonctionnalités, l’IA a été utilisée à la compréhension de certains concepts. Les solutions proposées ont été analysées, adaptées et intégrées de manière à répondre aux exigences du travail pratique.

## Images
- ![Arbre de commit TP2](./images/tp2-commit-tree.png)
- ![Issue 1 du TP2](./images/tp2-issue-1.png)
- ![Issue 2 du TP2](./images/tp2-issue-2.png)
- ![Issue 3 du TP2](./images/tp2-issue-3.png)
- ![Milestone du TP2](./images/tp1-milestone.png)
- ![Pull request 1 – partie 1](./images/tp2-pr-1-partie1.png)
- ![Pull request 1 – partie 2](./images/tp2-pr-1-partie2.png)
- ![Pull request 2 – partie 1](./images/tp2-pr-2-partie1.png)
- ![Pull request 2 – partie 2](./images/tp2-pr-2-partie2.png)
- ![Pull request 3 – partie 1](./images/tp2-pr-3.png)
- ![Vue générale du projet TP2](./images/tp2-project.png)
- ![Diagrammes d'architecture TP2](./images/tp2-diagrammes d'architecture.png)

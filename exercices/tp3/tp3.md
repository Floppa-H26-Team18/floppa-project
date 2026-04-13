# TP3

## Rétrospective — Intégration continue et tests

### Pipeline CI

**1. Avant le CI, combien de temps passiez-vous à tester manuellement ?**

Avant le CI, nous passions environ 30 à 45 minutes par intégration à tester manuellement pour lancer le serveur, tester les routes avec Postman, vérifier que le code des coéquipiers ne brisait pas le nôtre.

**2. Après le CI, combien de temps passez-vous ?**

Après le CI, ces vérifications prennent environ 10 minutes. On pousse le code et le pipeline confirme automatiquement que tout compile et que les tests passent.

**3. Trois points positifs du CI :**

- **Détection rapide des erreurs** : une PR qui brise le build est bloquée avant d'être mergée, ce qui évite de propager des bugs dans la branche principale.
- **Confiance lors des merges** : on merge sans craindre de casser le travail des coéquipiers puisque les tests tournent automatiquement.
- **Gain de temps** : on n'a plus besoin de tester manuellement chaque intégration, ce qui donne du temps pour le développement.

**4. Un élément potentiellement négatif ou risqué :**

Si les tests sont mal écrits ou incomplets, le CI donne une fausse impression de sécurité. Le pipeline passe au vert mais le code contient quand même des bugs non couverts. Donc on pourrait alors faire confiance au CI aveuglément sans vérifier la qualité réelle des tests.

---

### Tests

**1. Proportion de temps code fonctionnel vs tests :**

Au début du TP, nous passions environ 70% du temps sur le code fonctionnel et 30% sur les tests. Cette proportion s'est rééquilibrée vers 50/50 avec le temps, car on comprend mieux comment structurer les tests et on anticipe mieux ce qui doit être testé dès l'écriture du code.

**2. Impact sur le processus :**

L’ajout de tests a légèrement augmenté la charge de travail. Les issues et les pull requests sont devenues un peu plus grandes, car il faut inclure les tests pour chaque fonctionnalité. Cela a aussi demandé un peu plus de planification et de temps d’implémentation. Cependant, cet effort supplémentaire permet de détecter les erreurs plus tôt et de réduire les problèmes lors des intégrations

**3. Plus de confiance en votre code ?**

Oui. Avant les tests, on ne découvrait les bugs qu'en testant manuellement ou quand un coéquipier intégrait son code. Maintenant, les cas limites (paramètres manquants, ressource inexistante, etc.) sont vérifiés automatiquement à chaque changement, ce qui donne une vraie confiance lors des remises.

**4. Trois façons d'améliorer la qualité des tests :**

- Augmenter la couverture des cas limites: tester davantage les cas d'erreur (valeurs nulles, formats invalides, combinaisons inattendues) et pas seulement le chemin.
- Revoir les tests existants régulièrement: à chaque PR, vérifier que les tests existants couvrent toujours bien le comportement attendu après les modifications apportées.
- Rendre les tests plus indépendants et mieux structurés pour qu’ils soient plus fiables et faciles à maintenir. 

---

### Déclaration d'utilisation de l'IA

Dans le cadre de ce TP3, nous avons utilisé l’outil d’intelligence artificielle (ChatGPT) pour nous accompagner dans la réalisation de certaines fonctionnalités ; entre autres le statut de vente, vente d’un produit, ainsi que pour mieux comprendre l’implémentation des tests unitaires/ intégrations. Elle a servi principalement à clarifier certains concepts ainsi que pour le débogage. Les propositions fournies ont été examinées, ajustées et intégrées en respectant les exigences du cours.

---
## Stories

---

### Story 1 — Avis sur les produits et les vendeurs

**En tant qu'** acheteur, je peux donner mon avis sur un produit et un vendeur afin d'aider les autres utilisateurs à faire un choix éclairé.

**Critères de succès :**
- Un utilisateur peut donner une note à un produit
- Un utilisateur peut donner une note à un vendeur
- Un utilisateur peut ajouter un commentaire
- Les avis sont visibles pour les autres utilisateurs
- La note moyenne d'un produit est affichée
- La note moyenne d'un vendeur est affichée

**Requête**

Routes :
- `POST /products/{productId}/reviews`
- `POST /sellers/{sellerId}/reviews`
- `GET /products/{productId}/reviews`
- `GET /sellers/{sellerId}/reviews`

Body (requête POST) :
```json
{
  "rating": 4,
  "comment": "Très bon produit"
}
```

Réponse :
```json
{
  "reviews": [
    {
      "rating": 4,
      "comment": "Très bon produit"
    }
  ],
  "averageRating": 4.0
}
```

---

### Story 2 — Liste des favoris

**En tant qu'** acheteur, je peux enregistrer des produits dans mes favoris afin de les retrouver facilement plus tard.

**Critères de succès :**
- Un utilisateur peut ajouter un produit à ses favoris
- Un utilisateur peut retirer un produit de ses favoris
- Un utilisateur peut consulter sa liste de favoris
- Un produit ne peut apparaître qu'une seule fois dans la liste

**Requête**

Routes :
- `POST /favorites/{productId}`
- `DELETE /favorites/{productId}`
- `GET /favorites`

Réponse :
```json
{
  "favorites": [
    {
      "productId": "123",
      "name": "Produit X"
    }
  ]
}
```

---

### Story 3 — Historique des ventes

**En tant que** vendeur, je peux consulter mes ventes afin d'analyser mes performances.

**Critères de succès :**
- Le vendeur peut voir la liste de ses ventes
- Chaque vente contient le produit, le prix et la date
- Les ventes affichées correspondent uniquement à ce vendeur
- Les nouvelles ventes apparaissent dans la liste

**Requête**

Routes :
- `GET /sellers/{sellerId}/sales`

Réponse :
```json
{
  "sales": [
    {
      "productId": "123",
      "price": 100,
      "date": "2026-03-30"
    }
  ]
}
```

---

### Story 4 — Notification de baisse de prix

**En tant qu'** acheteur, je peux être informé lorsqu'un produit devient moins cher afin de profiter des meilleures offres.

**Critères de succès :**
- Un utilisateur peut suivre un produit
- Une notification est envoyée lorsqu'un prix plus bas apparaît
- La notification contient le produit et le nouveau prix
- Aucune notification n'est envoyée si le prix ne diminue pas

**Requête**

Routes :
- `POST /products/{productId}/follow`
- `GET /notifications`

Réponse :
```json
{
  "notifications": [
    {
      "productId": "123",
      "oldPrice": 120,
      "newPrice": 100
    }
  ]
}
```

---

### Images
![Arbre de commits](./images/tp3-commit-tree.png)

![Diagramme d'architecture](./images/tp3-diagramme_d_architecture.png)

![Issue feature-vendre-un-produit](./images/tp3-issue-1.png)

![Issue feature-offre-sélectionnée](./images/tp3-issue-2.png)

![Issue feature-statut-de-vente](./images/tp3-issue-3.png)

![Milestone TP3](./images/tp3-milestone.png)

![PR Feature vendre un produit - partie 1](./images/tp3-pr-1-partie1.png)

![PR Feature vendre un produit - partie 2](./images/tp3-pr-1-partie2.png)

![PR Feature offre sélectionnée](./images/tp3-pr-2.png)

![PR Requis architecturaux - partie 1](./images/tp3-pr-3-partie1.png)

![PR Requis architecturaux - partie 2](./images/tp3-pr-3-partie2.png)

![Project board Floppa](./images/tp3-project.png)

- ![Vue générale du projet TP3](./images/tp3-project.png)


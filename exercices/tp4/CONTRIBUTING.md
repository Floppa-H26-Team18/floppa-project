# Comment contribuer à Floppa

Merci de l'intérêt que vous portez au projet Floppa !

Ce guide explique comment contribuer de façon efficace et respectueuse.

> Ce guide s'inspire des bonnes pratiques de [opensource.guide](https://opensource.guide/)
> et du [template de contribution de nayafia](https://github.com/nayafia/contributing-template).

---

## Table des matières

1. [Code de conduite](#1-code-de-conduite)
2. [Signaler un bug](#2-signaler-un-bug)
3. [Proposer une nouvelle fonctionnalité](#3-proposer-une-nouvelle-fonctionnalité)
4. [Mettre en place l'environnement de développement](#4-mettre-en-place-lenvironnement-de-développement)
5. [Faire une contribution](#5-faire-une-contribution)
6. [Standards de code](#6-standards-de-code)
7. [Écrire des tests](#7-écrire-des-tests)
8. [Processus de revue](#8-processus-de-revue)

---

## 1. Code de conduite

En contribuant à ce projet, vous acceptez de respecter notre
[Code de Conduite](CODE_OF_CONDUCT.md). Merci de le lire avant de commencer.

---

## 2. Signaler un bug

Avant de créer une issue, vérifiez qu'elle n'existe pas déjà dans la liste des
[issues ouvertes](../../issues).

**Pour signaler un bug, créez une issue en incluant :**

- Une description claire et courte du problème
- Les étapes pour reproduire le bug (étape 1, étape 2, etc.)
- Ce que vous attendiez comme résultat
- Ce qui s'est passé à la place
- Les messages d'erreur ou les logs pertinents
- Votre environnement : système d'exploitation, version de Java, version de Docker

**Exemple de bonne issue :**
```
Titre : L'API retourne 500 quand on crée un vendeur sans numéro de téléphone

Étapes pour reproduire :
1. Envoyer un POST /sellers sans le champ "phone"
2. Observer la réponse

Résultat attendu : 400 Bad Request avec un message d'erreur clair
Résultat obtenu : 500 Internal Server Error

Logs : NullPointerException dans SellerService.java ligne 42
```

---

## 3. Proposer une nouvelle fonctionnalité

Avant de commencer à coder une nouvelle fonctionnalité, ouvrez d'abord une issue
pour en discuter avec l'équipe.

Cela évite de travailler longtemps sur quelque chose qui ne sera finalement pas
accepté. Ce qui serait frustrant pour tout le monde.

**Dans votre issue, expliquez :**

- Quel problème votre fonctionnalité résout
- Comment vous pensez l'implémenter
- Les alternatives que vous avez envisagées

Attendez une réponse de l'équipe avant de commencer le développement.

---

## 4. Mettre en place l'environnement de développement

### Ce dont vous avez besoin

- **Java 21** ou plus récent
- **Maven 3.9** ou plus récent
- **Docker** (requis pour les tests d'intégration avec TestContainers)
- Un IDE Java (IntelliJ IDEA recommandé)

### Installation

```bash
# 1. Forker le projet sur GitHub, puis cloner votre fork
git clone https://github.com/<votre-username>/floppa.git
cd floppa

# 2. Compiler le projet
mvn clean compile

# 3. Lancer les tests pour vérifier que tout fonctionne
mvn test
```

### Lancer l'application

```bash
mvn exec:java
```

L'API sera disponible à l'adresse : `http://localhost:8080/`

---

## 5. Faire une contribution

Voici les étapes à suivre pour soumettre une contribution.

### Étape 1 — Créer une branche

Ne travaillez jamais directement sur `main`. Créez toujours une nouvelle branche :

```bash
# Pour une nouvelle fonctionnalité
git checkout -b feat/nom-de-la-fonctionnalite

# Pour corriger un bug
git checkout -b fix/description-du-bug

# Pour du refactoring
git checkout -b refactor/description

# Pour de la documentation
git checkout -b docs/description
```

### Étape 2 — Développer

- Suivez les [standards de code](#6-standards-de-code)
- Ajoutez des tests pour chaque changement (voir [Écrire des tests](#7-écrire-des-tests))
- Vérifiez régulièrement que tout compile et que les tests passent :

```bash
mvn test
```

### Étape 3 — Rédiger des commits clairs

Utilisez la convention [Conventional Commits](https://www.conventionalcommits.org/fr/) :

```
<type>: <description courte en français ou en anglais>
```

**Types disponibles :**

| Type | Quand l'utiliser |
|---|---|
| `feat` | Ajout d'une nouvelle fonctionnalité |
| `fix` | Correction d'un bug |
| `refactor` | Amélioration du code sans changer son comportement |
| `test` | Ajout ou modification de tests |
| `docs` | Modification de la documentation |
| `chore` | Tâches de maintenance (dépendances, config, etc.) |

**Exemples :**

```bash
git commit -m "feat: ajouter la pagination des offres"
git commit -m "fix: corriger la sérialisation de selectedOffer"
git commit -m "test: ajouter les tests d'intégration pour BuyerRepository"
git commit -m "docs: mettre à jour le README avec les commandes Docker"
```

### Étape 4 — Ouvrir une Pull Request

1. Poussez votre branche : `git push origin feat/ma-fonctionnalite`
2. Ouvrez une Pull Request sur GitHub
3. Remplissez la description en expliquant clairement ce que vous avez fait
4. Référencez l'issue associée : écrivez `Closes #42` dans la description
5. Attendez la revue de l'équipe

> **Conseil :** Vous pouvez ouvrir une PR en mode **Draft** (brouillon) dès le début
> pour partager votre travail et recevoir des retours avant de terminer.

---

## 6. Standards de code

### Formatage automatique avec Spotless

Avant chaque commit, vérifiez et corrigez le formatage :

```bash
# Vérifier le formatage
mvn spotless:check

# Corriger automatiquement
mvn spotless:apply
```

Toute PR avec un problème de formatage sera refusée par le pipeline CI.

### Règles générales

- Indentation : **4 espaces**
- Longueur maximale de ligne : **120 caractères**
- Nommage en **anglais** pour le code (variables, méthodes, classes)
- Commentaires Javadoc obligatoires sur les **interfaces publiques**

### Respecter l'architecture en couches

Le projet est divisé en quatre couches. Respectez cette structure à tout moment :

```
api/              → Points d'entrée REST (ressources JAX-RS), DTOs, Mappers
application/      → Services métier (cas d'utilisation)
domain/           → Entités, interfaces des repositories, exceptions métier
infrastructure/   → Implémentations des repositories (MongoDB, in-memory)
```

**Règles importantes :**

- La couche `domain` ne doit **jamais** dépendre des autres couches
- Le sens des dépendances est : `api → application → domain ← infrastructure`
- Ne mélangez pas la logique métier avec la couche infrastructure

---

## 7. Écrire des tests

Les tests sont obligatoires pour toute contribution. Le projet utilise **JUnit 5**,
**Mockito** et **TestContainers** (Docker requis).

### Lancer les tests

```bash
# Tous les tests (unitaires + intégration)
mvn verify

# Tests unitaires seulement
mvn test

# Tests d'intégration seulement
mvn failsafe:integration-test
```

### Convention de nommage : given / when / then

Nommez vos tests selon ce format :

```
given<Contexte>_when<Action>_then<Résultat>
```

**Exemples :**

```java
@Test
void givenValidSeller_whenCreatingSeller_thenSellerIsPersisted() { ... }

@Test
void givenNonExistentId_whenGettingSeller_thenNotFoundExceptionIsThrown() { ... }

@Test
void givenInvalidEmail_whenCreatingSeller_thenBadRequestIsReturned() { ... }
```

### Ce que chaque test doit couvrir

- Le **cas normal**: ça fonctionne comme prévu
- Les **cas d'erreur**: données invalides, ressource introuvable, etc.

---

## 8. Processus de revue

Toute Pull Request doit être approuvée par **au moins un membre de l'équipe**
avant d'être fusionnée dans `main`.

### Ce que nous vérifions

- Le code respecte l'architecture en couches
- Les tests sont présents, pertinents et passent tous
- Le code est lisible et bien nommé
- Aucun secret n'est commité (clé API, mot de passe, etc.)
- Le pipeline CI est entièrement vert
- Le formatage Spotless est respecté

### Si des changements sont demandés

Répondez aux commentaires et poussez les corrections sur la même branche.
La PR se mettra à jour automatiquement.

Si vous ne comprenez pas un commentaire, demandez des précisions directement
dans la PR.

---

*Ce guide est lui-même open source. Si vous trouvez quelque chose à améliorer,
n'hésitez pas à ouvrir une issue ou une PR !*

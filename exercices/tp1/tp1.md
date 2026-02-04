# TP1

TP1 - Conventions de développement

## Convention de commits

Notre convention de commits s'inspire de Conventional Commits
Format des commits

Structure : "type: description courte"

Règles de nommage

- Langue : Anglais
- Longueur : Description concise

Quoi et quand commiter ?

Quoi commiter :
- Une unité de travail logique et cohérente
- Du code fonctionnel et testé
- Des modifications liées à un issue

Quand commiter :
- Après avoir complété une fonctionnalité ou une sous-tâche
- Avant de changer de contexte de travail
- À la fin de chaque session de développement

À éviter :
- Commits trop volumineux mélangeant plusieurs fonctionnalités
- Code non testé ou cassé

---

## Stratégie de branchage

Notre stratégie s'inspire de **Git Flow** 

Branches principales:
`main`: Code de production stable et déployable. Représente l'état officiel du projet pouvant être remis
`dev`: Branche d'intégration où tous les développements sont fusionnés avant la production


Branches de support
`architecture`: Base commune contenant la structure initiale des packages. Point de départ pour les développeurs.
`feature-<nom-feature>`: Branches temporaires pour développer de nouvelles fonctionnalités.

Quand créer une nouvelle branche ?

Créer une branche feature lorsque :
- On commence à développer une nouvelle fonctionnalité
- On travaille sur une user story ou une issue spécifique
- On effectue une tâche qui prendra plusieurs commits

Convention de nommage:
- Format : `feature-<nom-descriptif>`
- Nom en minuscules avec tirets
- Description claire et concise de la fonctionnalité


Workflow de développement

1. La branche `architecture` est mergée dans `dev` (une seule fois au début)
2. Chaque développeur crée sa branche feature depuis `dev` (ou `architecture` si applicable)
3. Le développeur travaille sur sa fonctionnalité avec des commits réguliers
4. Une fois la feature complétée et testée, création d'une **pull request vers `dev`**
5. Revue de code par l'équipe (la personne assignée)
6. Après validation, la feature est mergée dans `dev`
7. La branche `dev` est mergée dans `main`

Quand faire une merge request ?

Créer une merge request lorsque:
- Votre fonctionnalité est complète et fonctionnelle
- Tous les tests passent
- On revoit le code

Branche cible: Toujours vers `dev` (jamais directement vers `main`)

Règles:

- Ne jamais commit directement sur `main` ou `dev`
- Toujours passer par une merge request
- Une fonctionnalité = une branche
- Supprimer les branches feature après merge réussi
- Garder les branches à jour avec `dev` régulièrement

## Déclaration de l'utilisation de l'IA

L'outil Chatgpt a été utilisé pour généré l'expression régulière regex pour valider l'email dans Validator.java pour le feature Création Vendeur.

--

## Images

- ![Arbre des commits du TP1](./images/tp1-commit-tree.png)
- ![Issue 1 du TP1](./images/tp1-issue-1.png)
- ![Issue 2 du TP1](./images/tp1-issue-2.png)
- ![Issue 3 du TP1](./images/tp1-issue-3.png)
- ![Milestone du TP1](./images/tp1-milestone.png)
- ![Pull request 1 – partie 1](./images/tp1-pr-1-partie1.png)
- ![Pull request 1 – partie 2](./images/tp1-pr-1-partie2.png)
- ![Pull request 2 – partie 1](./images/tp1-pr-2-partie1.png)
- ![Pull request 2 – partie 2](./images/tp1-pr-2-partie2.png)
- ![Pull request 3 – partie 1](./images/tp1-pr-3-partie1.png)
- ![Pull request 3 – partie 2](./images/tp1-pr-3-partie2.png)
- ![Vue générale du projet TP1](./images/tp1-project.png)

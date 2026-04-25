# Rétrospective finale

## Question 1

### Problématique 1 : Les tests étaient écrits après le code plutôt qu'en même temps

Dans notre façon de travailler, on écrivait d'abord le code entièrement, puis on revenait écrire les tests seulement juste avant de faire le pull request. Le problème avec cette approche, c'est qu'on découvrait les bugs tardivement, alors qu'on pensait avoir déjà terminé. Ça obligeait à revenir corriger du code qu'on croyait réglé, ce qui prenait du temps inutilement et créait du stress en fin de sprint.

**Plan A :** Adopter l'approche TDD suggéré au cours. Cela force à bien réfléchir au comportement attendu dès le départ, et les bugs sont détectés immédiatement pendant le développement plutôt qu'à la toute fin.

**Plan B :** S'imposer une règle d'équipe simple : une fonctionnalité n'est considérée "terminée" que lorsque son test est aussi écrit. Ça évite de remettre les tests à plus tard et de vite les écrire juste avant le pull request.



### Problématique 2 : Les dépendances entre les tâches n'étaient pas toujours bien gérées

Certaines parties du code dépendaient d'autres qui n'étaient pas encore disponibles. Quand ce n'était pas communiqué à l'avance, des membres de l'équipe se retrouvaient bloqués sans pouvoir avancer, ce qui ralentissait tout le monde.

**Plan A :** Pousser le code plus régulièrement sur le dépôt, même si ce n'est pas encore terminé, afin que les coéquipiers puissent voir l'avancement et anticiper les dépendances. Des commits fréquents permettent d'avoir une meilleure visibilité sur ce qui est disponible ou non.

**Plan B :** Informer activement son coéquipier dès qu'une tâche dont il dépend est en cours ou terminée.

## Question 2

Pour intégrer les nouveaux outils, on a suivi plusieurs étapes. On commençait par consulter la documentation officielle et les tutoriels disponibles en ligne pour comprendre les concepts de base. Les explications du professeur en classe ont aussi été très utiles pour saisir les grandes lignes avant de se lancer. En complément, on a utilisé des outils d'intelligence artificielle pour clarifier certains concepts plus difficiles à comprendre et pour déboguer plus rapidement.

Une fois les bases comprises, on intégrait les outils progressivement dans le projet, étape par étape, plutôt que de tout intégrer d'un coup. Quand des bogues apparaissaient, on relisait les messages d'erreur attentivement, on cherchait à reproduire le problème de façon isolée, et on testait des solutions une à la fois.

Pour valider l'intégration des outils, on utilisait principalement des tests unitaires et d'intégration, ce qui nous permettait de s'assurer que chaque outil fonctionnait correctement avant de continuer.

Ce qu'on a appris grâce à cette démarche :
- L'importance de comprendre l'architecture en couches et de respecter la séparation des responsabilités.
- L'utilisation d'outils modernes comme Docker, TestContainers et MongoDB dans un contexte de développement réel.
- La valeur d'une intégration progressive : mieux vaut tester petit à petit que tout intégrer à la dernière minute.

## Question 3

1. La mise en place d'une architecture en couches bien structurée. On a réussi à maintenir une séparation claire entre la couche API, la couche Application, la couche Domain et la couche Infrastructure tout au long du projet. C'était un défi constant, mais ça a rendu le code beaucoup plus lisible, maintenable et facile à faire évoluer.

2. L'écriture de tests solides, notamment les tests abstraits partagés. On a mis en place une classe de tests abstraite réutilisable pour valider à la fois le repository InMemory et le repository MongoDB. C'était une solution élégante qui évitait la duplication de code et garantissait que les deux implémentations se comportaient de la même manière.

3. La résolution des problèmes techniques liés à l'environnement. On a fait face à des défis complexes de configuration avec Docker et TestContainers, et on a réussi à les régler de façon méthodique. Ces obstacles nous ont appris à déboguer avec rigueur et à ne pas abandonner face à des erreurs difficiles à comprendre au premier abord.

## Question 4

Voici quelques conseils qu'on aurait aimé recevoir au début du projet :

- Bien comprendre l'architecture demandée dès le début.
- Tester son code régulièrement et ne pas attendre la fin pour tout vérifier. Plus on attend, plus les bugs s'accumulent et deviennent difficiles à isoler.
- Ne pas remettre le travail à la dernière minute. Déposer tôt permet d'avoir le temps de corriger les problèmes imprévus sans pression.
- Être ouvert aux critiques** de ses coéquipiers. Les révisions de code sont une opportunité d'apprendre, pas une attaque personnelle.
- Prendre le temps de comprendre les outils avant de les utiliser.** Lire la documentation de base de Docker, TestContainers ou MongoDB avant de les intégrer évite beaucoup de confusion et de temps perdu.

## Question 5

**1. L'architecture en couches et la séparation des responsabilités**
Apprendre à bien organiser un projet en couches distinctes (API, Application, Domain, Infrastructure) est une compétence directement transférable à n'importe quel projet backend, peu importe le langage ou le framework utilisé. Cette façon de structurer le code le rend plus facile à tester, à modifier et à comprendre, ce qui est essentiel en milieu professionnel.

**2. L'utilisation d'outils modernes du développement logiciel**
Ce projet nous a exposés à des outils très utilisés dans l'industrie : Docker pour la conteneurisation, GitHub Actions pour l'intégration continue, MongoDB comme base de données NoSQL, et TestContainers pour les tests d'intégration. Savoir comment ces outils fonctionnent et comment les intégrer dans un projet est un atout concret pour notre carrière.


# Open Source

---
## 1. Trois avantages de contribuer à l'open source en tant qu'entreprise

### Avantage 1: Améliorer la qualité du code grâce à la communauté

Quand une entreprise rend son code public, des milliers de personnes peuvent le lire,
trouver des bugs et suggérer des améliorations. C'est beaucoup plus efficace que de
tout faire vérifier en interne.

Selon le guide *How to Contribute to Open Source* (opensource.guide), tout le travail
open source est public par définition. Cela pousse l'équipe à écrire un code plus
propre et mieux documenté, ce qui profite autant à l'entreprise qu'aux utilisateurs
du projet.

### Avantage 2: Réduire les coûts en partageant le travail

Maintenir un logiciel coûte cher en temps et en argent. Quand un projet est open source,
des contributeurs externes peuvent corriger des bugs, ajouter des fonctionnalités et
mettre à jour la documentation, sans que l'entreprise ait à tout payer.

Le guide *Starting an Open Source Project* explique que l'open source abaisse les
barrières à la collaboration, permettant aux projets de s'améliorer et de se diffuser
rapidement. Tout le monde en profite : l'entreprise économise des ressources, et les
utilisateurs bénéficient d'un meilleur logiciel.

### Avantage 3: Attirer des talents et améliorer la réputation

Les développeurs aiment travailler sur des projets visibles et reconnus. Une entreprise
qui contribue activement à l'open source montre qu'elle a de l'expertise et une culture
ouverte, ce qui attire des candidats de qualité.

Comme le précise le guide *How to Contribute to Open Source*, contribuer à l'open source
permet de construire des artefacts publics qui démontrent ce que l'on sait faire. Pour
une entreprise, c'est une vitrine technique gratuite et crédible.


## 2. Trois défis liés à la mise en place d'un projet open source

### Défi 1: Le risque d'épuisement des mainteneurs

Maintenir un projet open source demande beaucoup plus que du code. Il faut répondre aux
questions, réviser les contributions, gérer les conflits et garder la documentation à
jour. Sans organisation et sans limites claires, l'équipe peut rapidement se retrouver
débordée.

Le guide *Best Practices for Maintainers* montre que le mainteneur peut avoir un burnout, ce qui est un problème fréquent. Il recommande de bien documenter les processus et d'établir des attentes réalistes dès le départ pour éviter ce problème.

### Défi 2: Garder une vision cohérente du projet

Quand n'importe qui peut proposer des modifications, il devient difficile de maintenir
une direction claire. Des contributeurs peuvent proposer des changements qui ne
correspondent pas à l'objectif du projet, ce qui crée des conflits et une perte de
cohérence.

Le guide *Leadership and Governance* explique que sans modèle de gouvernance défini
(qui décide quoi, comment et selon quels critères), le projet peut partir dans tous
les sens. Il recommande de documenter les rôles et les processus de décision, idéalement
dans un fichier `GOVERNANCE.md`.

### Défi 3: Les risques légaux liés aux licences et aux secrets

Rendre un projet public expose potentiellement des informations sensibles : clés API,
mots de passe, logique métier propriétaire. De plus, sans licence explicite, personne
ne peut légalement utiliser ou modifier le code, même s'il est visible sur GitHub.

Le guide *The Legal Side of Open Source* rappelle que tout code est protégé par le droit
d'auteur par défaut. Il faut donc choisir une licence adaptée, vérifier la compatibilité
avec les dépendances utilisées, et s'assurer qu'aucun secret n'est présent dans
l'historique Git avant de publier.

## 3. Une entreprise qui contribue activement à l'open source

### Canonical (Linux)

Canonical développe et maintient Ubuntu, l'une des distributions Linux les plus
utilisées au monde, et contribue activement à des projets comme le noyau Linux,
GNOME et cloud-init.

Cette stratégie lui est bénéfique de plusieurs façons :

- **Modèle d'affaires durable** : Canonical offre le système gratuitement, mais
  génère des revenus grâce au support entreprise, aux abonnements Ubuntu Pro et
  aux services cloud. Comme le décrit le guide *Starting an Open Source Project*,
  "free of charge" n'est pas la définition de l'open source. On peut très bien
  monétiser autour d'un projet libre.

- **Réduction des coûts de développement** : Des milliers de contributeurs
  externes améliorent Ubuntu et les projets associés, sans que Canonical ait à
  tout financer. C'est exactement ce que décrit le guide *How to Contribute to
  Open Source* : la communauté prend en charge une partie du travail.

- **Crédibilité et adoption mondiale** : En étant à l'origine d'Ubuntu, Canonical
  est devenue une référence dans l'industrie, ce qui lui permet d'attirer des
  clients entreprises et des partenariats avec AWS, Microsoft Azure et Google Cloud.

## 4. CODE_OF_CONDUCT.md: Source et justification

**Modèle utilisé** : [Contributor Covenant v2.1](https://www.contributor-covenant.org/version/2/1/code_of_conduct/)

**Pourquoi ce choix** :

Le guide *Your Code of Conduct* (opensource.guide) recommande explicitement d'utiliser
du « prior art » (des modèles existants éprouvés) plutôt que de tout rédiger soi-même.
Le Contributor Covenant est le standard utilisé par plus de 40 000 projets open source,
dont Kubernetes, Rails et Swift.

Il répond aux quatre critères essentiels identifiés dans le guide :
- Où le code s'applique (issues, pull requests, événements)
- À qui il s'applique (contributeurs et mainteneurs)
- Ce qui se passe en cas de violation
- Comment signaler un problème

Son adoption large facilite aussi la contribution de personnes déjà familières avec
ce code dans d'autres projets.

## 5. LICENSE: Choix et justification

**Licence choisie** : MIT License

**Trois raisons principales :**

**Raison 1: Permissivité maximale pour favoriser l'adoption**

La licence MIT permet à quiconque d'utiliser, modifier, copier et redistribuer le code
librement, avec une seule condition : conserver l'avis de droit d'auteur. Comme le
précise le guide *The Legal Side of Open Source*, la MIT est décrite comme le bon
choix par défaut pour « partir d'une page blanche ». Elle maximise les chances que
Floppa soit adopté et réutilisé par la communauté.

**Raison 2: Compatibilité avec les dépendances du projet**

Le guide légal explique que les licences permissives (MIT, Apache 2.0, BSD) permettent
de choisir librement la licence de son projet. Les bibliothèques utilisées dans Floppa
(Jersey, Morphia) étant sous licences permissives, la MIT est entièrement compatible.
Une licence copyleft comme la GPL aurait pu créer des conflits légaux avec ces dépendances.

**Raison 3: Simplicité et flexibilité pour l'avenir**

La MIT est courte (une seule page), facile à comprendre sans formation juridique, et
reconnue dans le monde entier. De plus, selon le guide *The Legal Side of Open Source*,
utiliser une licence permissive dès le départ facilite un éventuel changement de licence
plus tard, car les détenteurs du droit d'auteur ont implicitement donné leur accord.
Une licence copyleft aurait rendu tout changement futur beaucoup plus complexe.

## 6. CONTRIBUTING.md: Source et justification

**Sources utilisées** :
- [How to Contribute to Open Source](https://opensource.guide/how-to-contribute/)
- [Best Practices for Maintainers](https://opensource.guide/best-practices/)
- [Contributing template de nayafia](https://github.com/nayafia/contributing-template)

**Pourquoi ces sources** :

Le guide *Starting an Open Source Project* recommande de lier le fichier
CONTRIBUTING depuis le README pour qu'il soit facilement trouvable, et d'y préciser
les exigences techniques (tests, formatage).

Le guide *Best Practices for Maintainers* insiste sur l'importance d'être proactif dans
la documentation des processus : demander d'ouvrir une issue avant de commencer à coder,
par exemple, évite que des contributeurs investissent beaucoup de temps sur une
contribution qui ne sera pas acceptée.

Le template de nayafia est un modèle éprouvé et largement utilisé, qui couvre tous les
aspects essentiels. Il a été adapté au contexte spécifique de Floppa (Java, Maven,
architecture en couches, conventions de l'équipe).

---
## Sécurité logicielle
Les outils d'analyse utilisés sont: Dependabot et OWASP Dependency-Check.

### OWASP Dependency-Check et Snyk

Nous avons utiliser OWASP Dependency-Check et Snyk. OWASP Dependency-Check n'arrivait pas a trouvé de vulnérabilité mais avec Snyk on en a trouvé.

#### OWASP
OWASP Dependency-Check analyse les dépendances directes et transitives du projet via le plugin Maven. Il s'exécute automatiquement à chaque push sur toutes les branches.

![Description](./images/tp4-rapport-securite-OWASP-Dependency-Check.png)

### Snyk
Snyk a détecté **7 vulnérabilités HIGH** dans l'image Docker de base (`amazoncorretto:21`). Ces vulnérabilités concernent des librairies système incluses dans l'image (libnghttp2, python).
![Description](./images/tp4-Snyk-Rapport.png)

![Description](./images/tp4-Snyk-details.png)

## Vers des pratiques plus sécurisées

### Pratique 1:  Sécurité dans le pipeline CI/CD (CI/CD/CS)

Le CI/CD/CS consiste à automatiser les vérifications de sécurité à chaque commit, sans intervention manuelle.

Dans Floppa, le fichier `.github/workflows/security.yml` lance OWASP Dependency-Check automatiquement à chaque push sur toutes les branches. Si une dépendance vulnérable est ajoutée, l'équipe est avertie immédiatement.

**Avantages :** détection des failles, aucune action manuelle requise, rapports archivés automatiquement.

### Pratique 2: Surveiller les dépendances externes (Software Supply Chain Security)

Chaque librairie externe utilisée dans le projet peut contenir des vulnérabilités. La faille Log4Shell (2021) a montré à quel point ce risque est réel.

Dans Floppa, nous fixons les versions dans le `pom.xml` pour éviter les mises à jour silencieuses, et **Dependabot** surveille les dépendances en continu avec des alertes CVE automatiques.

**Avantages :** visibilité complète sur les librairies, réaction rapide lors d'une nouvelle CVE.

### Pratique 3: Sécurité dès la conception (SSDLC)

Le SSDLC (Secure Software Development Life Cycle) consiste à penser à la sécurité à chaque étape du développement.

Dans Floppa, cela se traduit par :
- La **validation des entrées** dans la couche Domain (nom, email, prix, etc.)
- Les **ExceptionMapper** qui retournent des erreurs standardisées sans exposer les détails techniques internes
- L'**architecture en 4 couches** qui empêche tout accès direct à la base de données depuis l'API

**Avantages :** moins de vulnérabilités introduites, conformité avec OWASP Top 10.

---

## Monitoring d'erreurs: Sentry

Nous avons intégré **Sentry** pour détecter et rapporter les erreurs non gérées de l'application en production.

### Configuration

La dépendance Sentry a été ajoutée directement dans le pom.xml:

```xml
<dependency>
    <groupId>io.sentry</groupId>
    <artifactId>sentry</artifactId>
    <version>7.14.0</version>
</dependency>
```

Sentry est initialisé au démarrage de l'application via la variable d'environnement `SENTRY_DSN`. Si la variable n'est pas définie, l'application démarre normalement sans Sentry.

```java
private static void initSentry() {
    String dsn = System.getenv("SENTRY_DSN");
    if (dsn != null && !dsn.isBlank()) {
        Sentry.init(options -> {
            options.setDsn(dsn);
            options.setTracesSampleRate(1.0);
        });
    }
}
```

### Capture des erreurs

Un SentryExceptionMapper a été ajouté pour capturer toutes les erreurs non gérées, tout en ignorant les erreurs générées automatiquement par Jersey (404, 405, etc.) :

```java
@Provider
public class SentryExceptionMapper implements ExceptionMapper<Throwable> {
    @Override
    public Response toResponse(Throwable exception) {
        if (exception instanceof WebApplicationException) {
            return ((WebApplicationException) exception).getResponse();
        }
        Sentry.captureException(exception);
        return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
            .entity(new ErrorResponse("INTERNAL_ERROR", "Il y a une erreur interne."))
            .build();
    }
}
```
### Rapport sommaire: Sentry Issues

![Description](./images/tp4-monitoring-erreur-rapport.png)

### Rapport détaillé: Sentry Issue

![Description](./images/tp4-monitoring-erreur-details.png)

## Diagramme d'architecture

![Diagramme d'architecture TP4](./images/tp4-diagramme-architecture.png)

---

### SonarCloud

![Diagramme d'architecture TP4](./images/tp4-SonarCloud-Analysis-Rapport.png)

![Diagramme d'architecture TP4](./images/tp4-SonarCloud-Sommaire-details.png)

---

## Tableau de bord

![Tableau de bord Floppa](./images/tp4-project.png)

---

### Issues

#### Historique des ventes

![Issue feature-historique-des-ventes](./images/tp4-issue-2.png)

#### Avis sur les vendeur et produit

![Issue feature-avis-sur-vendeur](./images/tp4-issue-1.png)

---

### Pull Requests

#### Feature/product reviews

![Pull Request feature product reviews](./images/tp4-pr-1.png)

#### Feature seller reviews

![Pull Request feature seller reviews partie 1](./images/tp4-pr2-partie1.png)

![Pull Request feature seller reviews partie 2](./images/tp4-pr2-partie2.png)

![Pull Request feature seller reviews partie 2](./images/tp4-pr-3.png)

### Milestone

![Pull Request feature seller reviews partie 2](./images/tp4-milestone.png)

---

## Réponse à l'utilisation d'IA

### 1- Avez-vous utilisé l'IA ?

Oui, nous avons utilisé ChatGPT principalement pour : la compréhension de code, la correction de bogues et l'écriture de tests.

### 2- Avantages

Le principal avantage a été l'accélération du développement, particulièrement pour les tâches répétitives et la découverte de nouvelles technologies. L'IA nous a fait gagner un temps considérable en proposant des solutions immédiates aux bogues rencontrés.

### 3- Risques

- **Dette technique** : les solutions proposées fonctionnent parfois mais sont mal architecturées.
- **Hors contexte** : l'IA peut suggérer des classes ou des packages qui ne correspondent pas à nos exigences techniques ou à l'architecture du projet.

### 4- L'IA remplace-t-elle le développeur ?

Non, absolument pas. L'IA est un outil d'assistance, pas un remplaçant.

L'IA améliore la productivité des développeurs sans les remplacer. Les développeurs restent essentiels pour valider le code, concevoir une architecture cohérente, prendre des décisions techniques et maintenir les systèmes. L'IA ne comprend pas pleinement le contexte métier et gère mal les problèmes complexes. Elle accélère le travail, mais l'expertise du développeur demeure indispensable.

# Floppa

[![CI Pipeline](https://github.com/Floppa-H26-Team18/floppa-project/actions/workflows/CI.yml/badge.svg)](https://github.com/Floppa-H26-Team18/floppa-project/actions/workflows/CI.yml)
[![CD Pipeline](https://github.com/Floppa-H26-Team18/floppa-project/actions/workflows/CD.yml/badge.svg)](https://github.com/Floppa-H26-Team18/floppa-project/actions/workflows/CD.yml)
[![Security Analysis](https://github.com/Floppa-H26-Team18/floppa-project/actions/workflows/security.yml/badge.svg)](https://github.com/Floppa-H26-Team18/floppa-project/actions/workflows/security.yml)

## Description

Floppa est une API REST de marketplace permettant à des vendeurs de publier des produits, de recevoir des offres d'acheteurs et de conclure des ventes. Les acheteurs peuvent laisser des avis sur les produits et les vendeurs.

## Open Source

- [Licence](./exercices/tp4/LICENSE)
- [Code de conduite](./exercices/tp4/CODE_OF_CONDUCT.md)
- [Guide de contribution](./exercices/tp4/CONTRIBUTING.md)

## Requis

- Java 21
- Maven 3.x

## Commandes

### Compilation

```
mvn compile
```

### Exécution

```
mvn exec:java
```

### Exécution avec MongoDB

```
export MONGO_CLUSTER_URL=<votre-url-mongodb>
export MONGO_DATABASE=<nom-de-la-base>
mvn exec:java -Dpersistence=mongo
```

### Tests

```
mvn test
```

### Formatage

```
mvn spotless:apply
```

## Monitoring d'erreurs (Sentry)

Pour activer Sentry, définir la variable d'environnement avant de démarrer l'application :

```
export SENTRY_DSN=<votre-dsn-sentry>
mvn exec:java
```

Si `SENTRY_DSN` n'est pas définie, l'application démarre normalement sans Sentry.
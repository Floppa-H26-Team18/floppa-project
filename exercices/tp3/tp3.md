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

Dans le cadre de ce travail pratique, nous avons eu recours à l’outil d’intelligence artificielle (ChatGPT) afin de nous assister dans le développement de certaines fonctionnalités. L’utilisation de l’IA a porté sur différents aspects tel que la compréhension de l’implémentation de certains tests. Pour chacune de ces fonctionnalités, l’IA a été utilisée à la compréhension de certains concepts. Les solutions proposées ont été analysées, adaptées et intégrées de manière à répondre aux exigences du travail pratique.

---

### Images

- ![Feature vendre un produit](./images/tp3-issue-1.png)

- ![Feature statut de vente](./images/tp3-issue-2.png)

- ![Feature offre sélectionnée](./images/tp3-issue-3.png)

- ![Pull request 1 – partie 1](./images/tp3-pr-1-partie1.png)

- ![Pull request 1 – partie 2](./images/tp3-pr-1-partie2.png)

- ![Pull request 2](./images/tp2-pr-2.png)

- ![Vue générale du projet TP3](./images/tp3-project.png)


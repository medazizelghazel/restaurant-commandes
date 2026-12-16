# restaurant-commandes

Application console de gestion des commandes d'un restaurant : carte et menus composés,
commande par table, calcul de l'addition selon une politique de tarif, suivi du cycle de vie
de la commande jusqu'au paiement.

Projet d'examen — POO Avancée & Design Patterns, IT Business School, 1re année Cycle Ingénieur.
Auteur : [Votre nom]

## Périmètre (v1)

1. Gérer la carte : plats et menus composables.
2. Prendre une commande pour une table.
3. Calculer l'addition (tarif normal, happy hour, fidélité) et payer.
4. Suivre la commande : créée, en préparation, servie, payée, annulée, avec notification.

## Prérequis

- JDK 25
- Maven 3.9+
- JUnit 5 (téléchargé automatiquement par Maven)

## Compiler, lancer, tester

```bash
mvn compile
mvn test
java -cp target/classes restaurant.Main            # tarif normal
java -cp target/classes restaurant.Main happy      # happy hour
java -cp target/classes restaurant.Main fidelite   # fidélité
```

Les tests JUnit sont dans `src/test/java/restaurant` (22 tests, à vérifier avec `mvn test`).

## Architecture

- **`Main`** : seul endroit qui fait les `new` des implémentations. Il choisit la politique de
  tarif, construit le service et injecte ses dépendances par le constructeur.
- **Cœur métier** : `CommandeService` ne connaît que des interfaces (`PolitiqueTarif`,
  `Notificateur`) et une horloge injectée (`Supplier<LocalTime>`).
- **Interfaces = points de variation** : `ElementCarte`, `PolitiqueTarif`, `EtatCommande`,
  `Notificateur`.
- **Tests** : des doublures en lambda (faux notificateur, horloge fixe), sans vraie console
  ni vraie horloge.
- ![Diagramme de classes](docs/uml.png)
- ![Cas d'usage](docs/usecases.png)
- ![Cycle de vie](docs/etats.png)
- ![Séquence de paiement](docs/sequence-paiement.png)



## Fiches des patterns

### 1. Composite — `ElementCarte`, `Plat`, `Menu` (structurel)

- **Ce que j'ai fait** : `Plat` (feuille) et `Menu` (composite) implémentent `ElementCarte`.
  Un menu peut contenir des plats ou d'autres menus, et `prix()` se calcule récursivement.
- **Pourquoi** : le restaurant propose des formules composées (entrée + plat, plat + dessert,
  menu complet). Le client appelle `prix()` de la même façon pour un plat ou un menu,
  sans `instanceof`.
- **Ce que ça coûte** : une interface et une hiérarchie en plus ; les prix sont des `double`
  (suffisant ici, `BigDecimal` serait plus rigoureux pour de l'argent).

### 2. Strategy — `PolitiqueTarif` (comportemental)

- **Ce que j'ai fait** : `TarifNormal`, `TarifHappyHour` (-20 % de 17h à 19h) et
  `TarifFidelite` (-10 %) implémentent `PolitiqueTarif`. `CommandeService` en reçoit une par
  constructeur ; `Main` choisit laquelle.
- **Pourquoi** : les règles de prix changent souvent. Sans pattern, il y aurait une cascade de
  `if` dans le service. Ici, une nouvelle règle est une nouvelle classe, sans modifier l'existant
  (principe ouvert/fermé, OCP). Le test `nouvelleRegleSansToucherAuCodeExistant` le montre
  avec une lambda.
- **Ce que ça coûte** : plusieurs petites classes pour des règles simples ; les lambdas en
  réduisent le nombre mais perdent le nom explicite de la règle.

### 3. Builder — `Commande.Builder` (créationnel)

- **Ce que j'ai fait** : `Commande` a un constructeur privé et ne se crée que par
  `Commande.Builder`. La validation (table > 0, au moins un article) est centralisée dans
  `build()`, et la liste d'articles livrée est immuable.
- **Pourquoi** : aucune commande invalide ou à moitié construite ne peut exister, et on
  évite les setters.
- **Ce que ça coûte** : une classe interne et du code en plus par rapport à un simple
  constructeur ; justifié ici par la validation réelle et par les champs optionnels qui
  pourront s'ajouter.

### 4. State — `EtatCommande` (comportemental)

- **Ce que j'ai fait** : cinq états (`Creee`, `EnPreparation`, `Servie`, `Payee`, `Annulee`).
  `Commande` délègue `preparer`, `servir`, `payer` et `annuler` à l'état courant. Par défaut
  toute action est refusée, et chaque état ne redéfinit que ce qu'il autorise.
- **Pourquoi** : supprimer les `if` sur le statut et rendre les transitions illégales (payer
  une commande annulée, annuler une commande servie) impossibles par construction.
- **Ce que ça coûte** : cinq classes pour un petit cycle de vie ; justifié par des règles de
  transition qui pourront grandir.

## Principes SOLID

- **DIP** : `CommandeService` dépend d'interfaces injectées par constructeur.
- **OCP** : nouvelle règle de prix = nouvelle classe `PolitiqueTarif`.
- **SRP** : le calcul des prix, le cycle de vie, la notification et l'orchestration sont dans
  des classes séparées.
- **Entorse assumée** : `Commande.changerEtat` est visible dans tout le package (pas privé)
  pour que les états puissent changer l'état courant ; seul le package `restaurant` peut
  l'appeler.

## Historique

Un commit par étape, voir `git log --oneline`.
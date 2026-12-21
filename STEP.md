# Gilded Rose — étapes

Objectif de la séance 1 : **comprendre le code et le protéger avec des tests.**
On ne refactore **rien** tant que les tests ne couvrent pas toutes les règles.

## Séance 1 — Comprendre et protéger

### 1. Mise en place
- [X] Projet ouvert dans IntelliJ, lancé avec Maven (`mvn test` dans le terminal)
- [X] `.gitignore` : `target/`, `.idea/`, `*.iml`
- [X] Le test `foo` (ligne 14 de `GildedRoseTest`) passe au vert, en corrigeant au bon endroit
- [X] AssertJ ajouté dans le `pom.xml` (scope test)
- [X] Premier commit

### 2. Les règles
- [X] Lire `GildedRoseRequirements.md` (version française si dispo)
- [X] Le fermer et écrire de mémoire, dans `NOTES.md`, un tableau :
  type d'objet / effet sur `quality` chaque jour / ce qui change après `sellIn`
- [X] Rouvrir les règles et compléter ce qui manquait
- [X] Bien noter : interdit de modifier la classe `Item`. Les objets Conjured, c'est pour plus tard

### 3. Dérouler le code à la main
- [X] Tableau valeur par valeur dans `NOTES.md` : un Backstage pass avec `sellIn = 11`, `quality = 20`, sur 3 jours
  (par quels `if` je passe, et les valeurs à la sortie de chaque jour)
- [X] Vérifier avec la TexttestFixture si besoin

### 4. Tests de caractérisation (AssertJ, un test par cas, noms explicites)
- [X] Objet normal avant la date : `quality` -1, `sellIn` -1
- [X] Objet normal après la date : `quality` -2
- [X] `quality` jamais négative
- [X] Aged Brie : `quality` augmente
- [X] `quality` jamais au-dessus de 50
- [X] Sulfuras : rien ne bouge
- [X] Backstage passes : +1, +2 (≤ 10 jours), +3 (≤ 5 jours), 0 après le concert
- [ ] Bornes des Backstage passes : `sellIn` = 11, 10, 6, 5, 1, 0
- [ ] Valeurs attendues prises **dans les règles**, pas dans le code
- [ ] Si le code et les règles ne sont pas d'accord : le noter dans `NOTES.md`

### 5. Commits
- [ ] Un commit par groupe de tests, préfixe `test:`, ~70 caractères max
- [ ] Dépôt poussé sur GitHub, lien envoyé pour revue

### C'est réussi si
- [ ] Tous les tests sont verts **sans avoir touché à `GildedRose.java`**
- [ ] Au moins un test par type d'objet, bornes des Backstage passes couvertes
- [ ] Je sais dire quelle partie du code est la plus risquée à modifier

### Journal (2 min, sans regarder mes notes)
- [ ] Une ligne dans le tableau « Journal » du plan

## Séance 2 — Refactorer (plus tard)
- [ ] Essayer de refactorer `updateQuality()` **sans lire de solution**, petits pas, tests verts à chaque étape
- [ ] Commit `refactor:` à chaque étape qui garde les tests verts
- [ ] Ensuite seulement : relire Strategy / code smells et voir ce qui s'applique
- [ ] Ajouter les objets Conjured, en TDD

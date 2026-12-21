## Règles de Gilded Rose
### !!! interdit de modifier la classe Item

| Type d'objet | Effet sur `quality` chaque jour | Ce qui change après `sellIn` (< 0) |
|---|---|---|
| Objet normal | -1 | -2 (se dégrade deux fois plus vite) |
| Aged Brie | +1 | +2 (vu dans le code, pas écrit dans les règles) |
| Sulfuras | Ne change jamais (toujours 80) | Rien : son `sellIn` ne change pas non plus |
| Backstage passes | +1 si plus de 10 jours ; +2 de 10 à 6 jours ; +3 de 5 à 1 jour | Tombe à 0 après le concert |

### Règles générales

- `sellIn` baisse de 1 chaque jour (sauf Sulfuras).
- `quality` n'est jamais négative.
- `quality` ne dépasse jamais 50 (sauf Sulfuras, qui est à 80).

| Jour | `sellIn` en début de jour | `quality` en fin de jour | `sellIn` en fin de jour |
| ---- | ----------------------- | ------------------------ | ----------------------- |
| 1    | 11                      | 21 (+1)                  | 10                     |
| 2    | 10                      | 23 (+2)                  | 9                       |
| 3    | 9                       | 25 (+2)                  | 8                       |


### Plus tard (séance 2)

- Conjured : -2 par jour, -4 après la date (deux fois plus vite qu'un objet normal).

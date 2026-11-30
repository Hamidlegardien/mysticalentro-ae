# MysticalEntro AE

Add-on **Mystical Agriculture × Extended AE** : ajoute une graine **Entro** (tier 5) qui produit
l'**Entro Crystal** d'Extended AE.

## Versions supportées

| Minecraft | Loader | Supporté |
|---|---|---|
| 1.21.1 | NeoForge | ✅ |

## Dépendances requises (minimum testé au build)

| Mod | Version | Lien |
|---|---|---|
| NeoForge | 21.1.243+ (build : 21.1.268) | |
| Mystical Agriculture | 8.0.29+ | https://modrinth.com/mod/mystical-agriculture |
| Cucumber (requis par MA) | 8.0.16+ | https://modrinth.com/mod/cucumber |
| Extended AE | 1.21-2.2.35-neoforge+ | https://modrinth.com/mod/extended-ae |
| Applied Energistics 2 | 19.2.8+ | https://modrinth.com/mod/ae2 |

(Extended AE tire aussi GlodiumLib et GuideME.)

## Installation

Déposer `mysticalentro-<version>.jar` dans `mods/` avec les dépendances ci-dessus. Aucune configuration.

## Contenu

| Élément | Id |
|---|---|
| Crop | `mysticalentro:entro` |
| Graine | `mysticalagriculture:entro_seeds` |
| Essence | `mysticalagriculture:entro_essence` |
| Bloc de crop | `mysticalagriculture:entro_crop` |

Les items portent le namespace `mysticalagriculture` : c'est Mystical Agriculture qui les enregistre.

### Recettes

- **Graine** (générée par Mystical Agriculture, identique à toutes les graines tier 5) :
  4 × `c:gems/entro` + 4 × Supremium Essence + Prosperity Seed Base, en 3×3 ou à l'Infusion Altar.
- **Essence → crystal** : 8 Entro Essence (`EEE / E E / EEE`) → **4 Entro Crystal**.

### Équilibrage

- **Tier 5** : l'Entro dérive du Fluix (tier 4 dans MA) ; un tier 6 nécessiterait Mystical Agradditions.
- **8 → 4** : entre Certus/Fluix (8 → 6) et les gemmes tier 5 (Diamond 9 → 1). Un Budding Entroized Fluix
  (1 bloc de Fluix + ½ Entro Seed) donne ~10 crystals avant de se dégrader : plus rare que le Fluix,
  bien moins cher qu'un diamant.

## Configuration

Aucune. (Non vérifié : désactivation de la crop via les options de Mystical Agriculture.)

## Limites connues

- **Fabric : non supporté.** Mystical Agriculture n'existe pas sur Fabric.
- **Forge 1.20.1 : non supporté.** Extended AE 1.20.1 n'a pas le système Entro.
- **26.1.2 : pas encore.** Faisable (les trois mods existent), à faire une fois 1.21.1 validé.
- **1.21 (pas .1) : non ciblé.** Extended AE n'y est plus maintenu depuis 08/2024.
- Textures : textures génériques de Mystical Agriculture (gemme), teintées à la couleur de l'Entro Crystal (`#039B8F`).
- Le **Shard** (`extendedae:entro_shard`) n'est pas ciblé : c'est un sous-produit (8 shards → 1 crystal).

## Build

```
./gradlew build
```

Le jar sort dans `build/libs/`. Java 21 est téléchargé automatiquement si absent.
Les dépendances viennent du maven Modrinth (`maven.modrinth:*`), le maven officiel
`maven.blakesmods.com` renvoyant 404 au moment de l'écriture.

Lancer le jeu en dev (avec AE2 + Extended AE inclus) : `./gradlew runClient`.

## Release

Pousser un tag `vX.Y.Z` : le workflow GitHub Actions build et attache le jar à la release.

## Licence

MIT

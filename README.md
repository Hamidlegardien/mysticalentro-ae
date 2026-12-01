<p align="center">
  <img src="docs/banner.svg" alt="MysticalEntro AE" width="100%">
</p>

<p align="center">
  <a href="https://github.com/Hamidlegardien/mysticalentro-ae/releases/latest"><img src="https://img.shields.io/github/v/release/Hamidlegardien/mysticalentro-ae?style=for-the-badge&color=039B8F" alt="Release"></a>
  <a href="https://github.com/Hamidlegardien/mysticalentro-ae/actions/workflows/build.yml"><img src="https://img.shields.io/github/actions/workflow/status/Hamidlegardien/mysticalentro-ae/build.yml?style=for-the-badge" alt="Build"></a>
  <img src="https://img.shields.io/badge/NeoForge-1.21%20%7C%201.21.1%20%7C%2026.1.2-036674?style=for-the-badge" alt="NeoForge">
  <img src="https://img.shields.io/badge/license-MIT-65E883?style=for-the-badge" alt="MIT">
</p>

<p align="center">
  <b>Add-on Mystical Agriculture × Extended AE</b> : une graine <b>Entro</b> (tier 6) qui fait pousser
  l'<b>Entro Crystal</b> d'Extended AE, au lieu de surveiller des Budding Entroized Fluix qui se dégradent.
</p>

---

## 🌱 Comment ça marche

<table align="center">
  <tr>
    <th>Graine</th><th></th><th>Récolte</th><th></th><th>Résultat</th>
  </tr>
  <tr align="center">
    <td>
      2 × <img src="https://raw.githubusercontent.com/GlodBlock/ExtendedAE/1.21.1-neoforge/src/main/resources/assets/extendedae/textures/item/entro_crystal.png" width="32" alt="Entro Crystal"> Entro Crystal<br>
      2 × Netherite Ingot<br>
      4 × <img src="https://raw.githubusercontent.com/BlakeBr0/MysticalAgradditions/1.21/src/main/resources/assets/mysticalagradditions/textures/item/insanium_essence.png" width="32" alt="Insanium Essence"> Insanium Essence<br>
      1 × <img src="https://raw.githubusercontent.com/BlakeBr0/MysticalAgriculture/1.21/src/main/resources/assets/mysticalagriculture/textures/item/prosperity_seed_base.png" width="32" alt="Prosperity Seed Base"> Prosperity Seed Base
    </td>
    <td>➜</td>
    <td><img src="docs/icon.png" width="64" alt="Entro seeds"><br>Entro Seeds<br><sub>sur Insanium Farmland</sub></td>
    <td>➜</td>
    <td>8 × Entro Essence<br>⬇<br>4 × <img src="https://raw.githubusercontent.com/GlodBlock/ExtendedAE/1.21.1-neoforge/src/main/resources/assets/extendedae/textures/item/entro_crystal.png" width="32" alt="Entro Crystal"> Entro Crystal</td>
  </tr>
</table>

- La graine se fabrique **uniquement sur l'Infusion Altar** : Prosperity Seed Base sur l'autel,
  2 Entro Crystal + 2 Netherite Ingot + 4 Insanium Essence sur les 8 piédestaux. Recette propre au mod
  (pas celle générée par Mystical Agriculture) ; aucune recette à la table de craft.
- **JEI** : les deux recettes (autel et essence → crystal) s'affichent dans JEI, via l'intégration JEI
  de Mystical Agriculture. Rien à installer en plus que JEI.
- Essence → crystal : `EEE / E E / EEE` → **4 Entro Crystal**.
- Graine, essence et fleur sont teintées à la couleur de l'Entro Crystal (`#039B8F`).
- **Botany Pots** (1.21 / 1.21.1) : la graine pousse dans un Botany Pot si [Botany Pots – Mystical Agriculture Compat](https://modrinth.com/mod/botany-pots-mystical-agriculture-compat) est installé (sol : Insanium Farmland). Ce mod n'existe pas en 26.1.2.

## 📦 Téléchargement

Prendre le jar correspondant à ta version dans la [dernière release](https://github.com/Hamidlegardien/mysticalentro-ae/releases/latest) :

| Minecraft | Loader | Fichier |
|---|---|---|
| 1.21 / 1.21.1 | NeoForge | `mysticalentro-neoforge-1.21.1-<version>.jar` |
| 26.1.2 | NeoForge | `mysticalentro-neoforge-26.1.2-<version>.jar` |

Le déposer dans `mods/` avec les dépendances ci-dessous. Aucune configuration.

## 🔗 Dépendances (versions minimales)

| Mod | 1.21 / 1.21.1 | 26.1.2 |
|---|---|---|
| NeoForge | 21.0.143+ | 26.1.2.109+ |
| [Mystical Agriculture](https://modrinth.com/mod/mystical-agriculture) | 8.0.29+ | 9.0.11+ |
| [Mystical Agradditions](https://modrinth.com/mod/mystical-agradditions) (tier 6) | 8.0.15+ | 9.0.4+ |
| [Cucumber](https://modrinth.com/mod/cucumber) (requis par MA) | 8.0.16+ | 9.0.8+ |
| [Extended AE](https://modrinth.com/mod/extended-ae) | 1.21-1.2.2-neoforge+ | 26.1-1.0.3-neoforge+ |
| [Applied Energistics 2](https://modrinth.com/mod/ae2) | 19.0.18-beta+ | 26.1.14-beta+ |

Extended AE tire aussi GlodiumLib et GuideME.

## 🧾 Ids

| Élément | Id |
|---|---|
| Crop | `mysticalentro:entro` |
| Graine | `mysticalagriculture:entro_seeds` |
| Essence | `mysticalagriculture:entro_essence` |
| Bloc de crop | `mysticalagriculture:entro_crop` |

Les items portent le namespace `mysticalagriculture` : c'est Mystical Agriculture qui les enregistre.

## ⚖️ Équilibrage

- **Tier 6** (Insanium, via Mystical Agradditions) avec 2 Netherite Ingot dans la recette : une graine de fin de partie.
- **8 → 4** : entre Certus/Fluix (8 → 6) et les gemmes tier 5 (Diamond 9 → 1). Un Budding Entroized Fluix
  (1 bloc de Fluix + ½ Entro Seed) donne ~10 crystals avant de se dégrader : plus rare que le Fluix,
  bien moins cher qu'un diamant.

## 🚫 Non supporté

| | Pourquoi |
|---|---|
| **Fabric** | Mystical Agriculture n'existe pas sur Fabric. |
| **Forge** (toutes versions) | Extended AE n'existe sur Forge qu'en 1.20.1, et cette version n'a pas le système Entro. |
| **NeoForge 1.20.4** | Mystical Agriculture n'existe pas en 1.20.4. |
| **Entro Shard** | Sous-produit (8 shards → 1 crystal) : on cultive directement le Crystal. |

## 🛠️ Build

```
./gradlew build
```

Un jar par version dans `neoforge-*/build/libs/`. Java 21 et 25 sont téléchargés automatiquement si absents.
Les dépendances viennent du maven Modrinth (`maven.modrinth:*`) : le maven officiel `maven.blakesmods.com`
répondait 404 au moment de l'écriture.

Tester en jeu (AE2, Extended AE et JEI inclus) : `./gradlew :neoforge-1.21.1:runClient` ou `:neoforge-26.1.2:runClient`.

Pousser un tag `vX.Y.Z` crée la release GitHub ; la publication Modrinth/CurseForge est décrite dans
[PUBLISHING.md](PUBLISHING.md).

## 📄 Licence

[MIT](LICENSE). Icône et bannière originales ; les textures affichées dans ce README sont celles
d'[Extended AE](https://github.com/GlodBlock/ExtendedAE) et de [Mystical Agriculture](https://github.com/BlakeBr0/MysticalAgriculture),
chargées depuis leurs dépôts.

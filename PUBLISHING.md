# Publier sur Modrinth et CurseForge

Une fois configuré, `git tag vX.Y.Z && git push origin vX.Y.Z` publie le jar sur GitHub, Modrinth et CurseForge.

## 1. Créer les projets (à faire toi-même, une seule fois)

### Modrinth — https://modrinth.com/dashboard/projects → *Create a project*
- Icon : `docs/icon.png` · Name : `MysticalEntro AE` · URL/slug : `mysticalentro-ae` (libre au moment de l'écriture)
- Summary : *A Mystical Agriculture seed for the Extended AE Entro Crystal.*
- Type : Mod · Visibility : Public
- Ensuite : Categories `technology`, `magic` ; Client & server : *required / required* ; License `MIT` ;
  Source : `https://github.com/Hamidlegardien/mysticalentro-ae` ; Description : coller la section ci-dessous.
- Le projet passe en revue par Modrinth après le premier fichier uploadé.

### CurseForge — https://authors.curseforge.com/#/projects/create
- Game : Minecraft · Class : Mods · Name : `MysticalEntro AE`
- Main category : *Technology* (+ *Magic*, *Addons → Applied Energistics 2* si proposé)
- License : MIT · Source : le lien GitHub · Description : coller la section ci-dessous.
- CurseForge modère manuellement les nouveaux projets (souvent quelques jours).

## 2. Créer les tokens

- Modrinth : https://modrinth.com/settings/pats → *Create a PAT* avec les scopes **Create versions** et **Write projects**.
- CurseForge : https://legacy.curseforge.com/account/api-tokens → *Generate token*.

Ne colle jamais ces tokens dans un fichier du dépôt ni dans une conversation.

## 3. Les donner à GitHub

Dans https://github.com/Hamidlegardien/mysticalentro-ae/settings → *Secrets and variables → Actions* :

| Onglet | Nom | Valeur |
|---|---|---|
| Secrets | `MODRINTH_TOKEN` | le PAT Modrinth |
| Secrets | `CURSEFORGE_TOKEN` | le token CurseForge |
| Variables | `MODRINTH_ID` | l'ID du projet Modrinth (page du projet → ⋮ → *Copy ID*) |
| Variables | `CURSEFORGE_ID` | le *Project ID* numérique (colonne de droite de la page CurseForge) |

Ou en ligne de commande (le token est demandé de façon masquée) :
```
gh secret set MODRINTH_TOKEN
gh secret set CURSEFORGE_TOKEN
gh variable set MODRINTH_ID --body "<id>"
gh variable set CURSEFORGE_ID --body "<id>"
```

## 4. Publier

```
git tag v1.0.0
git push origin v1.0.0
```
Le workflow déclare automatiquement les dépendances requises : Mystical Agriculture, Cucumber,
Extended AE (`ex-pattern-provider` sur CurseForge) et AE2.

---

## Description à coller

**MysticalEntro AE** adds a **tier 6 Mystical Agriculture seed** for the **Entro Crystal** from
[Extended AE](https://modrinth.com/mod/extended-ae), so you can farm it instead of babysitting
Budding Entroized Fluix.

- **Seed recipe** (Infusion Altar only): Prosperity Seed Base on the altar,
  2 Entro Crystal + 2 Netherite Ingot + 4 Insanium Essence on the pedestals.
- **JEI**: both recipes show up in JEI through Mystical Agriculture's JEI integration.
- **Essence**: 8 Entro Essence → 4 Entro Crystal.

**Requires** (NeoForge 1.21, 1.21.1 or 26.1.2): Mystical Agriculture, Mystical Agradditions, Cucumber, Extended AE, Applied Energistics 2.

Not available on Fabric (Mystical Agriculture has no Fabric port) or on Forge
(Extended AE on Forge is 1.20.1 only, without the Entro system).

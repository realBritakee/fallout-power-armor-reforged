<p align="center">
<img src="https://img.shields.io/badge/Forge-1.20.1-df8c4a?style=for-the-badge&labelColor=1e2a3a" alt="Forge">
<img src="https://img.shields.io/badge/Status-Early_Access-d7742f?style=for-the-badge&labelColor=3a2418" alt="Early Access">
</p>

<p align="center">
<a href="https://github.com/realBritakee/fallout-power-armor-reforged"><img src="https://img.shields.io/badge/Source-GitHub-2d2d2d?style=for-the-badge&logo=github&logoColor=181717&labelColor=dddddd" alt="Source"></a>
<a href="https://github.com/realBritakee/fallout-power-armor-reforged/issues"><img src="https://img.shields.io/badge/Report-Bugs-2d2d2d?style=for-the-badge&logo=github&logoColor=181717&labelColor=dddddd" alt="Report bugs"></a>
<a href="https://www.curseforge.com/minecraft/mc-mods/fallout-power-armor-reforged"><img src="https://img.shields.io/badge/Download-CurseForge-2d2d2d?style=for-the-badge&logo=curseforge&logoColor=f16436&labelColor=dddddd" alt="CurseForge"></a>
<a href="https://modrinth.com/mod/fallout-power-armor-reforged"><img src="https://img.shields.io/badge/Download-Modrinth-2d2d2d?style=for-the-badge&logo=modrinth&logoColor=1bd96a&labelColor=dddddd" alt="Modrinth"></a>
<a href="https://www.curseforge.com/minecraft/mc-mods/fallout-inspired-power-amor"><img src="https://img.shields.io/badge/Assets-FIPA-2d2d2d?style=for-the-badge&logo=curseforge&logoColor=f16436&labelColor=dddddd" alt="Assets from FIPA"></a>
</p>

## About

**Fallout Power Armor: Reforged** adds Fallout-style power armor to Minecraft Forge 1.20.1, built from the free assets of [Fallout Inspired Power Armor (FIPA)](https://www.curseforge.com/minecraft/mc-mods/fallout-inspired-power-amor). The armor looks like the real thing in first and third person. It needs no other mod and fits right next to the [Fallout Gunpack](https://www.curseforge.com/minecraft/mc-mods/unofficial-tacz-fallout-gunpack).

This is a **new mod with new code**, not a copy or a port of FIPA. It is an early version: one armor set is done, more is planned (see [Planned](#planned)).

**Please do not report bugs with this mod to the FIPA team.** Report them in this project's [issues tab](https://github.com/realBritakee/fallout-power-armor-reforged/issues).

## Armor

<table align="center">
<tr><th>Piece</th><th>Item name</th></tr>
<tr><td align="center">Helmet</td><td>T-45 Power Helmet</td></tr>
<tr><td align="center">Chestplate</td><td>T-45 Power Chestplate</td></tr>
<tr><td align="center">Leggings</td><td>T-45 Power Leggings</td></tr>
<tr><td align="center">Boots</td><td>T-45 Power Boots</td></tr>
</table>

<!-- Add a screenshot of the T-45 set as docs/t45.png, then remove this comment and uncomment the next line.
<p align="center"><img src="docs/t45.png" alt="T-45 Power Armor" width="100%"></p>
-->

## Features

- **T-45 power armor:** helmet, chestplate, leggings and boots with the full Fallout model, drawn on the player in first and third person
- **Own creative tab:** all pieces are in the *Fallout Power Armor* tab
- **Languages:** English and German item names
- **Standalone:** no other mod needed

## Installation

- Download the jar from [CurseForge](https://www.curseforge.com/minecraft/mc-mods/fallout-power-armor-reforged) or [Modrinth](https://modrinth.com/mod/fallout-power-armor-reforged) and place it in your `mods` folder.
- Install Minecraft 1.20.1 with Forge 47 or newer. No other mod is needed.
- Start the game. The armor is in the creative tab *Fallout Power Armor*.

### Supported versions

| Minecraft | Loader | Jar | Needs |
|---|---|---|---|
| 1.20.1 | Forge | `fallout_power_armor-forge-1.20.1-<version>.jar` | Forge 47+ (no other mods) |

## Crafting

There are no survival recipes yet. For now the set is only available in the creative tab, and its armor values are placeholders.

## Planned

Not in this version yet:

- Final armor values and crafting recipes for survival
- Armor sounds
- Settings file to switch the armor and its features on and off
- Frame and Fusion Core system (the armor needs a charged core), if it fits
- More sets later (T-51, T-60, X-01 and more)

## Build from source

You need JDK 17.

```bash
./gradlew build
```

The jar appears in `build/libs/`. To run the automatic tests only:

```bash
./gradlew test
```

To start a development client:

```bash
./gradlew runClient
```

## Credits

**Armor models and textures:** [Fallout Inspired Power Armor (FIPA)](https://www.curseforge.com/minecraft/mc-mods/fallout-inspired-power-amor) by joseph86753091 and the FIPA team ([source](https://github.com/deart-a11y/FIPA), released by the author for free use)  
**Mod and code:** Britakee

Thank you to the FIPA team for sharing your work.

## Licence

The code of this mod is [MIT](LICENSE) licensed. The FIPA assets keep their own terms (see Credits).
# Fallout Power Armor: Reforged

<p align="center">
<img src="https://img.shields.io/badge/Forge-1.20.1-df8c4a?style=for-the-badge&labelColor=1e2a3a" alt="Forge 1.20.1">
<img src="https://img.shields.io/badge/Status-Early_Access-d7742f?style=for-the-badge&labelColor=3a2418" alt="Early Access">
<img src="https://img.shields.io/badge/Code-MIT-2d2d2d?style=for-the-badge&labelColor=dddddd" alt="MIT licence">
</p>

Fallout-style power armor for Minecraft Forge 1.20.1, built from the free assets of [Fallout Inspired Power Armor (FIPA)](https://www.curseforge.com/minecraft/mc-mods/fallout-inspired-power-amor). The armor looks like the real thing in first and third person. It needs no other mod and fits right next to the [Fallout Gunpack](https://www.curseforge.com/minecraft/mc-mods/unofficial-tacz-fallout-gunpack).

This is a **new mod with new code**, not a copy or a port of FIPA. It is an early version: one armor set is done, more is planned.

<!-- Add a screenshot of the T-45 set as docs/t45.png, then remove this comment and uncomment the next line.
![T-45 Power Armor](docs/t45.png)
-->

## Status

Early access (version 0.1.0). Only the T-45 set exists so far, and it is not yet craftable in survival.

| Piece | Item name |
|---|---|
| Helmet | T-45 Power Helmet |
| Chestplate | T-45 Power Chestplate |
| Leggings | T-45 Power Leggings |
| Boots | T-45 Power Boots |

## Features

- **T-45 power armor:** helmet, chestplate, leggings and boots with the full Fallout model, drawn on the player in first and third person
- **Own creative tab:** all pieces are in the *Fallout Power Armor* tab
- **Languages:** English and German item names
- **Standalone:** no other mod needed

## Planned

Not in this version yet:

- Final armor values and crafting recipes for survival (for now the set is only in the creative tab and uses placeholder values)
- Armor sounds
- Settings file to switch the armor and its features on and off
- Frame and Fusion Core system (the armor needs a charged core), if it fits
- More sets later (T-51, T-60, X-01 and more)

## Supported versions

| Minecraft | Loader | Needs |
|---|---|---|
| 1.20.1 | Forge | Forge 47+ (no other mods) |

## Install

1. Install Minecraft 1.20.1 with Forge 47 or newer.
2. Download the jar and put it in your `mods` folder.
3. Start the game. The armor is in the creative tab *Fallout Power Armor*.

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

## Reporting bugs

Please open an [issue](https://github.com/realBritakee/fallout-power-armor-reforged/issues) here. **Do not report bugs with this mod to the FIPA team.**

## Credits

- **Armor models and textures:** [Fallout Inspired Power Armor (FIPA)](https://www.curseforge.com/minecraft/mc-mods/fallout-inspired-power-amor) by joseph86753091 and the FIPA team ([source](https://github.com/deart-a11y/FIPA), released by the author for free use). Thank you for sharing your work.
- **Mod and code:** Britakee

## Licence

The code of this mod is [MIT](LICENSE) licensed. The FIPA assets keep their own terms (see Credits).
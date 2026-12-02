# PLAN: Fallout Power Armor

Updated: 2026-12-02

## Goal
A Minecraft mod for players who like Fallout and Fallout Gunpack. It adds Fallout-style power armor that looks and feels like the real thing, built from the free assets of the FIPA mod. Version 1 delivers one armor set (T-45) done completely, so the way is clear for more sets later.

## Version 1
- Forge 1.20.1 only.
- The T-45 power armor as a full set (helmet, chest, legs, boots) that renders on the player with its Fallout look.
- Crafting recipes, armor values, and an English and German language file.
- Settings file: every feature can be switched on or off (the set itself, its recipes, and the power-armor effects).
- The armor's sounds (equip, servo, steps and so on) taken from FIPA, each one with its source and licence listed in a `CREDITS.md`.
- Credit to the FIPA author in the README and the mod's info screen.

## Out of scope
- Weapons (the Fallout Gunpack covers them).
- Furniture, doors, pipes, terminals and other decoration blocks.
- Mobs, sentry bots and world generation (structures, loot).
- Other armor sets (T-51, T-60, X-01 to X-03 and so on): later steps once T-45 works.
- Other Minecraft versions and loaders.

## Assumptions
- Name: Fallout Power Armor, mod id `fallout_power_armor`, new code base (not a copy of the MCreator project).
- The Fusion Core energy and frame system is not excluded, but it is not needed for the first working armor. It is Step 5, so we can cut it if it grows.
- The mod is optional-standalone: it needs no Fallout Gunpack, and Gunpack needs no power armor mod.
- Licence of our own code: MIT. The FIPA assets stay CC0 and are credited.
- Public-ready from the start: README, issue forms, SECURITY.md, CONTRIBUTING.md, changelog, git (see the `public-ready-github-repos` rule).
- Optional compatibility with **Dungeon Config** and **Almanac** (both by frikinjay, Chris 2026-12-02, now a standing rule in `Building.md`). Neither is required; the mod works and is fully configurable from its config files without them. See "Compatibility" below.

## Technical decisions
- Forge 1.20.1 with the official ForgeGradle MDK, written by hand (no MCreator). Why: readable code, normal tests, no generated procedures.
- GeckoLib 4 for the animated armor model, if the model needs animations; plain vanilla armor layers if it does not. Decided in Step 2 after a real test. Why: GeckoLib is the common way to get animated armor on 1.20.1.
- Automatic tests stay in the project and run with one Gradle command.
- Build with JDK 17 (the 1.20.1 default; to be confirmed against the MDK).

## Compatibility: Dungeon Config and Almanac
What they are (read 2026-12-02 on CurseForge and GitHub):
- [Dungeon Config](https://www.curseforge.com/minecraft/mc-mods/dungeonconfig) (frikinjay, LGPL): a config library with a Minecraft-Dungeons-style settings screen (tabs, search, sliders, dropdowns, "Dungeon Configs" page from the title screen or Ctrl+K). A mod declares options in code, or just uses a normal loader config, which it lists by itself.
- [Almanac Lib](https://www.curseforge.com/minecraft/mc-mods/almanac-lib) (same author): shared code library, popular (53M downloads), fixes empty NBT tags that make items unstackable. It carries a Dungeon Config copy inside (checked in Brita Essentials' notes on the NeoForge jars), so one integration covers both.
- Both list Forge 1.20.1 files (Dungeon Config 1.26.12.1, Almanac 1.26.11.1). UNVERIFIED: the Dungeon Config README says "Fabric and NeoForge", and the GitHub `main` branch is only 26.1.2, so how the Forge 1.20.1 jar behaves (does it list Forge configs by itself, does it have a Forge stand-in for the config spec) is not known until Step 4 reads the jar.

How our other projects use them:
- `fallout-gunpack`: no code dependency. It registers a normal NeoForge startup config (`config/tacz_fallout-startup.toml`) with translation keys, and Dungeon Config or Almanac show it. On Forge and Fabric it only reads the same file, no menu.
- `brita-essentials`: a bridge class (`integration/DungeonConfigBridge`) that uses the Dungeon Config API directly, `compileOnly` from a jar in `libs/` (never bundled), loaded only when `dungeonconfig` is present, errors caught and logged in one line. Used because it needs server-owned values, German texts and a modules tab.

Decision for this mod: follow the gunpack way (plain Forge config files with translation keys and comments, no code dependency). Reason: no extra dependency, nothing to break when their API changes. Switch to a bridge class like Brita Essentials only if the plain way does not show our settings on Forge 1.20.1.

Rules for this mod (also in `Building.md`):
- Never required, never bundled. README and CurseForge text list both as optional.
- Test three ways in the game: Dungeon Config alone, Almanac alone, neither. Same result for the player.
- Do not write empty NBT tags on our items (Almanac fixes that problem for other mods, we do not cause it).
- Every option has a translation key and a comment, in English and German, so the screen reads well.

## Learn from successful projects
- FIPA (CC0, the asset source): six sets, frame plus fusion core system, charging station. Adopt: the idea of frame + power. Avoid: the thousands of MCreator-generated procedures.
- GeckoLib armor guide (<https://github.com/bernie-g/geckolib/wiki/Geckolib-Armor-(Geckolib4)>): armor items work like animatable items and need humanoid bone names. Adopt: the Armor model type in Blockbench.
- Other Fallout mods on CurseForge (NukaCraft, Fallout by DevonOhSeven, Fallout Power Armor) exist for 1.20.1. To read before Step 5 for how they handle power and balance. Not read yet.
- Take ideas only. Code from other mods is not copied.

## Risks and unknowns
- UNVERIFIED: the source T-45 model in the repo (`T45Full.bbmodel`) is a "modded entity" model without animations and without an embedded texture. The good animations you saw may live in FIPA's code. Step 2 checks this on the real jar and decides the approach.
- UNVERIFIED: the FIPA jar metadata and the CurseForge licence field say "All Rights Reserved", while the repo says CC0 and the author's description allows any use. Chris decided (2026-12-02): we use everything from the jar and the repo. Before the public release (Step 6), Chris checks the licence and asks the owner (`joseph86753091`) again. No release without that confirmation.
- Sounds in FIPA come from Freesound (the numbers in the file names are the Freesound IDs) and carry mixed licences. Some need credit to the sound's author, some forbid commercial use. Step 3 looks up each sound we use. A sound whose licence does not fit gets replaced by a free one. UNVERIFIED until then. The mod is not released with a sound that has not been checked.
- GeckoLib version and the exact armor API for 1.20.1 must be checked against the real jar before use (the search found guides for GeckoLib 3 and 4, not one complete 1.20.1 example).
- The T-45 model may need rework to fit the player skeleton.

## Steps
Progress is not tracked here, only in `TASKS.md`.

### Step 1: Empty mod that starts
- Goal: a Forge 1.20.1 mod `fallout_power_armor` builds a jar, loads in the game and shows in the mod list.
- Done when: `gradlew build` works, the jar loads in Forge 1.20.1 and the mod list shows Fallout Power Armor with the FIPA credit.

### Step 2: T-45 model on the player
- Goal: the T-45 helmet, chest, legs and boots exist as items and render on the player with the Fallout look. Decides GeckoLib or vanilla layers.
- Done when: you put on the set in the game and see the armor on your player from first and third person.

### Step 3: Armor values, recipes, language, sounds
- Goal: protection values, durability, crafting recipes, English and German texts, and the armor's sounds with every sound's licence checked and listed in `CREDITS.md`.
- Done when: you craft the set in survival, the tooltip, name and protection values show correctly in both languages, you hear the armor sounds, and `CREDITS.md` lists a verified licence for each sound.

### Step 4: Settings and tests
- Goal: a config file with commented options (set on or off, recipes on or off, values) and automatic tests for the config and the registry. The options show in the Dungeon Configs screen when Dungeon Config or Almanac is installed (see Compatibility).
- First task: Chris downloads the Forge 1.20.1 jars of Dungeon Config 1.26.12.1 and Almanac 1.26.11.1; I read their API and decide plain config or bridge class.
- Done when: switching an option off removes that part in the game, one Gradle command runs the tests green, and the settings show and save correctly in the game with Dungeon Config alone, with Almanac alone, and with neither.

### Step 5: Frame and Fusion Core (optional)
- Goal: the armor works as power armor: it needs a frame and a Fusion Core with charge, and slows you without it. Cut if too big.
- Done when: the armor gives its bonus only with a charged core and the charge drains and refills as designed.

### Step 6: Public release
- Goal: README with settings and install steps (Dungeon Config and Almanac named as optional), changelog, issue forms, SECURITY.md, CONTRIBUTING.md, GitHub repo, and a release jar.
- Done when: the repo is public, the README matches the mod, and the release jar loads in a clean Forge 1.20.1 instance.

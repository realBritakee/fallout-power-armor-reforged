# TASKS

Status: STEP 2 DONE, waiting for "continue" (Step 3)
Task: Fallout Power Armor, Step 2
Plan step: Step 2 in PLAN.md
Updated: 2026-12-02

## Current step: T-45 model on the player
Done when: you put on the T-45 set in the game and see the armor on your player from first and third person.

Findings (checked on the real `FIPA-1.20.1.jar`, 2026-12-02):
- The T-45 in FIPA is a normal `ArmorItem` with a custom `HumanoidModel` built from a Blockbench export (`Modeltfourfive`: parts body, RightArm, LeftArm, LeftLeg, RightLeg, helm, RightBoot, LeftBoot; 232 cubes). No GeckoLib, no animation code. The repo has only assets, no Java source.
- Textures: `textures/entities/t45helmet.png`, `t45chestplate.png`, `t45leggingsandboots.png`. The repo's `Mod-Assets/T45Full.bbmodel` has the same groups, 232 cubes, texture size 256x128.
- Decision: no GeckoLib (nothing to animate). Vanilla armor layers with a custom model, built at runtime from the model data (no generated code).

- [x] Build: T-45 textures (3 armor, 4 item icons) and `t45.bbmodel` copied into `assets/fallout_power_armor`
- [x] Build: `BbModel` (reads the model file, no Minecraft code) and `T45Models` (builds the parts and one humanoid model per slot). Conversion rules checked against the compiled FIPA model: 186 groups and 232 cubes all equal
- [x] Build: `PowerArmorMaterial` (placeholder iron-like values, real ones in Step 3), `PowerArmorItem`, `ModItems` (4 items), `ModCreativeTabs`, EN and DE item names
- [x] Build: `ClientSetup` registers the model layer and clears the cache on resource reload; `PowerArmorItem` hands the model to the armor layer
- [x] Build: `BbModelTest` (7 tests: counts, part names, vanilla pivots, rotated group and first cube against the compiled model, bad input); JUnit 5 added as test-only dependency
- [x] Test: `gradlew build` BUILD SUCCESSFUL in 13s, 7 of 7 tests pass (test-results XML), jar `fallout_power_armor-forge-1.20.1-0.1.0.jar`
- [x] Test: Chris wore the set in Forge 1.20.1 singleplayer and confirmed it looks right (screenshot shows the full set in third person)
- [x] Proof: build and 7 tests green, plus Chris confirmed the armor in game (2026-12-02)
- [x] Handoff check: a new chat can continue from these files alone (yes)

## Ruled out (with why)
- Copying the MCreator project -> thousands of generated procedures, hard to read and test.
- GeckoLib for T-45 -> FIPA's T-45 has no animations in code; it would add a dependency for nothing.

## Next
- [ ] Step 3: Armor values, recipes, language, sounds

## Later
- Before Step 4: Chris downloads the Forge 1.20.1 jars of Dungeon Config 1.26.12.1 and Almanac 1.26.11.1 (CurseForge, file filter 1.20.1 + Forge). Plan: "Compatibility" in `PLAN.md`.
- Release gate: Chris checks the FIPA licence and asks the owner again before Step 6.

## Done
- [x] Step 1: Empty mod that starts (build succeeded, Chris saw Fallout Power Armor 0.1.0 in the Forge 1.20.1 mod list, 2026-12-02)

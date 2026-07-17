# Changelog

## 1.0.2

Minecraft 26.2 compatibility update.

### Changed

- Updated the mod to Minecraft `26.2`.
- Updated Fabric API to `0.154.2+26.2` and Fabric Loom to `1.17`.
- Updated the Gradle build toolchain to `9.5.1`.
- Preserved all existing Pyro Axe commands, variants, damage, sounds, and cosmetic lightning behavior.

## 1.0.1

PvP damage and hit sound fix.

### Fixed

- Fixed Pyro Axe `3x` damage not applying when the target is a player.
- Fixed Pyro Axe hit sounds not playing correctly on player targets.
- Fixed hit sounds only being audible to the attacker; sounds now play at the damaged target's location so nearby players can hear them.

## 1.0.0

Initial release.

### Added

- Added the Pyro Axe as a server-side Fabric mod.
- Added `/pyroaxe`, `/pyroaxe new`, and `/pyroaxe legacy` commands.
- Added the new netherite Pyro Axe variant.
- Added the legacy diamond Pyro Axe variant.
- Added Sharpness 5 and Fire Aspect 2 to generated Pyro Axes.
- Added custom lore: `I come from the iron hills.`
- Added pre-combat-style attack speed with `13.0` attack speed.
- Added `3x` damage on valid Pyro Axe hits.
- Added legacy hit sound effects:
  - Anvil land at pitch `0.0`
  - Anvil break at pitch `0.0`
  - Zombie wooden door break at pitch `1.0`
- Added a cosmetic command lightning effect when a Pyro Axe command is used.

### Notes

- The lightning effect is visual and audio only. It does not damage entities, start fires, power lightning rods, or modify blocks.
- On multiplayer servers, players do not need to install the mod client-side.
- Inspired by CosmicMC's Pyro Axe. This project is not affiliated with CosmicMC.

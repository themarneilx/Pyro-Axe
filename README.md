# PyroAxe

Server-side Fabric remake of the Cosmic-style Pyro Axe for Minecraft 26.2.

This mod is inspired by CosmicMC's Pyro Axe.

## Features

- Adds a `Pyro Axe` item with Sharpness 5 and Fire Aspect 2.
- Supports both a legacy diamond axe variant and a new netherite axe variant.
- Gives the axe pre-combat style speed with `13.0` attack speed.
- Triples damage on every valid Pyro Axe hit.
- Plays the legacy hit sound combo on successful hits:
  - Anvil land, pitch `0.0`
  - Anvil break, pitch `0.0`
  - Zombie wooden door break, pitch `1.0`
- Adds a cosmetic lightning flash when a Pyro Axe command is used.
  - This is client-side visual/sound only.
  - It does not damage entities, start fires, power lightning rods, or modify blocks.

## Item Details

- Name: `Pyro Axe`
- Lore: `I come from the iron hills.`
- Enchants: Sharpness 5, Fire Aspect 2
- Attack damage attribute: `8.0`
- Attack speed attribute: `13.0`
- Damage multiplier: `3x`

## Commands

These commands require game master permission level.

```mcfunction
/pyroaxe
/pyroaxe new
/pyroaxe legacy
```

- `/pyroaxe` gives the new netherite Pyro Axe.
- `/pyroaxe new` gives the new netherite Pyro Axe.
- `/pyroaxe legacy` gives the legacy diamond Pyro Axe.

## Installation

For multiplayer, install this mod on the Fabric server. Players do not need to install it on their clients.

For singleplayer or LAN worlds using the integrated server, install it in the client mods folder because the integrated server runs inside the client process.

Required:

- Minecraft `26.2`
- Fabric Loader `0.19.3` or newer
- Fabric API `0.154.2+26.2`
- Java `25` or newer

## Building

Build the mod with:

```bash
./gradlew clean build
```

The compiled jar will be created in:

```text
build/libs/pyroaxe-1.0.2.jar
```

Run tests with:

```bash
./gradlew test
```

## Project Notes

- Mod ID: `pyroaxe`
- Main package: `com.themarneilx.pyroaxe`
- Author: `themarneilx`
- License: MIT

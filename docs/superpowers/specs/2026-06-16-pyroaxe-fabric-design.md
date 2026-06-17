# PyroAxe Fabric Design

## Goal

Build a server-only Fabric mod for Minecraft 26.1.2 that remakes the old PyroAxe Bukkit plugin behavior for modern servers.

## Target

- Minecraft: 26.1.2
- Loader: Fabric
- Runtime and compile compatibility: Java 25
- Author: themarneilx
- Client install: not required for multiplayer servers; install the jar on a client only when testing in singleplayer.

## Behavior

The mod provides a `/pyroaxe` command for server operators. When a player runs it, the server gives that player a vanilla diamond axe with:

- Name: `Pyro Axe`
- Enchantments: Sharpness 5 and Fire Aspect 2
- Attack speed: 13
- Lore: `I come from the iron hills.`
- A hidden server-readable marker identifying it as the Pyro Axe

When a player hits a living enemy with the marked Pyro Axe, the hit plays vanilla anvil land, anvil break, and zombie wooden door break sounds. The final incoming hit damage is tripled for every marked Pyro Axe hit. The sounds and item are all vanilla assets, so clients do not need the mod installed.

## Architecture

The mod is functionally server-only and does not register custom items, textures, models, or client entrypoints. Its Fabric metadata uses `environment: "*"` so singleplayer integrated servers load the command, but all behavior still runs through server-side command registration, vanilla item components, and a server-side damage mixin. Core constants and damage rules live in a small helper class so they can be unit-tested without Minecraft runtime setup.

## Testing

Unit tests cover the pure combat/item constants:

- Damage triples for marked Pyro Axe hits.
- Non-Pyro Axe hits keep normal damage.
- Pyro Axe attack speed is 13.

Build verification compiles the Fabric mod against Minecraft 26.1.2 and Java 25.

## Notes From Recovered Bukkit Jar

The recovered Bukkit jar used a diamond axe named `Pyroaxe`, lore `I come from the iron hills.`, Sharpness 5, Fire Aspect 2, and anvil sounds. Its bytecode tripled damage whenever the held item lore contained `hills`, regardless of whether the victim was burning. The Fabric remake intentionally follows the shop/Cosmic behavior instead: tripled damage requires the target to be burning.

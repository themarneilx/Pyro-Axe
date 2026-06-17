# PyroAxe Fabric Implementation Plan

> **For agentic workers:** REQUIRED SUB-SKILL: Use superpowers:subagent-driven-development (recommended) or superpowers:executing-plans to implement this plan task-by-task. Steps use checkbox (`- [ ]`) syntax for tracking.

**Goal:** Build a server-compatible Fabric 26.1.2 mod that gives players a marked Pyro Axe and triples damage on Pyro Axe hits.

**Architecture:** Use a standard Fabric Loom Java project with no client entrypoint and no custom item registry. Use `environment: "*"` so singleplayer integrated servers load the command, while keeping the implementation functionally server-only. Keep pure constants and combat math in `PyroAxeRules`, create vanilla marked axes in `PyroAxeItems`, register `/pyroaxe` in `PyroAxeMod`, and apply the damage multiplier with a server-side combat hook or mixin.

**Tech Stack:** Minecraft 26.1.2, Fabric Loader 0.19.3, Fabric API 0.151.0+26.1.2, Loom 1.16-SNAPSHOT, Java 25, JUnit 5.

---

### Task 1: Project Scaffold

**Files:**
- Create: `settings.gradle`
- Create: `build.gradle`
- Create: `gradle.properties`
- Create: `src/main/resources/fabric.mod.json`
- Create: `LICENSE`

- [ ] Create a Fabric 26.1.2 Gradle project using the current Fabric example conventions.
- [ ] Set `environment` to `*` in `fabric.mod.json` so singleplayer loads the integrated-server command.
- [ ] Set the author to `themarneilx`.
- [ ] Set Java source and target compatibility to 25.
- [ ] Add JUnit 5 dependencies and configure `test`.

### Task 2: Core Rules Test First

**Files:**
- Create: `src/test/java/com/themarneilx/pyroaxe/PyroAxeRulesTest.java`
- Create after failing test: `src/main/java/com/themarneilx/pyroaxe/PyroAxeRules.java`

- [ ] Write failing tests for burning damage tripling, normal damage preservation, and attack speed 13.
- [ ] Run tests and verify they fail because `PyroAxeRules` does not exist.
- [ ] Implement `PyroAxeRules` with constants and pure helper methods.
- [ ] Run tests and verify they pass.

### Task 3: Server Mod Wiring

**Files:**
- Create: `src/main/java/com/themarneilx/pyroaxe/PyroAxeMod.java`
- Create: `src/main/java/com/themarneilx/pyroaxe/PyroAxeItems.java`
- Create or update: `src/main/resources/pyroaxe.mixins.json`
- Create if needed: `src/main/java/com/themarneilx/pyroaxe/mixin/LivingEntityMixin.java`

- [ ] Register `/pyroaxe` as a server command requiring permission level 2.
- [ ] Give the executing player a vanilla diamond axe with custom name, lore, enchantments, attack speed 13, and a hidden marker.
- [ ] Detect marked Pyro Axes by hidden marker, not display text.
- [ ] Triple damage only when attacker uses a marked Pyro Axe.
- [ ] Play anvil land, anvil break, and zombie wooden door break sounds on successful marked Pyro Axe hits.

### Task 4: Build Verification

**Files:**
- Generated if possible: `gradlew`
- Generated if possible: `gradle/wrapper/gradle-wrapper.properties`
- Generated if possible: `gradle/wrapper/gradle-wrapper.jar`

- [ ] Use Gradle 9.4.1 or the generated wrapper.
- [ ] Run `./gradlew test`.
- [ ] Run `./gradlew build`.
- [ ] If compile errors reveal changed 26.1.2 method names, inspect resolved Minecraft/Fabric classes and adjust the wiring without changing the approved behavior.

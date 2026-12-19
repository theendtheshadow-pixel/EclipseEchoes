# EclipseEchoes / 影蚀回响

Minecraft 1.20.1 Forge mod prototype. **Mod ID:** `eclipseechoes` · **Java:** 17 · **Forge:** `47.2.0` · **Gradle:** `8.8`.

## Build locally

Install JDK 17 and Gradle 8.8, then run:

```bash
gradle --no-daemon build
```

The JAR is produced in `build/libs/`.

## GitHub Actions

The workflow at `.github/workflows/build.yml` runs on pushes to `main`/`master`, pull requests, and manual dispatch. It builds the project and uploads the JAR as the `EclipseEchoes-<commit>` artifact.

## Included prototype content

- Shadow Ore and Deep Shadow Ore blocks
- Shadow Ingot and Shadow Dust materials
- Dusk Edge sword
- Shadow Walker hostile mob and spawn egg
- Lord of the Moonless Void boss prototype (periodic eclipse pulse; pulse respects line of sight)
- Summoning Sigil item that summons the boss
- Void Heart boss drop
- Eclipse Altar block
- English and Simplified Chinese localization

## Known unfinished work

This is the first engineering scaffold, not a finished release. Procedural ore generation, custom animated entity models, boss phases/attacks, a bounded Eclipse Zone and multi-block ritual requirements, balancing, sounds/particles, and an actual in-game Forge client/server test remain outstanding. The current summoning sigil is a simple prototype trigger. No claim is made that the JAR has already been compiled or launched successfully.

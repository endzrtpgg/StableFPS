# StableFPS

A client-side Fabric performance mod for Minecraft Java 1.21.11.

## Current features
- Per-tick particle budget: accepts up to 500 particles per game tick to reduce particle simulation/rendering work in effects-heavy scenes.
- No FPS monitor, overlay, or statistics.
- Never changes render distance automatically.

## Compatibility
- Minecraft: 1.21.11
- Fabric Loader: 0.18.4 or newer
- Java: 21
- Fabric API: 0.141.7+1.21.11
- Intended to coexist with Sodium, Lithium, and FerriteCore; this combination still needs in-game testing.
- Android launchers such as Mojo Launcher are an intended test target, not yet verified.

## Build
Run `gradle build` with Gradle 8.14.3 and Java 21. The mod JAR is written to `build/libs/`. GitHub Actions also builds the project on pushes and pull requests.

## Status
Early development. The particle cap is a first, deliberately small optimization. It may reduce visual particle effects during very busy scenes. More optimizations will be added only when they can be tested for correctness and measured benefit.

StableFPS cannot guarantee 120 FPS; results depend on device, world, settings, and other mods.

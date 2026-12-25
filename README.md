# StableFPS

A client-side Fabric performance mod for Minecraft Java 1.21.11.

## Implemented
- Configurable per-tick particle budget: defaults to 500 particles per game tick. Edit `config/stablefps.json`; use a value from 1 to 10000, or `0` to disable the limit.
- No FPS monitor, overlay, or statistics.
- Never changes the world render distance automatically.

## Planned optimization areas
These are goals, not completed features:
- Entity workload: investigate safe client-side optimizations that do not break entity behavior or visibility.
- Chunk workload: avoid duplicating Sodium's chunk renderer; investigate only compatible work outside Sodium's responsibility.
- Memory pressure: avoid unsafe manual garbage-collection tricks and duplicate FerriteCore's memory optimizations; investigate measurable sources of avoidable allocations.
- Frame-time stability: evaluate changes with repeatable in-game tests rather than promising a fixed FPS.

## Compatibility
- Minecraft: 1.21.11
- Fabric Loader: 0.18.4 or newer
- Java: 21
- Fabric API: 0.141.7+1.21.11
- Intended to coexist with Sodium, Lithium, and FerriteCore; this combination still needs in-game testing.
- Android launchers such as Mojo Launcher are an intended test target, not yet verified.

## Build
Run the Gradle wrapper/build configured by this repository with Java 21. The mod JAR is written to `build/libs/`. GitHub Actions also builds the project on pushes and pull requests.

## Testing status
The current project has only been verified to compile in GitHub Actions. It has not yet been tested in Minecraft or on a Galaxy A54/Android launcher. A successful build does not prove runtime compatibility or a performance improvement.

StableFPS cannot guarantee 120 FPS; results depend on the device, world, settings, and other mods.

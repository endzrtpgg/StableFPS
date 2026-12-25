# StableFPS

A client-side Fabric performance mod for Minecraft Java 1.21.11.

## Goals
- Improve frame-time consistency without changing render distance.
- Avoid unnecessary client-side work where it can be safely measured and optimized.
- Work alongside Sodium, Lithium, and FerriteCore.
- No FPS overlay, monitor, or in-game statistics.

## Compatibility
- Minecraft: 1.21.11
- Loader: Fabric
- Java: 21
- Intended environment: Android launchers such as Mojo Launcher (device/runtime compatibility still needs testing).

## Build
Run `./gradlew build` (Windows: `gradlew.bat build`). The mod JAR is written to `build/libs/`.

## Status
Early project scaffold. Performance changes will be added only after they can be tested for correctness and measured benefit. StableFPS cannot guarantee 120 FPS; results depend on device, world, settings, and other mods.

## Important
StableFPS does not automatically lower render distance and does not add an FPS monitor.

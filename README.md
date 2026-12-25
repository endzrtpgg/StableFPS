# StableFPS

A client-side Fabric performance mod for Minecraft Java 1.21.11. Its current optimization is deliberately small and conservative: it limits incoming particle additions to reduce particle-heavy workload spikes.

## Implemented

- Per-client-tick particle-addition budget, default **500**.
- Configuration is created at `config/stablefps.json` on first launch.
- Set `maxParticlesPerTick` to a value from `1` to `10000`; set it to `0` to disable the limit.
- The budget counter resets at the start of each client tick and never grows beyond the configured budget.
- The admission counter and configuration-value validation are isolated in Minecraft-independent classes. Automated unit tests cover limits, reset behavior, unlimited mode, concurrent requests, and configuration boundaries.
- No FPS monitor, overlay, or statistics are displayed.
- World render distance is never changed automatically.

Example configuration:

```json
{
  "maxParticlesPerTick": 500
}
```

**Visual trade-off:** when the budget is reached, additional particle additions during that tick are discarded. This can reduce visual effects in particle-heavy scenes. Set the value to `0` if you prefer the full particle effects.

## Not implemented

The following are not claimed as features because they need profiling and compatibility testing before safe implementation:

- Entity workload changes: skipping or throttling entity updates can break AI, animation, interpolation, or gameplay behavior.
- Chunk rendering changes: StableFPS does not replace or duplicate Sodium's renderer.
- Memory management tricks: it does not force garbage collection or duplicate FerriteCore's memory optimizations.
- Fixed-FPS or frame-time guarantees: performance depends on device, world, settings, and other installed mods.

Lithium, Sodium, and FerriteCore should remain responsible for the optimizations they already provide.

## Compatibility

- Minecraft: 1.21.11
- Fabric Loader: 0.18.4 or newer
- Java: 21
- Fabric API: 0.141.7+1.21.11
- Intended to coexist with Sodium, Lithium, and FerriteCore; this combination still needs in-game testing.
- Android launchers such as Mojo Launcher are an intended test target, not yet verified.

## Build and tests

Run `gradle clean build --no-daemon` with Java 21. The build runs the JUnit tests and packages the mod JAR in `build/libs/`. GitHub Actions performs the same build on pushes, pull requests, and manual dispatches.

## Testing status

Automated unit tests cover the particle-budget logic. A successful CI build verifies compilation, those unit tests, and packaging only. It does not prove that the mod loads correctly in Minecraft, that the mixin behaves correctly at runtime, or that FPS improves. The project has not yet been verified in-game or on a Galaxy A54/Android launcher.

StableFPS cannot guarantee 120 FPS. Test particle-heavy and ordinary scenes with the same world, settings, and mod list before and after enabling the mod.

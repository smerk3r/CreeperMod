# Creeper Optimizer

Client-side performance controls for Minecraft Java Edition.

## Target
- Minecraft Java Edition 1.21.11
- Fabric Loader
- Java 21
- Fabric API 0.141.7+1.21.11

## Controls
- **Right Shift** — open the Creeper Optimizer menu.
- Every feature can be enabled or disabled separately.
- Settings are stored in `.minecraft/config/creeper-optimizer.properties`.

## Features in 0.1.0
- **Reduced Particles** — switches Minecraft's particle setting to Minimal and restores the previous value when disabled.
- **Entity Distance** — temporarily lowers entity distance scaling and restores the previous value when disabled.
- **Dynamic FPS** — restores the user's FPS limit while focused and limits Minecraft to 30 FPS while unfocused.

The mod changes existing Minecraft options and remembers their previous values so they can be restored. Performance gains depend on hardware, world, settings and other installed mods; no fixed FPS increase is guaranteed.

## Build
Use Java 21 and Gradle 9.2.1 or newer:

```bash
gradle build --no-daemon
```

The installable mod JAR is created in `build/libs/`.

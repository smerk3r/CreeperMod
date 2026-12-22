# CreeperMOD

Client-side Minecraft optimization project.

## Target
- Minecraft Java Edition 1.21.11
- Fabric Loader
- Java 21
- Fabric API 0.141.7+1.21.11

## Build
Use Java 21 and Gradle 9.2.1 or newer:

```bash
gradle build
```

The mod JAR is created in `build/libs/`.

## Current build (0.1.0)
- Open the menu with **0**.
- Russian GUI with Functions, Settings and Assistant sections.
- Settings are stored in `.minecraft/config/creepermod.properties`.
- The UI labels unfinished rendering/cache modules as in development. They are not falsely presented as active optimizations yet.

## Roadmap
- Profile entity visibility and add conservative occlusion culling.
- Add a piston/block-entity cache with correct invalidation.
- Add optional adaptive fog and render-distance controls.
- Add contextual creeper hints.
- Test optional Sodium and VulkanMod compatibility separately.

No FPS increase is guaranteed; results depend on the machine, world and mod list.

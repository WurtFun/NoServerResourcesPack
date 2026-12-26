# NoServerResourcesPack (Minecraft 26.3)

A client-side Fabric mod for Minecraft 26.3.

When enabled, the mod intercepts a server resource-pack push, skips Minecraft's normal download/load handling, and reports `ACCEPTED` followed by `SUCCESSFULLY_LOADED` to the server. When disabled, the packet is handled by vanilla Minecraft.

## Build requirements

- JDK 25
- Gradle Wrapper (Gradle 9.6.0)
- Fabric Loom 1.17.21

Build with:

```bash
./gradlew clean build
```

On Windows:

```powershell
.\gradlew.bat clean build
```

The output JAR is placed in `build/libs/`.

## Configuration

Install Mod Menu to get a configuration button. The button toggles the behavior and saves the value to:

```text
.minecraft/config/noserverresourcespack/noserverresourcespack.properties
```

The default is `enabled=true`.

- `enabled=true`: skip the actual resource-pack download/load and send the two success statuses.
- `enabled=false`: leave the resource-pack packet to vanilla Minecraft.

## Version policy

This branch targets Minecraft 26.3 only. Older Minecraft versions are no longer built from this branch.

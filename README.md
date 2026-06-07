# CrystalOptimizer

Fabric client mod for Minecraft 26.1.2 that speeds up end crystal placement.

## Requirements

- Minecraft 26.1.2
- Fabric Loader 0.19.3 or newer
- Fabric API for Minecraft 26.1.2
- Java 25 JDK for building

## Build

From the project root:

```bash
./gradlew build
```

The build is configured to use a Java 25 toolchain. If Java 25 is not installed, Gradle can download one automatically during the build.

If automatic toolchain download is disabled on your machine, install a Java 25 JDK and point `JAVA_HOME` at it:

```bash
JAVA_HOME=/path/to/jdk-25 ./gradlew build
```

If `./gradlew` is not executable on your system, run:

```bash
bash gradlew build
```

The built mod jar will be in:

```text
build/libs/
```

Use the jar without `-sources` in the name.

## Install

1. Install Minecraft 26.1.2.
2. Install Fabric Loader 0.19.3 or newer for Minecraft 26.1.2.
3. Download/install Fabric API for Minecraft 26.1.2.
4. Build this project.
5. Copy the built jar from `build/libs/` into your Minecraft `mods` folder.
6. Start Minecraft with the Fabric profile.

## In Game

Run this client command to toggle the optimizer:

```text
/PsychodreamsCrystal
```

## Compatibility

Do not use this mod together with antiCrystalRefresh mods. Running both can over-reduce crystal refresh behavior beyond the intended balance.

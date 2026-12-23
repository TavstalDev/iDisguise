# iDisguise
Plugin for CraftBukkit/Spigot 1.8–26.1 and Paper/Purpur 1.18–1.21.

## Basic information
This plugin allows you to turn into almost every entity that exists in Minecraft.
Original version can be found here: https://www.spigotmc.org/resources/idisguise.5509/

## Building from source

This project has been migrated to **Gradle (Kotlin DSL)**.

> **Important:** You must install the required Spigot NMS artifacts into your local Maven repository **before** the project can compile. The legacy NMS implementation modules depend on `org.spigotmc:spigot` artifacts for specific Minecraft versions, and those artifacts are not available from public repositories.

### Prerequisites

- **Git** (required by BuildTools)
- **JDK 8** (for building Spigot 1.8–1.16.5 artifacts)
- **JDK 17** (for building the Spigot 1.17.1 artifact and for building the project)
- A JDK compatible with the Gradle toolchains used by this project (Gradle can provision toolchains automatically if configured)

### Step 1: Download BuildTools

Download BuildTools from the official SpigotMC wiki:
- Wiki / instructions: https://www.spigotmc.org/wiki/buildtools/
- Direct JAR download: https://hub.spigotmc.org/jenkins/job/BuildTools/lastSuccessfulBuild/artifact/target/BuildTools.jar

The `.jar` works on every OS and is the recommended option for this tutorial. (Windows users may also use the `.exe` wrapper if they prefer, but the commands below use the `.jar`.)

Place `BuildTools.jar` in an **empty directory**. BuildTools creates multiple folders/files while building, so keeping it isolated makes cleanup easy. After you have successfully built the last required version, you can delete the BuildTools working directory; all necessary artifacts will already be installed in your local Maven repository (usually `~/.m2/repository` on Linux/macOS or `%USERPROFILE%\.m2\repository` on Windows).

### Step 2: Build the required Spigot versions with BuildTools

Run BuildTools once for **each** required Minecraft version. Use the Java version that matches the target Minecraft version:

- **Java 8** for Minecraft **1.8 → 1.16.5**
- **Java 17** for Minecraft **1.17.1**

The exact versions required by this project's Gradle modules are:

| Minecraft version (`--rev`) | NMS module | Required Java |
|---|---|---|
| `1.8` | `idisguise-impl-v1_8_R1` | Java 8 |
| `1.8.3` | `idisguise-impl-v1_8_R2` | Java 8 |
| `1.8.8` | `idisguise-impl-v1_8_R3` | Java 8 |
| `1.9` | `idisguise-impl-v1_9_R1` | Java 8 |
| `1.9.4` | `idisguise-impl-v1_9_R2` | Java 8 |
| `1.10.2` | `idisguise-impl-v1_10_R1` | Java 8 |
| `1.11.2` | `idisguise-impl-v1_11_R1` | Java 8 |
| `1.12.2` | `idisguise-impl-v1_12_R1` | Java 8 |
| `1.13` | `idisguise-impl-v1_13_R1` | Java 8 |
| `1.13.2` | `idisguise-impl-v1_13_R2` | Java 8 |
| `1.14.4` | `idisguise-impl-v1_14_R1` | Java 8 |
| `1.15.2` | `idisguise-impl-v1_15_R1` | Java 8 |
| `1.16.1` | `idisguise-impl-v1_16_R1` | Java 8 |
| `1.16.3` | `idisguise-impl-v1_16_R2` | Java 8 |
| `1.16.5` | `idisguise-impl-v1_16_R3` | Java 8 |
| `1.17.1` | `idisguise-impl-v1_17_R1` | Java 17 |

#### Example command (Linux)

```bash
# Java 8 example (run once per 1.8-1.16.5 version listed above)
SHELL=/bin/bash /usr/lib/jvm/java-8-openjdk/bin/java -Xms512M -jar BuildTools.jar --nogui --rev 1.8.8

# Java 17 example (for 1.17.1)
SHELL=/bin/bash /usr/lib/jvm/java-17-openjdk/bin/java -Xms512M -jar BuildTools.jar --nogui --rev 1.17.1
```

Adjust the Java executable path to match your system.

#### Example command (Windows, PowerShell/CMD)

```bat
REM Java 8 example (run once per 1.8-1.16.5 version listed above)
"C:\Path\To\jdk8\bin\java.exe" -Xms512M -jar BuildTools.jar --nogui --rev 1.8.8

REM Java 17 example (for 1.17.1)
"C:\Path\To\jdk17\bin\java.exe" -Xms512M -jar BuildTools.jar --nogui --rev 1.17.1
```

> **Tip:** You must repeat the BuildTools command for every version in the table above. If you skip a version, the corresponding `idisguise-impl-*` module will fail to compile because its `org.spigotmc:spigot:<version>-R0.1-SNAPSHOT` dependency will be missing from your local Maven repository.

### Step 3: Build the project

After all required Spigot artifacts are installed in your local Maven repository, you can build the project with Gradle:

```bash
# Build the shaded plugin jar
gradle :idisguise:shadowJar

# Build everything
gradle build

# Publish to your local Maven repository
gradle publishToMavenLocal
```

The final shaded plugin jar is located at:
`idisguise/build/libs/idisguise-<version>.jar`

## Repository notes
This is a fork of a fork, maintained for my personal use. I keep the source code publicly available in case it is useful to others in the future.

Many of the current changes in this repository are not mine. It is up to the original author of the original fork to decide whether to open a PR to the original project.

## Notes
- The project is a multi-module build: the main `idisguise` module shades the version-specific implementation modules.
- The legacy NMS implementation modules depend on `org.spigotmc:spigot` (NMS) artifacts for their respective versions; those artifacts must be available in your local Maven repository (e.g. via BuildTools) for a full compile.
- After a successful BuildTools run, the generated artifacts are stored in your local Maven repository, so you can safely delete the BuildTools working directory to free up disk space.

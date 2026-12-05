# Boxrift Block Engine

![Boxrift gameplay screenshot](docs/images/tetris-style-game.png)

## Prerequisites

- Install a Java 17 JDK and make it available as `java` (or set `JAVA_HOME` to its installation directory).
- Keep the Gradle wrapper files in the checkout, including `gradle/wrapper/gradle-wrapper.jar`.

## Run

From the repository root, run either desktop frontend:

```sh
./gradlew :app-launcher:run
./gradlew :libgdx-desktop:run
```

The first command launches the JavaFX app; the second launches the LibGDX desktop app. The Gradle wrapper downloads Gradle 8.14 on first use.

### Goal

Build block-based games by composing rules instead of hardcoding behavior.

### Overview

A rules-first game engine for block-based games.

The engine provides:

- A generic block and board model
- A deterministic game loop
- Modular, pluggable rules
- Platform adapters (LibGDX, JavaFX)

Games are created by composing rules, not rewriting logic.

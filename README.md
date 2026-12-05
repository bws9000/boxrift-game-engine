# Boxrift Block Engine

![Boxrift gameplay screenshot](docs/images/tetris-style-game.png)

## Prerequisites

- Install a Java 17 JDK and make it available as `java` (or set `JAVA_HOME` to its installation directory).

## Run

From the repository root, run either desktop frontend:

```sh
./gradlew :app-launcher:run
./gradlew :libgdx-desktop:run
```

The first command launches the JavaFX app; the second launches the LibGDX desktop app.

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

### Understanding a game tick

Start with the Javadocs in [GameManager](blockengine/src/main/java/com/burtsnyder/boxrift/blockengine/core/engine/GameManager.java), then follow the [simulation clock](blockengine/src/main/java/com/burtsnyder/boxrift/blockengine/core/engine/timer/FrameSimulationClock.java) and [rule scheduler](blockengine/src/main/java/com/burtsnyder/boxrift/blockengine/core/rules/RuleScheduler.java). Rules share [game state](blockengine/src/main/java/com/burtsnyder/boxrift/blockengine/core/engine/GameState.java) and use [transition gates](blockengine/src/main/java/com/burtsnyder/boxrift/blockengine/core/engine/state/gates/TransitionGate.java) to coordinate actions such as clearing rows.

### API documentation

Generate the Javadocs for all modules from the repository root:

```sh
./gradlew aggregateJavadoc
```

Open `docs/javadoc/index.html` in a browser to read them locally.

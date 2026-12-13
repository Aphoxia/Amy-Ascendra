# Amy Ascendra

**Project report**\
Programming Methodology · Chulalongkorn University

Amy Ascendra is a single-player, 2D bullet hell game built in Java and JavaFX. Play as Amy, dodge incoming projectiles and defeat Constella across four phases before Amy runs out of health.

**GitHub revision reviewed** [`a5f8458`](https://github.com/Aphoxia/Amy-Ascendra/commit/a5f84586fa66d29b537ec2d549b0cfc192b8886d) · 13 December 2026 · [Current main history](https://github.com/Aphoxia/Amy-Ascendra/commits/main/)

<!-- github-only -->
[Download PDF](Amy-Ascendra-Report.pdf) · [Player guide](#1-player-guide) · [JavaDoc](#2-javadoc) · [UML](#3-uml-class-diagrams) · [Testing](#4-testing)
<!-- /github-only -->

![Amy Ascendra title screen with the Z prompt](../Project%20Details/UI/title-screen.png)

## 1. Player guide

### 1.1 Install and launch

1. Install **JDK 25** and Git. Run `java -version` to check that the terminal uses Java 25. Use a desktop session that can open a JavaFX window. The first run needs internet access to download Gradle and its dependencies.
2. Clone the project and open its folder.

   ```sh
   git clone https://github.com/Aphoxia/Amy-Ascendra.git
   cd Amy-Ascendra
   ```
3. Launch from the project folder. Use `sh ./gradlew run` on macOS or Linux, or `.\gradlew.bat run` in Windows PowerShell. When the title screen appears, press **Z** to enter the arena.

**Download and run** · [Amy Ascendra JAR](https://github.com/Aphoxia/Amy-Ascendra/releases/download/build-a5f8458/Amy-Ascendra.jar) and [JavaFX setup](https://github.com/Aphoxia/Amy-Ascendra/blob/main/Project%20Details/SETUP.md#run-the-game-jar).

**IntelliJ IDEA** · Open the folder containing `build.gradle.kts` as a Gradle project. Set both **Project SDK** and **Gradle JVM** to JDK 25, sync with the Gradle Wrapper, then run the Gradle **run** task. The application starts at `main.Main`.

<!-- page -->

### 1.2 Play a round

1. Press **Z** at the title screen and wait for Amy and Constella to enter the arena.
2. Hold **Z** to fire while moving. Keep Amy below Constella so that your shots can reach the boss. Read approaching bullet patterns and move through the gaps.
3. Hold **Shift** for finer movement through tight gaps. The marker at Amy’s center shows her collision hitbox.
4. Watch the **Ultimate gauge**. Press **X** when it is full for a screen clear and a damage boost. Keep shooting during the boost.

| Input during the fight | Action |
| --- | --- |
| **WASD** or **arrow keys** | Move Amy in the arena. |
| **Z**, held | Fire continuously. |
| **Shift**, held | Enter Focus mode, slow movement and show Amy’s hitbox. Release to return to normal movement. |
| **X** | Activate Ultimate when the gauge is full. |

![Combat arena with Constella’s health above it and Amy’s status panel on the right](../Project%20Details/UI/gameplay-hud.png)

#### Read the game screen

- **Top of the arena** · Constella’s health bar shows progress toward the next phase.
- **Right panel** · Score, elapsed combat time, Amy’s HP and the Ultimate gauge. Amy starts with **30 HP**. A damaging hit costs **1 HP** and gives her a brief recovery window.
- **Center and left panel** · The center is the play area. The left panel lists movement, shooting, Shift for Focus, and Ultimate. Use the Focus marker at Amy’s center to judge close dodges.

<!-- page -->

### 1.3 Focus mode, Ultimate and boss phases

| Focus mode | Ultimate |
| --- | --- |
| ![Amy’s small hitbox marker in Focus mode](../Project%20Details/UI/focus-mode.png) | ![Amy’s portrait and concert effects during Ultimate](../Project%20Details/UI/ultimate.png) |
| Hold **Shift** to make small adjustments while dodging. | When the gauge is full, press **X**. The concert effects show that Ultimate is active. |

The gauge takes about **60 seconds** of gameplay to fill from empty. Activation clears Constella’s bullets already on screen. For **30 seconds**, each hit deals **30 damage** and earns **10 points**, up from **15 damage** and **5 points** per hit. Constella can fire new bullets during Ultimate. The gauge starts charging again after the effect ends.

Constella starts with **150,000 HP**. Her first three phases use different pools of attack patterns, so the sequence can change each run.

| Phase | Starts when | What to expect |
| --- | --- | --- |
| **1** | The fight begins | Constella enters the arena and uses the first pool of attacks. |
| **2** | Boss HP is below **70%** | A new pool adds different projectile formations. |
| **3** | Boss HP is below **35%** | The next pool includes waves of moving stars from the arena edges. |
| **4** | Boss HP is below **5%** | A scripted final attack adds successive star volleys until the boss is defeated. |

A phase change clears the boss bullets already on screen and adds a score bonus. On victory, a time bonus of up to **100,000 points** decreases with combat time and reaches zero at ten minutes.

<!-- page -->

### 1.4 Results, retry and exit

| Victory | Game over |
| --- | --- |
| ![Victory screen showing the final score, elapsed time and return prompt](../Project%20Details/UI/victory.png) | ![Game over screen showing the final score, elapsed time and retry and return prompts](../Project%20Details/UI/game-over.png) |
| Reduce Constella’s HP to **0**. After the result prompt appears, press **X** to return to the title screen. | Amy loses when her HP reaches **0**. After the result prompt appears, press **Z** to retry or **X** to return to the title screen. |

Both screens show the final **score** and **elapsed time**. Starting or retrying a round resets the score, timer, health and Ultimate gauge. Close the application window to exit.

### 1.5 Troubleshooting

| If this happens | What to check |
| --- | --- |
| Gradle reports that Java 25 is missing. | Check `java -version`. Set `JAVA_HOME` or IntelliJ’s Gradle JVM to the JDK 25 installation. |
| macOS or Linux denies permission to run the Wrapper. | Run `sh ./gradlew run` from the project folder. |
| Gradle or JavaFX cannot download. | Check internet access, then rerun the Wrapper from the project folder. |
| The game window ignores a key. | Click the game window to focus it. On a result screen, wait for the relevant key prompt. |

## 2. JavaDoc

[Open the Amy Ascendra JavaDoc](https://raw.githack.com/Aphoxia/Amy-Ascendra/main/report/javadoc/index.html). The reference covers the 12 production packages, all 69 types and their declared members, including private members. Use the search box, package list or class index to find a declaration.

[Download JavaDoc for offline use](https://github.com/Aphoxia/Amy-Ascendra/raw/refs/heads/main/report/Amy-Ascendra-JavaDoc.zip). Extract the ZIP and open `javadoc/index.html` in a browser.

<!-- page -->

## 3. UML class diagrams

The UML diagrams cover **69 production types** across **12 packages**. The management, entity, and projectile diagrams reflect the current combined PlantUML source. Larger diagrams have separate detail views. Select any image to open it at full size. In the original diagrams, `Phase` refers to `Boss.Phase` and `ParticleSystem$Flash` refers to `ParticleSystem.Flash`.

[Current combined PlantUML diagram](https://github.com/Aphoxia/Amy-Ascendra/blob/a5f84586fa66d29b537ec2d549b0cfc192b8886d/src/main/resources/UML/OVERALL.puml) · [Original package diagrams and PNG exports](https://github.com/Aphoxia/Amy-Ascendra/tree/73e32fc7b7129aee07257047ce7292e872da46f4/src/main/resources/UML)

### 3.1 Application and game loop

`Main` launches the JavaFX window. `Game` advances the simulation and draws each frame.

[![Original Main UML diagram](../src/main/resources/UML/Main.png)](https://github.com/Aphoxia/Amy-Ascendra/blob/73e32fc7b7129aee07257047ce7292e872da46f4/src/main/resources/UML/Main.png)

<!-- page -->

### 3.2 Game management, keyboard input and audio

`GameManager` manages screen state, score and elapsed time. `KeyBoardInput` tracks held keys. `SoundManager` manages sound effects and music.

[![Management and keyboard input UML diagram](uml/management-current.png)](uml/management-current.png)

<!-- page -->

### 3.3 Combat entities and spawners

`Player`, `Boss` and `BaseSpawner` extend `Entity`. The moving spawner classes extend `BaseSpawner` and implement `IResetMove`.

[![Entity and PrefabPattern UML diagram](uml/entities-current.png)](uml/entities-current.png)

<!-- page -->

#### Entity and player · detail

[![Entity and player · detail in the team’s original PlantUML style](uml/player-entity-detail.png)](uml/player-entity-detail.png)

<!-- page -->

#### Boss and phase enum · detail

[![Boss and phase enum · detail in the team’s original PlantUML style](uml/boss-entity-detail.png)](uml/boss-entity-detail.png)

<!-- page -->

#### Base spawner and movement interface · detail

[![Base spawner and movement interface · detail in the team’s original PlantUML style](uml/spawner-base-detail.png)](uml/spawner-base-detail.png)

<!-- page -->

#### Bound and bounce spawners · detail

[![Bound and bounce spawners · detail in the team’s original PlantUML style](uml/spawner-bound-bounce-detail.png)](uml/spawner-bound-bounce-detail.png)

<!-- page -->

### 3.4 Projectile logic

The `ProjectiesLogic` package defines projectile configuration, firing patterns, emission and pooling.

[![Projectile logic UML diagram](uml/projectiles-current.png)](uml/projectiles-current.png)

<!-- page -->

#### Projectile and object pool · detail

[![Projectile and object pool · detail in the team’s original PlantUML style](uml/projectile-pool-detail.png)](uml/projectile-pool-detail.png)

<!-- page -->

#### Projectile emission · detail

[![Projectile emission · detail in the team’s original PlantUML style](uml/projectile-spawner-detail.png)](uml/projectile-spawner-detail.png)

<!-- page -->

#### Projectile and spawner configuration · detail

[![Projectile and spawner configuration · detail in the team’s original PlantUML style](uml/projectile-config-detail.png)](uml/projectile-config-detail.png)

<!-- page -->

### 3.5 Boss states

`BossState` defines the common API for Constella’s entrance, phase transitions, attack patterns and defeat.

[![Original BossStates UML diagram with the interface and all 24 implementations](../src/main/resources/UML/BOSS_STATE_UML.png)](https://github.com/Aphoxia/Amy-Ascendra/blob/73e32fc7b7129aee07257047ce7292e872da46f4/src/main/resources/UML/BOSS_STATE_UML.png)

#### Boss-state interface and transitions · detail

[![Boss-state interface and transitions · detail in the team’s original PlantUML style](uml/boss-transition-detail.png)](uml/boss-transition-detail.png)

<!-- page -->

#### Phase 1 attacks · detail (1 of 2)

[![Phase 1 attacks · detail (1 of 2) in the team’s original PlantUML style](uml/phase-1a-detail.png)](uml/phase-1a-detail.png)

#### Phase 1 attacks · detail (2 of 2)

[![Phase 1 attacks · detail (2 of 2) in the team’s original PlantUML style](uml/phase-1b-detail.png)](uml/phase-1b-detail.png)

<!-- page -->

#### Phase 2 attacks · detail (1 of 2)

[![Phase 2 attacks · detail (1 of 2) in the team’s original PlantUML style](uml/phase-2a-detail.png)](uml/phase-2a-detail.png)

#### Phase 2 attacks · detail (2 of 2)

[![Phase 2 attacks · detail (2 of 2) in the team’s original PlantUML style](uml/phase-2b-detail.png)](uml/phase-2b-detail.png)

<!-- page -->

#### Phase 3 attacks · detail (1 of 2)

[![Phase 3 attacks · detail (1 of 2) in the team’s original PlantUML style](uml/phase-3a-detail.png)](uml/phase-3a-detail.png)

<!-- page -->

#### Phase 3 attacks · detail (2 of 2)

[![Phase 3 attacks · detail (2 of 2) in the team’s original PlantUML style](uml/phase-3b-detail.png)](uml/phase-3b-detail.png)

<!-- page -->

### 3.6 Collision, visual effects, sprite loading and sound

The `System`, `SpriteLoader` and `Sound` packages cover collision checks, particle effects, screen shake, sprite data and audio identifiers.

[![Original System, SpriteLoader and Sound UML diagram](../src/main/resources/UML/SYSTEM.png)](https://github.com/Aphoxia/Amy-Ascendra/blob/73e32fc7b7129aee07257047ce7292e872da46f4/src/main/resources/UML/SYSTEM.png)

<!-- page -->

#### Collision and visual effects · detail

[![Collision and visual effects · detail in the team’s original PlantUML style](uml/collision-system-detail.png)](uml/collision-system-detail.png)

#### Sound identifiers and buses · detail

[![Sound identifiers and buses · detail in the team’s original PlantUML style](uml/sound-detail.png)](uml/sound-detail.png)

<!-- page -->

#### Sprite loading and projectile types · detail

[![Sprite loading and projectile types · detail in the team’s original PlantUML style](uml/sprites-detail.png)](uml/sprites-detail.png)

<!-- page -->

### 3.7 User interface

The `UI` package draws the arena, HUD, character portraits, title screen and result screens.

[![Original UI UML diagram](../src/main/resources/UML/UIUML.png)](https://github.com/Aphoxia/Amy-Ascendra/blob/73e32fc7b7129aee07257047ce7292e872da46f4/src/main/resources/UML/UIUML.png)

<!-- page -->

### 3.8 Utilities

`Settings` holds game constants. `Utility` provides shared calculations and asset loading. `TimedAction` schedules callbacks for boss patterns.

[![Original Utils UML diagram](../src/main/resources/UML/UtilsUML.png)](https://github.com/Aphoxia/Amy-Ascendra/blob/73e32fc7b7129aee07257047ce7292e872da46f4/src/main/resources/UML/UtilsUML.png)

<!-- page -->

## 4. Testing

JUnit Jupiter runs through Gradle on JDK 25. The full suite passed on macOS. The suite advances simulation time explicitly so it can check behavior immediately before and at a boundary.

| Area | Automated checks |
| --- | --- |
| Boss and game state | Checks attack timings and re-entry, phase thresholds, victory and time bonuses, and selection from the current phase while excluding the previous two attacks. Checks result-screen input and fades separately through `GameManager`. |
| Collision and damage | Checks circle boundaries, accepted and ignored hits, and one- and two-second player invulnerability. A boss hit deals 15 damage and scores 5 normally, or deals 30 damage and scores 10 during Ultimate. |
| Player and Ultimate | Checks arena bounds, Focus speed, keyboard-controlled firing after initialization, full-charge and playing-state requirements, bullet clearing, and expiration at 30 seconds. |
| Projectiles, spawners, and effects | Checks movement, burst timing, edge behavior, projectile pooling, flash expiration and reuse, and screen-shake timing. |
| Input and utilities | Checks held keys, timed callbacks, coordinate conversions, easing, and random bounds. |

Run `sh ./gradlew test` on macOS or Linux or `.\gradlew.bat test` in Windows PowerShell. Gradle writes the results to `build/reports/tests/test/index.html`. A desktop session allows the JavaFX toolkit to initialize.

The full game loop, screen layout, rendered effects, and audio playback quality are covered by manual playthroughs. See the [test map and run instructions](../Project%20Details/TESTING.md) for the individual cases and the firing test's startup setup.

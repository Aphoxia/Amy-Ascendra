# Amy Ascendra

**Project report**\
Programming Methodology · Chulalongkorn University

Amy Ascendra is a single-player, 2D bullet hell game built in Java and JavaFX. Play as Amy, dodge incoming projectiles and defeat Constella across four phases before Amy runs out of health.

**GitHub revision reviewed** [`38ba1a2`](https://github.com/Aphoxia/Amy-Ascendra/commit/38ba1a2b37b4e63731f2ca133702edd916b313ff) · 13 December 2026 · [Current main history](https://github.com/Aphoxia/Amy-Ascendra/commits/main/)

<!-- github-only -->
[Download PDF](Amy-Ascendra-Report.pdf) · [Player guide](#1-player-guide) · [JavaDoc](#2-javadoc) · [UML](#3-uml-class-diagrams)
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
- **Center and left panel** · The center is the play area. The left panel lists movement, shooting and Ultimate controls. Use the Focus marker at Amy’s center to judge close dodges.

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

The diagrams cover **69 production types across 12 packages**. They follow the team's original PlantUML groups, with class members checked against the Java source at the revision above. Each diagram opens as a vector image that can be enlarged in the browser.

[Team's PlantUML files and original exports](https://github.com/Aphoxia/Amy-Ascendra/tree/38ba1a2b37b4e63731f2ca133702edd916b313ff/src/main/resources/UML)

**Notation** · `+` public, `-` private, `#` protected, `~` package access, underline static. A solid line with a hollow triangle denotes inheritance. A dashed line with a hollow triangle denotes an interface implementation.

### 3.1 Application relationships

[![Application and game-loop UML relationships](uml/app-relations.svg)](uml/app-relations.svg)

### 3.2 Combat relationships

[![Entity inheritance, boss state references and spawner interface realization](uml/combat-relations.svg)](uml/combat-relations.svg)

<!-- page -->

### 3.3 Application and game loop

`Main` launches JavaFX and `Game` runs the fixed-step simulation. Their JavaFX base classes are shown in the overview.

[![UML class diagram for Application and game loop](uml/application.svg)](uml/application.svg)

<!-- page -->

### 3.4 Game management, input and audio

`GameManager` manages the game state, score and timer. `KeyBoardInput` tracks held keys, and `SoundManager` manages playback.

[![UML class diagram for Game management, input and audio](uml/managers.svg)](uml/managers.svg)

<!-- page -->

### 3.5 Entity and player

`Player` extends `Entity` and adds keyboard movement, shots, Focus mode and hit recovery.

[![UML class diagram for Entity and player](uml/player.svg)](uml/player.svg)

<!-- page -->

### 3.6 Boss and health phases

`Boss` extends `Entity`. Its nested enum `Boss.Phase` records the boss phases and their score bonuses.

[![UML class diagram for Boss and health phases](uml/boss.svg)](uml/boss.svg)

<!-- page -->

### 3.7 Reusable spawner entities

`BaseSpawner` extends `Entity`. `BounceSpawner`, `BoundSpawner` and `SpeedSpawner` extend `BaseSpawner` and implement `IResetMove`.

[![UML class diagram for Reusable spawner entities](uml/spawners.svg)](uml/spawners.svg)

<!-- page -->

### 3.8 Projectile emission and pooling

`BulletSpawner` obtains reusable `Bullet` instances from `BulletPool`.

[![UML class diagram for Projectile emission and pooling](uml/projectile-runtime.svg)](uml/projectile-runtime.svg)

<!-- page -->

### 3.9 Projectile and spawner configuration

`BulletConfig` describes projectile properties, `BulletPattern` defines a formation, and `SpawnerConfig` controls emission timing.

[![UML class diagram for Projectile and spawner configuration](uml/projectile-config.svg)](uml/projectile-config.svg)

<!-- page -->

### 3.10 Boss states and lifecycle

The four lifecycle classes implement `BossState` for the entrance, phase transition, defeat and final attack.

[![UML class diagram for Boss states and lifecycle](uml/boss-lifecycle.svg)](uml/boss-lifecycle.svg)

<!-- page -->

### 3.11 Phase 1 attacks (1 of 2)

These three attack classes implement `BossState` and belong to the Phase 1 pool.

[![UML class diagram for Phase 1 attacks (1 of 2)](uml/phase1a.svg)](uml/phase1a.svg)

<!-- page -->

### 3.12 Phase 1 attacks (2 of 2)

These three attack classes implement `BossState` and complete the Phase 1 pool.

[![UML class diagram for Phase 1 attacks (2 of 2)](uml/phase1b.svg)](uml/phase1b.svg)

<!-- page -->

### 3.13 Phase 2 attacks (1 of 2)

These four attack classes implement `BossState` and belong to the Phase 2 pool.

[![UML class diagram for Phase 2 attacks (1 of 2)](uml/phase2a.svg)](uml/phase2a.svg)

<!-- page -->

### 3.14 Phase 2 attacks (2 of 2)

These four attack classes implement `BossState`. `Phase2_3Shared` is also used in Phase 3.

[![UML class diagram for Phase 2 attacks (2 of 2)](uml/phase2b.svg)](uml/phase2b.svg)

<!-- page -->

### 3.15 Phase 3 attacks (1 of 2)

These three attack classes implement `BossState` and belong to the Phase 3 pool.

[![UML class diagram for Phase 3 attacks (1 of 2)](uml/phase3a.svg)](uml/phase3a.svg)

<!-- page -->

### 3.16 Phase 3 attacks (2 of 2)

These three attack classes implement `BossState`. The pool also includes `Phase2_3Shared`, shown with Phase 2.

[![UML class diagram for Phase 3 attacks (2 of 2)](uml/phase3b.svg)](uml/phase3b.svg)

<!-- page -->

### 3.17 Collision, particles and screen shake

`CollisionSystem` checks hits. `ParticleSystem` pools instances of its nested `Flash` class, and `ScreenShake` supplies camera offsets.

[![UML class diagram for Collision, particles and screen shake](uml/systems.svg)](uml/systems.svg)

<!-- page -->

### 3.18 Sprite loading and projectile types

`SpriteLoader` crops and caches sprites. `BulletType` associates each projectile identifier with sprite and hitbox data.

[![UML class diagram for Sprite loading and projectile types](uml/sprite-loading.svg)](uml/sprite-loading.svg)

<!-- page -->

### 3.19 Sound identifiers and buses

`SoundId` maps each sound to its resource and a category in `SoundBus`.

[![UML class diagram for Sound identifiers and buses](uml/audio.svg)](uml/audio.svg)

<!-- page -->

### 3.20 Arena, HUD and overlays

These types draw the arena and HUD, show character portraits and manage the Ultimate display.

[![UML class diagram for Arena, HUD and overlays](uml/arena-ui.svg)](uml/arena-ui.svg)

<!-- page -->

### 3.21 Title and result screens

These types render the title screen and show the result after victory or defeat.

[![UML class diagram for Title and result screens](uml/screens.svg)](uml/screens.svg)

<!-- page -->

### 3.22 Utilities and configuration

`Settings` holds game constants. `Utility` supplies shared calculations and loading, and `TimedAction` schedules a boss callback.

[![UML class diagram for Utilities and configuration](uml/utilities.svg)](uml/utilities.svg)

# Amy Ascendra

**Project report**\
Programming Methodology · Chulalongkorn University

Amy Ascendra is a single-player, 2D bullet hell game built in Java and JavaFX. Play as Amy, dodge incoming projectiles and defeat Constella across four phases before Amy runs out of health.

**Source revision** [`73e32fc`](https://github.com/Aphoxia/Amy-Ascendra/commit/73e32fc7b7129aee07257047ce7292e872da46f4) · 12 December 2026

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

The class diagrams cover all **69 production types** across **12 packages**, including `Boss.Phase` and `ParticleSystem.Flash`. The two overview diagrams show key relationships. The detailed diagrams list fields and operations declared in each type. Package and member names follow the source.

**Notation** · `+` public, `-` private, `#` protected, `~` package access, underline static. A solid line with a hollow triangle denotes inheritance. A dashed line with a hollow triangle denotes interface implementation. Open arrows show navigable references or, on dashed lines, dependencies.

### Runtime relationships

![UML showing the game loop and dependencies for startup, input, entities and the HUD](uml/runtime-relations.svg)

<!-- page -->

### Combat relationships

The diagram shows `PHASELAST` as a representative implementation of `BossState`. The subsequent class diagrams show the remaining implementations.

![UML showing boss states, spawner inheritance and projectile pooling](uml/combat-relations.svg)

<!-- page -->

### Application and input

`Main` launches the JavaFX window, `KeyBoardInput` tracks held keys, and `Game` runs the simulation and renders to the Canvas.

![UML class diagram 1. Application and input](uml/startup.svg)

<!-- page -->

### Game management and audio

`GameManager` owns the screen state, score and timer. `SoundManager` loads clips and uses `SoundId` and `SoundBus` to route playback.

![UML class diagram 2. Game management and audio](uml/managers-audio.svg)

<!-- page -->

### Combat entities and player

`Player`, `Boss` and `BaseSpawner` extend `Entity`. `Player` adds keyboard-controlled movement, shooting, Focus mode and hit recovery.

![UML class diagram 3. Combat entities and player](uml/player.svg)

<!-- page -->

### Boss and health phases

`Boss` extends `Entity`. Its private nested enum `Boss.Phase` holds the phase entry bonuses. `BossState` handles the active attack or transition.

![UML class diagram 4. Boss and health phases](uml/boss.svg)

<!-- page -->

### Reusable spawner entities

`BaseSpawner` extends `Entity` and delegates projectile emission to `BulletSpawner`. The three moving spawners extend `BaseSpawner` and implement `IResetMove`.

![UML class diagram 5. Reusable spawner entities](uml/spawners.svg)

<!-- page -->

### Projectile emission and pooling

`BulletSpawner` obtains projectiles from `BulletPool`. The pool tracks active and reusable `Bullet` objects.

![UML class diagram 6. Projectile emission and pooling](uml/projectile-runtime.svg)

<!-- page -->

### Projectile and spawner configuration

`BulletSpawner` reads `BulletConfig` for projectile properties, `BulletPattern` for the firing pattern and `SpawnerConfig` for emission timing.

![UML class diagram 7. Projectile and spawner configuration](uml/projectile-config.svg)

<!-- page -->

### Boss-state interface and transitions

`PHASEENTER`, `PHASEEND`, `PHASELAST` and `PHASEDEATH` implement `BossState` for the entrance, inter-phase transition, final attack and defeat.

![UML class diagram 8. Boss-state interface and transitions](uml/boss-transitions.svg)

<!-- page -->

### Boss attacks for Phase 1

Each attack class implements `BossState`. `Boss` chooses from these six states in Phase 1.

![UML class diagram 9. Boss attacks for Phase 1](uml/boss-phase-1.svg)

<!-- page -->

### Boss attacks for Phase 2 (1 of 2)

Each attack class implements `BossState` and belongs to the Phase 2 attack pool.

![UML class diagram 10. Boss attacks for Phase 2 (1 of 2)](uml/boss-phase-2a.svg)

<!-- page -->

### Boss attacks for Phase 2 (2 of 2)

Each attack class implements `BossState`. `Phase2_3Shared` belongs to both the Phase 2 and Phase 3 attack pools.

![UML class diagram 11. Boss attacks for Phase 2 (2 of 2)](uml/boss-phase-2b.svg)

<!-- page -->

### Boss attacks for Phase 3 (1 of 2)

Each attack class implements `BossState` and belongs to the Phase 3 attack pool.

![UML class diagram 12. Boss attacks for Phase 3 (1 of 2)](uml/boss-phase-3a.svg)

<!-- page -->

### Boss attacks for Phase 3 (2 of 2)

Each attack class implements `BossState`. The Phase 3 pool also includes `Phase2_3Shared`, shown with Phase 2.

![UML class diagram 13. Boss attacks for Phase 3 (2 of 2)](uml/boss-phase-3b.svg)

<!-- page -->

### Arena, HUD and visual overlays

`Game` renders the arena and HUD. `UltimateBar` owns Ultimate timing and uses `CharacterScroller` for Amy’s portrait.

![UML class diagram 14. Arena, HUD and visual overlays](uml/hud.svg)

<!-- page -->

### Title and result screens

`Game` routes screen rendering by `GameState`. The result classes control score, time and transition prompts.

![UML class diagram 15. Title and result screens](uml/screens.svg)

<!-- page -->

### Collision, visual effects and utilities

`CollisionSystem` checks hits between combat objects. `ParticleSystem` pools instances of its private nested `Flash` class. `TimedAction` runs a callback on `Boss`.

![UML class diagram 16. Collision, visual effects and utilities](uml/systems.svg)

<!-- page -->

### Sprite loading and bullet types

`BulletType` stores the projectile sprite, size and hitbox scale. `SpriteLoader` caches sheets and crops individual sprite cells.

![UML class diagram 17. Sprite loading and bullet types](uml/sprites.svg)

The diagrams were generated from the Java declarations at the report’s source revision. The repository also includes [the project’s original PlantUML files](https://github.com/Aphoxia/Amy-Ascendra/tree/73e32fc7b7129aee07257047ce7292e872da46f4/src/main/resources/UML).

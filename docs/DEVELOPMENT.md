# Game Development Details

[Back to the game overview](../README.md)

## Game Loop

[`Main`](../src/main/java/main/Main.java) creates the JavaFX window and `Canvas`, attaches the keyboard listener, and starts [`Game`](../src/main/java/main/Game.java). `Game` uses an `AnimationTimer` to schedule simulation updates and rendering. The simulation advances in fixed steps at 60 updates per second, while rendering targets 60 frames per second. The window is 1280 × 720 pixels, with a 540 × 720 arena centered horizontally.

[`GameManager`](../src/main/java/Managers/GameManager.java) tracks the game state, score, and elapsed time. The active state determines which screens `Game` updates and draws. Starting or retrying a run resets the player, boss, score, and timer.

```mermaid
stateDiagram-v2
    [*] --> MENU
    MENU --> PLAYING : Z
    PLAYING --> GAMEOVER : Amy runs out of HP
    PLAYING --> WIN : Constella is defeated
    GAMEOVER --> PLAYING : Z
    GAMEOVER --> MENU : X
    WIN --> MENU : X
```

## Object-Oriented Design

| Concept | In the game |
| --- | --- |
| Inheritance | [`Player`](../src/main/java/Entities/Player.java) and [`Boss`](../src/main/java/Entities/Boss.java) extend [`Entity`](../src/main/java/Entities/Entity.java), which holds shared position and hitbox data. |
| Polymorphism | [`BossState`](../src/main/java/BossStates/BossState.java) defines `enter`, `update`, `exit`, and `render`. `Boss` calls those methods on whichever attack or transition is active. |
| Composition | [`BaseSpawner`](../src/main/java/PrefabPattern/BaseSpawner.java) contains a `BulletSpawner`. It combines bullet emission with an object that can be positioned and reused in attack patterns. |
| Object Pool | [`BulletPool`](../src/main/java/ProjectiesLogic/BulletPool.java) reuses projectile instances as bullets spawn and deactivate. Amy and Constella have separate pools. |

## Boss Attacks

[`Boss`](../src/main/java/Entities/Boss.java) owns the current phase and selects an attack state from the phase's pool. Each state sets up its attack in `enter`, advances it in `update`, and performs cleanup in `exit`. Returning `true` from `update` tells `Boss` the state has finished. The boss avoids selecting either of the two most recently selected attacks.

The first, second, and third phases have six, eight, and five eligible attack states respectively. [`Phase2_3Shared`](../src/main/java/BossStates/Phase2_3Shared.java) belongs to both of the later pools. Boss entrance, phase transitions, and defeat have their own states.

## Projectiles, Collisions, and Scoring

[`BulletSpawner`](../src/main/java/ProjectiesLogic/BulletSpawner.java) uses `BulletConfig`, `BulletPattern`, and `SpawnerConfig` to configure how projectiles behave, how each volley is arranged, and when volleys fire. The moving spawners in [`PrefabPattern`](../src/main/java/PrefabPattern) can cross the arena, wrap around its edges, or bounce off its boundaries.

[`CollisionSystem`](../src/main/java/System/CollisionSystem.java) checks circular hitboxes. A hit on Amy costs 1 HP and triggers a short period of invulnerability. A shot that hits Constella deals 15 damage and earns 5 points. During Ultimate, those values rise to 30 damage and 10 points. The phase changes award 20,000 and 30,000 points, and defeating Constella awards 40,000 points.

## Source Map

| Path | Responsibility |
| --- | --- |
| [`main`](../src/main/java/main) | JavaFX setup and game loop |
| [`input`](../src/main/java/input) | Keyboard input and held keys |
| [`Entities`](../src/main/java/Entities), [`BossStates`](../src/main/java/BossStates) | Player, boss, and boss attack behavior |
| [`ProjectiesLogic`](../src/main/java/ProjectiesLogic), [`PrefabPattern`](../src/main/java/PrefabPattern) | Projectile settings, pools, and moving spawners |
| [`System`](../src/main/java/System) | Collision checks, particles, and screen shake |
| [`UI`](../src/main/java/UI) | HUD, title screen, and result screens |
| [`Managers`](../src/main/java/Managers), [`Sound`](../src/main/java/Sound) | Game state, scoring, and audio |
| [`src/main/resources`](../src/main/resources) | Sprites, backgrounds, fonts, music, and sound effects |
| [`build.gradle.kts`](../build.gradle.kts) | Java toolchain, JavaFX modules, and application entry point |

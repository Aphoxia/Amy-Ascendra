# Game Development Details

| Resource | Where to go |
| --- | --- |
| Game overview | [README](../README.md) |
| Per-class implementation | [Project Documentation](DOCS.md) |
| Installation and development workflow | [Project Setup](SETUP.md) |
| JUnit coverage, results, and running the suite | [Testing](TESTING.md) |
| Screenshot guide | [UI](UI/README.md) |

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

The first, second, and third phases have six, eight, and seven eligible attack states respectively. [`Phase2_3Shared`](../src/main/java/BossStates/Phase2_3Shared.java) belongs to both of the later pools. Boss entrance, phase transitions, the last attack, and defeat each have their own states. Phase 3 adds two timed patterns, [`Phase3State5`](../src/main/java/BossStates/Phase3State5.java) with waves from the sides and [`Phase3State6`](../src/main/java/BossStates/Phase3State6.java) with two descending stars.

## Projectiles, Collisions, and Scoring

[`BulletSpawner`](../src/main/java/ProjectiesLogic/BulletSpawner.java) uses `BulletConfig`, `BulletPattern`, and `SpawnerConfig` to configure how projectiles behave, how each volley is arranged, and when volleys fire. The moving spawners in [`PrefabPattern`](../src/main/java/PrefabPattern) can cross the arena, wrap around its edges, or bounce off its boundaries.

[`CollisionSystem`](../src/main/java/System/CollisionSystem.java) checks circular hitboxes. A hit on Amy costs 1 HP and triggers a short period of invulnerability. A shot that hits Constella deals 15 damage and earns 5 points. During Ultimate, those values rise to 30 damage and 10 points. Entering Phases 2, 3, and 4 awards 20,000, 30,000, and 10,000 points respectively. Victory awards 40,000 points plus a time bonus that starts at 100,000 and falls linearly to zero at ten minutes.

## UI Design

| Screen or layer | Rendering classes | What the player sees |
| --- | --- | --- |
| Title | `MainMenu`, `ScreenFade` | The starting screen; **Z** begins the run. |
| Combat | `BackGround`, `Border`, `Healthbar`, `GameStatUI`, `UltimateBar` | A central arena with boss health above it, a movement, shoot, Focus, and Ultimate key guide at left, and Amy’s HP, Ultimate, score, and time at right. |
| Portrait overlay | `CharacterScroller`, `ScrollerType` | Amy scrolls in when activating Ultimate. Constella scrolls in for selected boss attacks, including the last attack. |
| Result | `GameOverScreen`, `GameWinScreen`, `GameFinishScreen` | A victory or game over sequence followed by a panel with the final score and time. |

| Title | Combat HUD | Victory | Game over |
| --- | --- | --- | --- |
| [![Title screen](UI/title-screen.png)](UI/title-screen.png) | [![Combat HUD](UI/gameplay-hud.png)](UI/gameplay-hud.png) | [![Victory result](UI/victory.png)](UI/victory.png) | [![Game over result](UI/game-over.png)](UI/game-over.png) |

The [UI image index](UI/README.md) includes Focus, Ultimate, and the original sprite and HUD PNGs.

## Boss Script Flow

1. `Boss` enters `PHASEENTER` at the start of the fight. Once the entrance sequence enables damage, player bullets can reduce boss HP.
2. Each attack state advances its own elapsed time. A `TimedAction` can move the boss, change emitter settings, or start and stop a volley.
3. When the attack finishes, `Boss` selects another state from that phase's pool. Below 70% and 35% HP, `Boss` plays `PHASEEND` and switches to the next pool.
4. Below 5% HP, `Boss` enters `PHASELAST`. It starts a boss-area emitter at one second and two groups of star emitters at two and seven seconds. This attack continues until Constella is defeated.
5. At zero HP or lower, the game clears boss bullets, awards the defeat and time bonuses, and enters WIN.

| Phase 1 | Phase 2 | Phase 3 | Phase 4 |
| --- | --- | --- | --- |
| [![Constella's opening attack pool](UI/gameplay-hud.png)](UI/gameplay-hud.png) | [![Example of a Phase 2 attack](UI/phase-2.png)](UI/phase-2.png) | [![Example of a Phase 3 attack](UI/phase-3.png)](UI/phase-3.png) | [![Constella's final star volleys](UI/phase-4.png)](UI/phase-4.png) |

## Project Overview by Package

See [Project Documentation](DOCS.md) for member signatures and source lines. Assets live in [`src/main/resources`](../src/main/resources).

### Package `main`

Application startup, simulation timing, and drawing.

| Class or interface | Responsibility |
| --- | --- |
| [`Game`](../src/main/java/main/Game.java#L33) | Owns the game loop, entity updates, collision checks, and rendering for each game state. |
| [`Main`](../src/main/java/main/Main.java#L15) | Creates the stage, Canvas, game instance, and scene keyboard listener. |

### Package `Managers`

Game state, score, transitions, and audio playback.

| Class or interface | Responsibility |
| --- | --- |
| [`GameManager`](../src/main/java/Managers/GameManager.java#L8) | Tracks the current and next game states, score, elapsed time, and fade transitions. |
| [`GameState`](../src/main/java/Managers/GameState.java#L3) | Enumerates the title, gameplay, victory, and game over states. |
| [`SoundManager`](../src/main/java/Managers/SoundManager.java#L13) | Loads one-shot clips, controls bus volume, and plays looping music. |

### Package `input`

Scene keyboard events and held keys.

| Class or interface | Responsibility |
| --- | --- |
| [`KeyBoardInput`](../src/main/java/input/KeyBoardInput.java#L11) | Attaches JavaFX key filters and tracks which keys are held across ticks. |

### Package `Entities`

Shared entity state and the two combatants.

| Class or interface | Responsibility |
| --- | --- |
| [`Boss`](../src/main/java/Entities/Boss.java#L19) | Moves Constella, tracks health and phase, chooses attacks, and triggers the victory state. |
| [`Entity`](../src/main/java/Entities/Entity.java#L6) | Defines shared coordinates, visual size, hitbox scale, bullet pool, and update and render contracts. |
| [`Player`](../src/main/java/Entities/Player.java#L28) | Moves Amy, fires shots, implements Focus mode, and tracks health and post-hit invulnerability. |

### Package `BossStates`

Boss entrance, attack scripts, phase transitions, and defeat.

| Class or interface | Responsibility |
| --- | --- |
| [`BossState`](../src/main/java/BossStates/BossState.java#L6) | Defines the lifecycle used by attack and transition states. |
| [`PHASEDEATH`](../src/main/java/BossStates/PHASEDEATH.java#L16) | Defines the defeat state entered by the boss when the final phase ends. |
| [`PHASEEND`](../src/main/java/BossStates/PHASEEND.java#L16) | Plays the phase change sequence between attack pools. |
| [`PHASEENTER`](../src/main/java/BossStates/PHASEENTER.java#L14) | Moves Constella into the arena, starts the boss theme, and enables damage to the boss. |
| [`PHASELAST`](../src/main/java/BossStates/PHASELAST.java#L22) | Runs Constella's final attack below 5% HP. It clears the arena, cues Constella's portrait, and starts three groups of emitters in sequence. |
| [`Phase1State1`](../src/main/java/BossStates/Phase1State1.java#L15) | Fires three ring patterns in sequence while repositioning the boss. |
| [`Phase1State2`](../src/main/java/BossStates/Phase1State2.java#L15) | Combines 20-way ring patterns with timed boss movement and a later ring volley. |
| [`Phase1State3`](../src/main/java/BossStates/Phase1State3.java#L15) | Combines two boss-centered ring emitters with fans from the sides. |
| [`Phase1State4`](../src/main/java/BossStates/Phase1State4.java#L15) | Moves the boss between random positions while emitting a ring and a three-shot spread. |
| [`Phase1State5`](../src/main/java/BossStates/Phase1State5.java#L14) | Uses two fixed randomized emitters and a separate emitter attached to the boss. |
| [`Phase1State6`](../src/main/java/BossStates/Phase1State6.java#L15) | Moves the boss and starts a single 15-way ring emitter. |
| [`Phase2State1`](../src/main/java/BossStates/Phase2State1.java#L20) | Combines emitters at the left and right edges with shots from the top. |
| [`Phase2State2`](../src/main/java/BossStates/Phase2State2.java#L15) | Stages four ring emitters and a top emitter over a timed sequence. |
| [`Phase2State3`](../src/main/java/BossStates/Phase2State3.java#L24) | Layers edge fire with wrapping and bouncing star emitters. |
| [`Phase2State4`](../src/main/java/BossStates/Phase2State4.java#L20) | Coordinates one large and two small star emitters. |
| [`Phase2State5`](../src/main/java/BossStates/Phase2State5.java#L23) | Combines area fire, top and bottom edge fire, a ring, and a moving star. |
| [`Phase2State6`](../src/main/java/BossStates/Phase2State6.java#L20) | Sends small stars down the arena and a larger star across it. |
| [`Phase2State7`](../src/main/java/BossStates/Phase2State7.java#L21) | Uses small stars, border stars, and a ring emitter in the same attack. |
| [`Phase2_3Shared`](../src/main/java/BossStates/Phase2_3Shared.java#L13) | Reuses a ring attack in both later boss phases. |
| [`Phase3State1`](../src/main/java/BossStates/Phase3State1.java#L24) | Activates edge and star emitters in successive waves. |
| [`Phase3State2`](../src/main/java/BossStates/Phase3State2.java#L20) | Layers three radial emitters in a timed ring attack. |
| [`Phase3State3`](../src/main/java/BossStates/Phase3State3.java#L23) | Schedules multiple edge and star emitters around the arena. |
| [`Phase3State4`](../src/main/java/BossStates/Phase3State4.java#L21) | Combines visible ring emitters with additional radial volleys. |
| [`Phase3State5`](../src/main/java/BossStates/Phase3State5.java#L22) | Sends eight moving emitters across the arena from both sides in four timed pairs. |
| [`Phase3State6`](../src/main/java/BossStates/Phase3State6.java#L20) | Sends two large star emitters downward from the top of the arena; their volleys begin at 1.5 seconds. |

### Package `ProjectiesLogic`

Bullet configuration, spawning, movement, and recycling.

| Class or interface | Responsibility |
| --- | --- |
| [`Bullet`](../src/main/java/ProjectiesLogic/Bullet.java#L12) | Stores a reusable projectile's position, movement, lifetime, visual state, and hitbox. |
| [`BulletConfig`](../src/main/java/ProjectiesLogic/BulletConfig.java#L8) | Sets projectile types, speed range, acceleration, angular velocity, lifetime, and aim mode. |
| [`BulletPattern`](../src/main/java/ProjectiesLogic/BulletPattern.java#L3) | Specifies bullet count and angular spread for a volley. |
| [`BulletPool`](../src/main/java/ProjectiesLogic/BulletPool.java#L16) | Maintains active and free projectile collections so bullet objects can be reused. |
| [`BulletSpawner`](../src/main/java/ProjectiesLogic/BulletSpawner.java#L14) | Schedules bursts, calculates angles, and initializes bullets from a pool. |
| [`SpawnerConfig`](../src/main/java/ProjectiesLogic/SpawnerConfig.java#L3) | Provides a spawner's initial angle, angular randomness, spin, and burst timing. |

### Package `PrefabPattern`

Reusable emitters with different movement behaviors.

| Class or interface | Responsibility |
| --- | --- |
| [`BaseSpawner`](../src/main/java/PrefabPattern/BaseSpawner.java#L13) | Wraps a bullet emitter in an entity that can be positioned, rendered, and enabled independently. |
| [`BounceSpawner`](../src/main/java/PrefabPattern/BounceSpawner.java#L14) | Moves an emitter and reverses velocity at an arena boundary. |
| [`BoundSpawner`](../src/main/java/PrefabPattern/BoundSpawner.java#L11) | Moves an emitter continuously and wraps it to the opposite side of the arena. |
| [`IResetMove`](../src/main/java/PrefabPattern/IResetMove.java#L3) | Declares the reset operation for moving spawners. |
| [`SpeedSpawner`](../src/main/java/PrefabPattern/SpeedSpawner.java#L11) | Moves an emitter until it exits the extended arena, then deactivates and resets it. |

### Package `System`

Collision checks, particle effects, and screen shake.

| Class or interface | Responsibility |
| --- | --- |
| [`CollisionSystem`](../src/main/java/System/CollisionSystem.java#L15) | Tests circular hitboxes and applies damage, score, invulnerability, and hit feedback. |
| [`ParticleSystem`](../src/main/java/System/ParticleSystem.java#L18) | Reuses flash objects for projectile clears and other visual effects. |
| [`ScreenShake`](../src/main/java/System/ScreenShake.java#L3) | Tracks a short-lived camera offset for combat feedback. |

### Package `UI`

Title screen, combat HUD, character portraits, and results.

| Class or interface | Responsibility |
| --- | --- |
| [`BackGround`](../src/main/java/UI/BackGround.java#L9) | Updates and draws the arena background. |
| [`Border`](../src/main/java/UI/Border.java#L6) | Draws black strips outside the central play area. |
| [`CharacterScroller`](../src/main/java/UI/CharacterScroller.java#L6) | Animates a portrait overlay for Amy's Ultimate and Constella's last attack. |
| [`GameFinishScreen`](../src/main/java/UI/GameFinishScreen.java#L16) | Draws the common result panel with score, time, and controls. |
| [`GameOverScreen`](../src/main/java/UI/GameOverScreen.java#L12) | Runs the game over presentation and starts the shared result panel. |
| [`GameStatUI`](../src/main/java/UI/GameStatUI.java#L12) | Draws score and time beside the arena and a short controls guide on the opposite side. |
| [`GameWinScreen`](../src/main/java/UI/GameWinScreen.java#L10) | Runs the victory presentation and enables exit from the result screen. |
| [`Healthbar`](../src/main/java/UI/Healthbar.java#L11) | Renders Constella's health above the arena and Amy's health in the HUD. |
| [`MainMenu`](../src/main/java/UI/MainMenu.java#L16) | Draws the title and pulsing start prompt, plays the menu theme, and resets for a fresh visit. |
| [`ScreenFade`](../src/main/java/UI/ScreenFade.java#L10) | Renders the overlay that follows the game transition timer. |
| [`ScrollerType`](../src/main/java/UI/ScrollerType.java#L3) | Selects which character portrait appears in the scroller. |
| [`UltimateBar`](../src/main/java/UI/UltimateBar.java#L20) | Charges and drains Amy's Ultimate, renders its concert effects, and triggers Amy's portrait. |

### Package `SpriteLoader`

Sprite sheets, projectile sprite metadata, and cropping.

| Class or interface | Responsibility |
| --- | --- |
| [`BulletType`](../src/main/java/SpriteLoader/BulletType.java#L7) | Associates projectile types with their sprite and hitbox settings. |
| [`SpriteLoader`](../src/main/java/SpriteLoader/SpriteLoader.java#L10) | Caches source sheets and crops sprite images from them. |

### Package `Sound`

Sound identifiers and volume buses.

| Class or interface | Responsibility |
| --- | --- |
| [`SoundBus`](../src/main/java/Sound/SoundBus.java#L3) | Enumerates the playback categories controlled by the mixer. |
| [`SoundId`](../src/main/java/Sound/SoundId.java#L3) | Maps effect IDs to audio paths, bus settings, and playback limits. |

### Package `Utils`

Tuning constants, coordinate conversion, and timed callbacks.

| Class or interface | Responsibility |
| --- | --- |
| [`Settings`](../src/main/java/Utils/Settings.java#L3) | Holds window and arena dimensions, timing targets, combat defaults, and debug flags. |
| [`TimedAction`](../src/main/java/Utils/TimedAction.java#L7) | Pairs a time offset with a callback that acts on the boss. |
| [`Utility`](../src/main/java/Utils/Utility.java#L9) | Provides normalization, random sampling, easing, resource loading, and coordinate conversion. |

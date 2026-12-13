# Amy Ascendra Testing

[Game Overview](../README.md) · [Game Development Details](DEV.md) · [Project Setup](SETUP.md)

## Test Overview

The suite uses JUnit Jupiter 6.0.0 through Gradle and contains 21 test classes under `src/test/java`. A full run with JDK 25 on macOS passed all 115 cases, including parameterized cases. It covers projectile behavior, spawner movement, game state transitions, boss attack timing, combat rules, keyboard input, and utility functions.

## What the Tests Cover

| Area | Test class | Behavior checked |
| --- | --- | --- |
| Boss attack scripts | [`BossStateContractTest`](../src/test/java/BossStates/BossStateContractTest.java) | Checks firing, duration, and re-entry for 20 timed attacks, confirms that three transition states end without firing, and checks the final attack separately. |
| Gameplay rules | [`GameplayRulesTest`](../src/test/java/System/GameplayRulesTest.java) | Checks that the opening makes Constella vulnerable at five seconds, the 70%, 35%, and 5% thresholds only trigger after crossing, and victory and time bonuses apply once. Also checks boss movement, Amy’s bounds, defeat at negative HP, and Focus speed. |
| Boss attack selection | [`BossAttackRotationTest`](../src/test/java/Entities/BossAttackRotationTest.java) | Observes successive attacks in each of the first three phases and checks that each belongs to the current phase and differs from the previous two selections. |
| Combat damage | [`CombatRulesTest`](../src/test/java/System/CombatRulesTest.java) | Checks accepted hits, missed and inactive bullets, one- and two-second player invulnerability, normal and Ultimate damage and scores, and active obstacle contact. |
| Player firing | [`PlayerTest`](../src/test/java/Entities/PlayerTest.java) | Checks that holding Z creates a three-shot volley and releasing Z stops further volleys after initialization. |
| Ultimate | [`UltimateBarTest`](../src/test/java/UI/UltimateBarTest.java) | Checks full-charge and playing-state requirements, bullet clearing, expiration at 30 seconds, recharge, and reset. |
| Game state and timing | [`GameManagerTest`](../src/test/java/Managers/GameManagerTest.java) | Checks the initial menu, timer and score resets, the difference between an immediate state change and a fade, input gating on result screens, and a tick that crosses the full fade duration. |
| Individual projectiles | [`BulletTest`](../src/test/java/ProjectiesLogic/BulletTest.java) | Checks sprite-based hitbox size, heading, acceleration, turning, expiration, and resetting a bullet for reuse. |
| Projectile configuration | [`BulletConfigTest`](../src/test/java/ProjectiesLogic/BulletConfigTest.java) | Checks fixed and random speeds, copying the configured type list, and the error when a type is selected from an empty list. |
| Projectile and flash pools | [`BulletPoolTest`](../src/test/java/ProjectiesLogic/BulletPoolTest.java) | Checks growth and reuse, swap removal during updates, clearing past an inactive entry, and clearing a wave large enough to exhaust the preallocated flash pool. |
| Firing patterns | [`BulletSpawnerTest`](../src/test/java/ProjectiesLogic/BulletSpawnerTest.java) | Checks exact firing intervals, cooldown, disabling and restarting, fan and full-circle angles, rotated single shots, and aiming at Amy. |
| Emitter controls | [`BaseSpawnerTest`](../src/test/java/PrefabPattern/BaseSpawnerTest.java) | Checks that an emitter object's activity and its projectile firing can be controlled independently. |
| Bounce movement | [`BounceSpawnerTest`](../src/test/java/PrefabPattern/BounceSpawnerTest.java) | Checks bouncing at all four edges and that an emitter outside the arena can move inward instead of getting trapped. |
| Wrap movement | [`BoundSpawnerTest`](../src/test/java/PrefabPattern/BoundSpawnerTest.java) | Checks wrapping at all four edges, synchronization of the firing origin, and movement only while active. |
| Exit and reset movement | [`SpeedSpawnerTest`](../src/test/java/PrefabPattern/SpeedSpawnerTest.java) | Checks that leaving any edge deactivates the object and restores both its position and firing origin. |
| Circular collisions | [`CollisionSystemTest`](../src/test/java/System/CollisionSystemTest.java) | Checks touching, separated, and coincident circles, including zero radii and reversed argument order. |
| Particle reuse | [`ParticleSystemTest`](../src/test/java/System/ParticleSystemTest.java) | Checks that a flash stays active until its lifetime ends and the same object is reused with a fresh lifetime. |
| Screen shake | [`ScreenShakeTest`](../src/test/java/System/ScreenShakeTest.java) | Checks that the offset decays within its strength, ends on time, and restarts with new settings when triggered again. |
| Keyboard input | [`KeyBoardInputTest`](../src/test/java/input/KeyBoardInputTest.java) | Checks that press and release events affect the correct key, that clearing removes held keys, and that `null` is never held. |
| Timed callbacks | [`TimedActionTest`](../src/test/java/Utils/TimedActionTest.java) | Checks that a scheduled action stores its time and passes the boss to its callback. |
| Math and coordinates | [`UtilityTest`](../src/test/java/Utils/UtilityTest.java) | Checks normalization, coordinate conversions, easing, and random value bounds. |

## Boss Attack and Scoring Cases

| Scenario | Expected behavior |
| --- | --- |
| Large update step in the first attack | Executes every scheduled move that became due. |
| Opening volleys for `Phase3State4`, `Phase3State5`, and `Phase3State6` | No bullets before their opening volleys. The expected bullets appear at 2.0, 0.5, and 1.5 seconds respectively. |
| Earlier Phase 3 patterns | The boss-centered ring emits at four seconds, and the tested edge bullets stay active until their ten-second lifetime ends. |
| Moving obstacles on re-entry | Previously active hitboxes stay disabled until the obstacle is activated again. |
| Last attack | The aimed shot starts at one second and the first ring wave begins at two seconds. Advancing the timer alone does not end the attack. |
| Victory bonus | A win at 0, 300, 600, or 720 seconds awards 100,000, 50,000, 0, or 0 time-bonus points respectively, in addition to the fixed phase and defeat bonuses. |

## How the Tests Work

Tests advance the simulation with explicit time steps so they can check exact boundaries, such as a volley becoming due, a fade crossing its midpoint, or an attack reaching its duration. Parameterized cases reuse those checks across arena edges, headings, and boss states.

[`FxBase`](../src/test/java/support/FxBase.java) starts the JavaFX toolkit once and runs JavaFX-dependent work on the application thread. Its game-state helper clears held keys, resets score, time, particles, and screen shake, stops music, and restores the prior player, boss, portrait scroller, and Ultimate bar references after each wrapped case.

Use a manual playthrough for the full game loop, screen layout, rendered effects, and audio playback quality. A fresh player can emit one startup volley before the first keyboard check. The firing test clears that volley in setup and checks subsequent keyboard-controlled firing.

## Run the Tests

Use JDK 25 and run the suite from the root of a checkout that includes [`src/test/java`](../src/test/java).

On macOS or Linux:

```sh
sh ./gradlew test
```

On Windows PowerShell:

```powershell
.\gradlew.bat test
```

To run only the boss state tests, add `--tests BossStates.BossStateContractTest` to the command. Gradle writes the HTML report to `build/reports/tests/test/index.html`. Tests that start JavaFX need an environment where its toolkit can initialize, such as a desktop session.

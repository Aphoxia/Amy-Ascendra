# Amy Ascendra

Programming Methodology course project · Chulalongkorn University

![Amy facing Constella amid star volleys in the arena](Project%20Details/UI/cover.png)

---

## Introduction

Amy Ascendra is a single-player 2D bullet hell game built in Java with JavaFX. You play as Amy in a duel against Constella, a boss whose attack patterns change as the fight progresses. Dodge through incoming bullets, fire back, and use Amy's Ultimate to clear the screen and deal more damage.

**Play the current build** · [Download Amy Ascendra JAR](https://github.com/Aphoxia/Amy-Ascendra/releases/download/build-a5f8458/Amy-Ascendra.jar) · [JavaFX setup](Project%20Details/SETUP.md#run-the-game-jar)

## Game Development Details

| Document | Contents |
| --- | --- |
| [Game Development Details](Project%20Details/DEV.md) | Package map, game flow, OOP design, and boss patterns |
| [Project Documentation](Project%20Details/DOCS.md) | Source reference for classes, fields, and methods |
| [Project Setup](Project%20Details/SETUP.md) | JDK, Gradle, IntelliJ IDEA, and Git workflow |
| [Testing](Project%20Details/TESTING.md) | JUnit coverage and Gradle commands |

---

## Game Overview

### Objective

Defeat Constella across all four phases before Amy runs out of health. The result screen shows your final score and elapsed time.

### How to Play

1. Press **Z** on the title screen to start.
2. Move with **WASD** or the **arrow keys** and hold **Z** to shoot. Hold **Shift** to slow down and reveal Amy's hitbox, which helps you move through narrow gaps.
3. When the Ultimate gauge is full, press **X** to activate it. Activation clears the boss bullets currently on screen. While Ultimate is active, Amy's shots deal double damage and each hit earns double points.
4. After a game over, press **Z** to retry or **X** to return to the title screen. After a win, press **X** to return to the title screen.

| Key | Action during the fight |
| --- | --- |
| **WASD** or **arrow keys** | Move Amy |
| **Z** (hold) | Shoot continuously |
| **Shift** (hold) | Move slowly and show Amy's hitbox |
| **X** | Activate Ultimate when the gauge is full |

### Game Interface

#### Title screen

![Amy Ascendra title screen with the Z prompt](Project%20Details/UI/title-screen.png)

#### Gameplay and HUD

The left panel lists movement, shooting, Shift for Focus, and Ultimate. Constella's health bar sits above the arena, and Amy's HP, Ultimate gauge, score, and timer are on the right.

![Combat arena with the controls, boss health bar, and player HUD](Project%20Details/UI/gameplay-hud.png)

#### Focus mode

Hold **Shift** to slow down and reveal the small hitbox at Amy's center.

![Amy's hitbox visible in the arena while Focus mode is active](Project%20Details/UI/focus-mode.png)

#### Ultimate

Press **X** once the gauge is full to activate Ultimate. Amy's portrait and concert effects appear during the attack.

![Amy's portrait, stage lights, and glow sticks during Ultimate](Project%20Details/UI/ultimate.png)

#### Victory

![Victory result with the final score, elapsed time, and X prompt to return to the title screen](Project%20Details/UI/victory.png)

#### Game over

![Game over result with the final score, elapsed time, Z to retry, and X to return to the title screen](Project%20Details/UI/game-over.png)

[Screenshot index and original PNG assets](Project%20Details/UI/README.md)

---

## Boss Phase Overview

Constella's remaining health determines her phase. The first three phases draw attacks from their own pools, so the sequence can vary between attempts. The fourth phase uses a dedicated final attack. A phase transition clears the boss bullets on screen and awards a score bonus.

| Phase | Starts when | What changes |
| --- | --- | --- |
| [Phase 1](Project%20Details/UI/gameplay-hud.png) | The fight begins | Constella enters the arena and uses the first set of attack patterns. |
| [Phase 2](Project%20Details/UI/phase-2.png) | Boss health drops below 70% | Constella switches to the second set of patterns. |
| [Phase 3](Project%20Details/UI/phase-3.png) | Boss health drops below 35% | Constella switches to the third set of patterns, including waves of moving stars from the arena edges. |
| [Phase 4](Project%20Details/UI/phase-4.png) | Boss health drops below 5% | Constella’s final attack adds star volleys in waves and continues until she is defeated. |

Constella is defeated at zero HP. A win awards a time bonus of up to 100,000 points that decreases to zero at ten minutes.

## Running the Game

Install **JDK 25**, then clone the repository or open an existing checkout. The Gradle Wrapper uses the JavaFX dependencies declared in the build file. The first run needs an internet connection to download Gradle and dependencies.

```sh
git clone https://github.com/Aphoxia/Amy-Ascendra.git
cd Amy-Ascendra
```

On macOS or Linux:

```sh
sh ./gradlew run
```

On Windows (PowerShell):

```powershell
.\gradlew.bat run
```

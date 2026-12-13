# Game Screens and Image Assets

[Game overview](../../README.md#game-interface) · [UI design](../DEV.md#ui-design) · [UI class reference](../DOCS.md#package-ui)

## Game screenshots

The images are 1280 × 720 captures of the JavaFX game canvas from `main` at commit [`a5f8458`](https://github.com/Aphoxia/Amy-Ascendra/commit/a5f84586fa66d29b537ec2d549b0cfc192b8886d). Health and Ultimate charge were set during the capture session to reach the required game states.

| Screen | PNG |
| --- | --- |
| Title screen | [`title-screen.png`](title-screen.png) |
| Gameplay and HUD, Phase 1 | [`gameplay-hud.png`](gameplay-hud.png) |
| Focus mode | [`focus-mode.png`](focus-mode.png) |
| Ultimate | [`ultimate.png`](ultimate.png) |
| Boss Phase 2 | [`phase-2.png`](phase-2.png) |
| Boss Phase 3 | [`phase-3.png`](phase-3.png) |
| Boss Phase 4 | [`phase-4.png`](phase-4.png) |
| Victory | [`victory.png`](victory.png) |
| Game over | [`game-over.png`](game-over.png) |
| Cover | [`cover.png`](cover.png) |

## Original game PNGs

| Amy | Constella | Projectile sheet |
| :---: | :---: | :---: |
| [<img src="../../src/main/resources/Images/Player/AmySpriteAnimation1.png" width="128" alt="Amy's first animation frame">](../../src/main/resources/Images/Player/AmySpriteAnimation1.png) | [<img src="../../src/main/resources/Images/Boss/ConstellaAnit1.png" width="128" alt="Constella's first animation frame">](../../src/main/resources/Images/Boss/ConstellaAnit1.png) | [<img src="../../src/main/resources/Images/Bullets/BulletSpriteSheet.png" width="160" alt="Enemy and player projectile sprite sheet">](../../src/main/resources/Images/Bullets/BulletSpriteSheet.png) |

| Used for | Source files |
| --- | --- |
| Amy's movement, Focus, and defeat | [Animation frames](../../src/main/resources/Images/Player), [Focus hitbox](../../src/main/resources/Images/Player/Hitbox.png), [defeat sprite](../../src/main/resources/Images/Player/AmyLoseSprite.png) |
| Constella's movement and aura | [Animation frames](../../src/main/resources/Images/Boss), [ring](../../src/main/resources/Images/Boss/Ring.png) |
| Arena background | [Base layer and four star layers](../../src/main/resources/Images/BackGround) |
| Player and boss projectiles | [Bullet sprite sheet](../../src/main/resources/Images/Bullets/BulletSpriteSheet.png) |
| Health and Ultimate gauges | [Health bar and border](../../src/main/resources/Images/HealthBar), [Ultimate gauge layers](../../src/main/resources/Images/UltBar) |
| Ultimate stage effects | [Concert overlay](../../src/main/resources/Images/UltBar/Concert.png), [edge gradient](../../src/main/resources/Images/UltBar/EdgeGradient.png), [glow stick animation frames](../../src/main/resources/Images/UltAnimation) |
| Portrait overlays and victory art | [Amy's portrait](../../src/main/resources/Images/Other/AmyScrollerSprite.png), [Constella's portrait](../../src/main/resources/Images/Other/ConstellaScrollerSprite.png), [victory banner](../../src/main/resources/Images/Other/WINSprite.png) |

# Project Documentation

[Game Overview](../README.md) · [Game Development Details](DEV.md) · [Project Setup](SETUP.md)

The reference follows the Java package names and lists declarations from the source. Expand **Fields** or **Methods** under a type to see its members and source links. Java modifiers are written directly in the signatures. Constructors appear with methods, and enum values appear with fields. Inherited members are listed under the type that declares them.

| Package | Role |
| --- | --- |
| [`main`](#package-main) | Application startup, simulation timing, and drawing |
| [`Managers`](#package-managers) | Game state, score, transitions, and audio playback |
| [`input`](#package-input) | Scene keyboard events and held keys |
| [`Entities`](#package-entities) | Shared entity state and the two combatants |
| [`BossStates`](#package-bossstates) | Boss entrance, attack scripts, phase transitions, and defeat |
| [`ProjectiesLogic`](#package-projectieslogic) | Bullet configuration, spawning, movement, and recycling |
| [`PrefabPattern`](#package-prefabpattern) | Reusable emitters with different movement behaviors |
| [`System`](#package-system) | Collision checks, particle effects, and screen shake |
| [`UI`](#package-ui) | Arena presentation, HUD, and title and result screens |
| [`SpriteLoader`](#package-spriteloader) | Sprite sheets, projectile sprite metadata, and cropping |
| [`Sound`](#package-sound) | Sound identifiers and volume buses |
| [`Utils`](#package-utils) | Tuning constants, coordinate conversion, and timed callbacks |
| [`Collectable`](#package-collectable) | Types reserved for future collectible behavior |

## Package `main`

### Game

Owns the game loop, entity updates, collision checks, and rendering for each game state. [Source](../src/main/java/main/Game.java#L33)

<details>
<summary>Fields (30)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`public static Game INSTANCE`](../src/main/java/main/Game.java#L35) | — |
| [`private static final double TARGET_UPS`](../src/main/java/main/Game.java#L38) | — |
| [`private static final double TARGET_RENDER_FPS`](../src/main/java/main/Game.java#L39) | — |
| [`private static final double FIXED_DT`](../src/main/java/main/Game.java#L40) | Seconds per simulation update. |
| [`private static final double RENDER_DT`](../src/main/java/main/Game.java#L41) | Minimum render interval in seconds. |
| [`private static final double MAX_FRAME_TIME`](../src/main/java/main/Game.java#L42) | — |
| [`private final Canvas canvas`](../src/main/java/main/Game.java#L44) | — |
| [`private final GraphicsContext gc`](../src/main/java/main/Game.java#L45) | — |
| [`private Player player`](../src/main/java/main/Game.java#L47) | — |
| [`private BulletPool bossBulletPool`](../src/main/java/main/Game.java#L50) | — |
| [`private BulletSpawner playerbulletSpawner`](../src/main/java/main/Game.java#L54) | — |
| [`private BulletPool playerbulletPool`](../src/main/java/main/Game.java#L55) | — |
| [`private long previousNanoTime`](../src/main/java/main/Game.java#L59) | — |
| [`private double accumulator`](../src/main/java/main/Game.java#L60) | — |
| [`private double renderAccumulator`](../src/main/java/main/Game.java#L61) | — |
| [`private long fpsTimerNano`](../src/main/java/main/Game.java#L63) | — |
| [`private int framesThisSecond`](../src/main/java/main/Game.java#L64) | — |
| [`private int updatesThisSecond`](../src/main/java/main/Game.java#L65) | — |
| [`private Bloom bloom`](../src/main/java/main/Game.java#L67) | — |
| [`private BackGround background`](../src/main/java/main/Game.java#L73) | — |
| [`private Healthbar healthbar`](../src/main/java/main/Game.java#L74) | — |
| [`private Border border`](../src/main/java/main/Game.java#L75) | — |
| [`private UltimateBar ultimateBar`](../src/main/java/main/Game.java#L76) | — |
| [`private ScreenFade screenFade`](../src/main/java/main/Game.java#L77) | — |
| [`private GameStatUI gameStatUI`](../src/main/java/main/Game.java#L78) | — |
| [`private MainMenu mainMenu`](../src/main/java/main/Game.java#L80) | — |
| [`private GameOverScreen gameOverScreen`](../src/main/java/main/Game.java#L81) | — |
| [`private Boss boss`](../src/main/java/main/Game.java#L84) | — |
| [`Bloom bloom1`](../src/main/java/main/Game.java#L162) | — |
| [`Glow glow1`](../src/main/java/main/Game.java#L163) | — |

</details>

<details>
<summary>Methods (11)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`public Game(Canvas canvas)`](../src/main/java/main/Game.java#L86) | — |
| [`private void initClasses()`](../src/main/java/main/Game.java#L93) | — |
| [`public void handle(long now)`](../src/main/java/main/Game.java#L114) | Accumulates frame time, caps a long frame at 0.25 seconds, runs fixed simulation steps, and schedules drawing. |
| [`public void stop()`](../src/main/java/main/Game.java#L154) | — |
| [`private void render()`](../src/main/java/main/Game.java#L166) | Selects the render path for MENU, PLAYING, WIN, or GAMEOVER and draws the fade last. |
| [`private void update(double dt)`](../src/main/java/main/Game.java#L195) | Advances the manager and routes updates according to the current game state. |
| [`private void renderUI(GraphicsContext gc)`](../src/main/java/main/Game.java#L231) | — |
| [`private void RenderGame(GraphicsContext gc)`](../src/main/java/main/Game.java#L240) | Draws the arena and combatants in the camera's translated coordinate space. |
| [`private void UpdateGame(double dt)`](../src/main/java/main/Game.java#L272) | Updates the background, entities, projectiles, and particles, then checks projectile collisions. |
| [`private void updateUI(double dt)`](../src/main/java/main/Game.java#L289) | — |
| [`public void resetGame()`](../src/main/java/main/Game.java#L293) | Resets the player, boss, Ultimate, particle system, score, timer, and result screens. |

</details>

### Main

Creates the stage, Canvas, game instance, and scene keyboard listener. [Source](../src/main/java/main/Main.java#L15)

<details>
<summary>Fields (2)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`private KeyBoardInput keyBoardInput`](../src/main/java/main/Main.java#L17) | — |
| [`private Game game`](../src/main/java/main/Main.java#L18) | — |

</details>

<details>
<summary>Methods (2)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`public void start(Stage primaryStage)`](../src/main/java/main/Main.java#L21) | Creates the fixed-size window, attaches keyboard input, and starts the game. |
| [`public static void main(String[] args)`](../src/main/java/main/Main.java#L55) | Calls the JavaFX application launcher. |

</details>

## Package `Managers`

### GameManager

Tracks the current and next game states, score, elapsed time, and fade transitions. [Source](../src/main/java/Managers/GameManager.java#L8)

<details>
<summary>Fields (10)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`public static final GameManager instance`](../src/main/java/Managers/GameManager.java#L10) | — |
| [`private final ScreenShake screenShake`](../src/main/java/Managers/GameManager.java#L11) | — |
| [`private GameState gameState`](../src/main/java/Managers/GameManager.java#L13) | — |
| [`private GameState nextState`](../src/main/java/Managers/GameManager.java#L14) | — |
| [`public int Score`](../src/main/java/Managers/GameManager.java#L16) | — |
| [`private double timer`](../src/main/java/Managers/GameManager.java#L19) | — |
| [`private double transitiontimer`](../src/main/java/Managers/GameManager.java#L21) | — |
| [`private double transitiontime`](../src/main/java/Managers/GameManager.java#L22) | — |
| [`public boolean Cantrasition`](../src/main/java/Managers/GameManager.java#L23) | — |
| [`private boolean startTransition`](../src/main/java/Managers/GameManager.java#L24) | — |

</details>

<details>
<summary>Methods (12)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`public GameManager()`](../src/main/java/Managers/GameManager.java#L26) | — |
| [`public void update(double dt)`](../src/main/java/Managers/GameManager.java#L33) | Handles menu and result keys, advances time in PLAYING, and processes pending transitions. |
| [`public void StateTransition(GameState state)`](../src/main/java/Managers/GameManager.java#L104) | Queues a faded transition and applies the new state at its midpoint. |
| [`public void StateChange(GameState state)`](../src/main/java/Managers/GameManager.java#L110) | Applies a new state immediately and synchronizes nextState with it. |
| [`public void GameReset()`](../src/main/java/Managers/GameManager.java#L115) | Resets elapsed time and score. |
| [`public static GameManager getInstance()`](../src/main/java/Managers/GameManager.java#L121) | — |
| [`public ScreenShake getScreenShake()`](../src/main/java/Managers/GameManager.java#L125) | — |
| [`public double getGameTime()`](../src/main/java/Managers/GameManager.java#L129) | — |
| [`public double getTransitiontime()`](../src/main/java/Managers/GameManager.java#L133) | — |
| [`public void setGameState(GameState gameState)`](../src/main/java/Managers/GameManager.java#L137) | — |
| [`public GameState getGameState()`](../src/main/java/Managers/GameManager.java#L141) | — |
| [`public int getScore()`](../src/main/java/Managers/GameManager.java#L145) | — |

</details>

### GameState

Enumerates the title, gameplay, victory, and game over states. [Source](../src/main/java/Managers/GameState.java#L3)

<details>
<summary>Fields (4)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`public static final GameState MENU`](../src/main/java/Managers/GameState.java#L4) | — |
| [`public static final GameState PLAYING`](../src/main/java/Managers/GameState.java#L5) | — |
| [`public static final GameState GAMEOVER`](../src/main/java/Managers/GameState.java#L6) | — |
| [`public static final GameState WIN`](../src/main/java/Managers/GameState.java#L7) | — |

</details>

### SoundManager

Loads one-shot clips, controls bus volume, and plays looping music. [Source](../src/main/java/Managers/SoundManager.java#L13)

<details>
<summary>Fields (5)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`public static final SoundManager instance`](../src/main/java/Managers/SoundManager.java#L14) | — |
| [`private final Map<SoundId, AudioClip> clips`](../src/main/java/Managers/SoundManager.java#L16) | — |
| [`private final Map<SoundId, Long> lastPlayed`](../src/main/java/Managers/SoundManager.java#L17) | — |
| [`private final Map<SoundBus, Double> busVolumes`](../src/main/java/Managers/SoundManager.java#L18) | — |
| [`private MediaPlayer musicPlayer`](../src/main/java/Managers/SoundManager.java#L64) | — |

</details>

<details>
<summary>Methods (6)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`private SoundManager()`](../src/main/java/Managers/SoundManager.java#L20) | — |
| [`public void load()`](../src/main/java/Managers/SoundManager.java#L27) | Loads each configured clip from the classpath and reports a missing resource as an error. |
| [`public boolean play(SoundId id)`](../src/main/java/Managers/SoundManager.java#L40) | Plays a sound effect if its playback conditions allow it. |
| [`public void setBusVolume(SoundBus bus, double volume)`](../src/main/java/Managers/SoundManager.java#L60) | — |
| [`public void playMusic(String path)`](../src/main/java/Managers/SoundManager.java#L66) | Loads a music resource into a looping JavaFX MediaPlayer. |
| [`public void stopMusic()`](../src/main/java/Managers/SoundManager.java#L97) | Stops the current track. The player is disposed when replaced by playMusic. |

</details>

## Package `input`

### KeyBoardInput

Attaches JavaFX key filters and tracks which keys are held across ticks. [Source](../src/main/java/input/KeyBoardInput.java#L11)

<details>
<summary>Fields (2)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`private static volatile KeyBoardInput instance`](../src/main/java/input/KeyBoardInput.java#L13) | — |
| [`private final Set<KeyCode> heldKeys`](../src/main/java/input/KeyBoardInput.java#L15) | Set of keys currently pressed. |

</details>

<details>
<summary>Methods (8)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`public KeyBoardInput()`](../src/main/java/input/KeyBoardInput.java#L17) | — |
| [`public static KeyBoardInput getInstance()`](../src/main/java/input/KeyBoardInput.java#L20) | — |
| [`public void attachTo(Scene scene)`](../src/main/java/input/KeyBoardInput.java#L24) | Registers pressed, released, and typed event filters on a JavaFX scene. |
| [`public boolean isHeld(KeyCode code)`](../src/main/java/input/KeyBoardInput.java#L30) | — |
| [`public void clearHeldKeys()`](../src/main/java/input/KeyBoardInput.java#L34) | — |
| [`public void keyReleased(KeyEvent e)`](../src/main/java/input/KeyBoardInput.java#L38) | Removes the key from the set of held keys. |
| [`public void keyPressed(KeyEvent e)`](../src/main/java/input/KeyBoardInput.java#L42) | Adds the key to the set of held keys. |
| [`public void keyTyped(KeyEvent e)`](../src/main/java/input/KeyBoardInput.java#L46) | Implements the typed event hook without changing held-key state. |

</details>

## Package `Entities`

### Boss

Moves Constella, tracks health and phase, chooses attacks, and triggers the victory state. [Source](../src/main/java/Entities/Boss.java#L18)

<details>
<summary>Fields (32)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`private BulletPool bossbulletPool`](../src/main/java/Entities/Boss.java#L20) | — |
| [`public static Boss instance`](../src/main/java/Entities/Boss.java#L22) | — |
| [`private final List<BossState> states`](../src/main/java/Entities/Boss.java#L24) | — |
| [`private final double Phase2Threshold`](../src/main/java/Entities/Boss.java#L26) | Phase 2 health threshold (0.70 of maximum). |
| [`private final double Phase3Threshold`](../src/main/java/Entities/Boss.java#L27) | Phase 3 health threshold (0.30 of maximum). |
| [`private boolean isAlive`](../src/main/java/Entities/Boss.java#L29) | — |
| [`private int hp`](../src/main/java/Entities/Boss.java#L30) | — |
| [`private int maxHp`](../src/main/java/Entities/Boss.java#L31) | — |
| [`private int stateIndex`](../src/main/java/Entities/Boss.java#L32) | — |
| [`private int prevstateIndex`](../src/main/java/Entities/Boss.java#L33) | — |
| [`private int prevprevstateIndex`](../src/main/java/Entities/Boss.java#L34) | — |
| [`private BossState currentState`](../src/main/java/Entities/Boss.java#L35) | — |
| [`private final BossState PHASEEND`](../src/main/java/Entities/Boss.java#L36) | — |
| [`private final double AmpetudeSwing`](../src/main/java/Entities/Boss.java#L38) | — |
| [`private final double AmpetudeSwingTime`](../src/main/java/Entities/Boss.java#L39) | — |
| [`private Image ringImage`](../src/main/java/Entities/Boss.java#L41) | — |
| [`private double ringRotation`](../src/main/java/Entities/Boss.java#L42) | — |
| [`private double rotateSpeed`](../src/main/java/Entities/Boss.java#L43) | — |
| [`private Phase phase`](../src/main/java/Entities/Boss.java#L52) | — |
| [`private double startX`](../src/main/java/Entities/Boss.java#L54) | — |
| [`private double startY`](../src/main/java/Entities/Boss.java#L54) | — |
| [`private double targetX`](../src/main/java/Entities/Boss.java#L55) | — |
| [`private double targetY`](../src/main/java/Entities/Boss.java#L55) | — |
| [`private double moveDuration`](../src/main/java/Entities/Boss.java#L56) | — |
| [`private double moveElapsed`](../src/main/java/Entities/Boss.java#L56) | — |
| [`private boolean isMoving`](../src/main/java/Entities/Boss.java#L57) | — |
| [`private final Image[] sprites`](../src/main/java/Entities/Boss.java#L59) | — |
| [`private int spriteIndex`](../src/main/java/Entities/Boss.java#L60) | — |
| [`private int spriteCounter`](../src/main/java/Entities/Boss.java#L61) | — |
| [`private int animationSpeed`](../src/main/java/Entities/Boss.java#L62) | — |
| [`private final BossState ENTER`](../src/main/java/Entities/Boss.java#L64) | — |
| [`private final BossState PHASEDEATH`](../src/main/java/Entities/Boss.java#L65) | — |

</details>

<details>
<summary>Methods (15)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`public Boss(double x, double y, double hitboxPercentage, double visualSize, BulletPool bossbulletPool)`](../src/main/java/Entities/Boss.java#L69) | — |
| [`public void render(GraphicsContext gc)`](../src/main/java/Entities/Boss.java#L108) | — |
| [`private void renderRing(GraphicsContext gc)`](../src/main/java/Entities/Boss.java#L136) | — |
| [`public void update(double dt)`](../src/main/java/Entities/Boss.java#L147) | Advances movement and attacks, checks health thresholds, and applies phase or defeat effects. |
| [`private void advanceState()`](../src/main/java/Entities/Boss.java#L200) | Picks a state from the current phase and avoids the previous two selections. |
| [`public void moveTo(double targetX, double targetY, double duration, Interpolator moveEasing)`](../src/main/java/Entities/Boss.java#L227) | Sets the start, destination, and duration of a movement; the movement update applies cubic easing. |
| [`public void moveToRandom(double duration)`](../src/main/java/Entities/Boss.java#L244) | Chooses an arena destination and starts a timed move. |
| [`private void updateMovement(double dt)`](../src/main/java/Entities/Boss.java#L255) | — |
| [`public void resetBoss()`](../src/main/java/Entities/Boss.java#L273) | Restores initial health and position and enters the boss entrance state. |
| [`public double getHpPercent()`](../src/main/java/Entities/Boss.java#L292) | — |
| [`public void setHp(int hp)`](../src/main/java/Entities/Boss.java#L298) | — |
| [`public int getHp()`](../src/main/java/Entities/Boss.java#L302) | — |
| [`public BulletPool getbossbulletPool()`](../src/main/java/Entities/Boss.java#L306) | — |
| [`public boolean isAlive()`](../src/main/java/Entities/Boss.java#L310) | — |
| [`public void setAlive(boolean isAlive)`](../src/main/java/Entities/Boss.java#L314) | — |

</details>

### Boss.Phase

[Source](../src/main/java/Entities/Boss.java#L45)

<details>
<summary>Fields (4)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`public static final Phase PHASE1`](../src/main/java/Entities/Boss.java#L46) | — |
| [`public static final Phase PHASE2`](../src/main/java/Entities/Boss.java#L47) | — |
| [`public static final Phase PHASE3`](../src/main/java/Entities/Boss.java#L48) | — |
| [`public static final Phase DEATH`](../src/main/java/Entities/Boss.java#L49) | — |

</details>

### Entity

Defines shared coordinates, visual size, hitbox scale, bullet pool, and update and render contracts. [Source](../src/main/java/Entities/Entity.java#L6)

<details>
<summary>Fields (6)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`protected BulletPool bulletPool`](../src/main/java/Entities/Entity.java#L8) | — |
| [`protected double x`](../src/main/java/Entities/Entity.java#L9) | — |
| [`protected double y`](../src/main/java/Entities/Entity.java#L10) | — |
| [`protected double visualSize`](../src/main/java/Entities/Entity.java#L11) | — |
| [`protected double hitboxPercentage`](../src/main/java/Entities/Entity.java#L12) | — |
| [`protected boolean canHit`](../src/main/java/Entities/Entity.java#L13) | — |

</details>

<details>
<summary>Methods (13)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`public Entity(double x, double y, double visualSize, double hitboxPercentage, BulletPool bulletPool, boolean canHit)`](../src/main/java/Entities/Entity.java#L15) | — |
| [`public abstract void update(double dt)`](../src/main/java/Entities/Entity.java#L24) | — |
| [`public abstract void render(GraphicsContext gc)`](../src/main/java/Entities/Entity.java#L26) | — |
| [`public double getx()`](../src/main/java/Entities/Entity.java#L28) | — |
| [`public void setX(double x)`](../src/main/java/Entities/Entity.java#L32) | — |
| [`public double gety()`](../src/main/java/Entities/Entity.java#L36) | — |
| [`public void setY(double y)`](../src/main/java/Entities/Entity.java#L40) | — |
| [`public boolean isCanHit()`](../src/main/java/Entities/Entity.java#L44) | — |
| [`public void setCanHit(boolean canHit)`](../src/main/java/Entities/Entity.java#L48) | — |
| [`public double getHitboxPercentage()`](../src/main/java/Entities/Entity.java#L52) | — |
| [`public void setHitboxPercentage(double hitboxPercentage)`](../src/main/java/Entities/Entity.java#L56) | — |
| [`public double getVisualSize()`](../src/main/java/Entities/Entity.java#L60) | — |
| [`public void setVisualSize(double visualSize)`](../src/main/java/Entities/Entity.java#L64) | — |

</details>

### Player

Moves Amy, fires shots, implements Focus mode, and tracks health and post-hit invulnerability. [Source](../src/main/java/Entities/Player.java#L28)

<details>
<summary>Fields (25)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`public static Player Instance`](../src/main/java/Entities/Player.java#L31) | — |
| [`private double normalSpeed`](../src/main/java/Entities/Player.java#L33) | — |
| [`private double focusSpeed`](../src/main/java/Entities/Player.java#L34) | — |
| [`private double hitboxPercentage`](../src/main/java/Entities/Player.java#L35) | — |
| [`private int xDir`](../src/main/java/Entities/Player.java#L38) | — |
| [`private int yDir`](../src/main/java/Entities/Player.java#L39) | — |
| [`private boolean isMoving`](../src/main/java/Entities/Player.java#L40) | — |
| [`private boolean left`](../src/main/java/Entities/Player.java#L41) | — |
| [`private boolean right`](../src/main/java/Entities/Player.java#L41) | — |
| [`private boolean up`](../src/main/java/Entities/Player.java#L41) | — |
| [`private boolean down`](../src/main/java/Entities/Player.java#L41) | — |
| [`private boolean shotting`](../src/main/java/Entities/Player.java#L42) | — |
| [`private boolean focus`](../src/main/java/Entities/Player.java#L43) | — |
| [`private final double INVINCIBLE_TIME`](../src/main/java/Entities/Player.java#L45) | — |
| [`private final double ULTINVINCIBLE_TIME`](../src/main/java/Entities/Player.java#L46) | — |
| [`private double invincibleElapse`](../src/main/java/Entities/Player.java#L47) | — |
| [`private int maxHitPoint`](../src/main/java/Entities/Player.java#L49) | — |
| [`private int hitpoint`](../src/main/java/Entities/Player.java#L50) | — |
| [`private final Image[] sprites`](../src/main/java/Entities/Player.java#L53) | — |
| [`private int spriteIndex`](../src/main/java/Entities/Player.java#L54) | — |
| [`private int spriteCounter`](../src/main/java/Entities/Player.java#L55) | — |
| [`private int animationSpeed`](../src/main/java/Entities/Player.java#L56) | — |
| [`private final Image HitboxSprite`](../src/main/java/Entities/Player.java#L58) | — |
| [`private DropShadow dropShadow`](../src/main/java/Entities/Player.java#L62) | — |
| [`private BaseSpawner playerbulletspawner1`](../src/main/java/Entities/Player.java#L65) | — |

</details>

<details>
<summary>Methods (26)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`public Player(double x, double y, double size, double hitboxPercentage, BulletPool playerbulletpool)`](../src/main/java/Entities/Player.java#L68) | — |
| [`public void update(double dt)`](../src/main/java/Entities/Player.java#L113) | — |
| [`public void render(GraphicsContext gc)`](../src/main/java/Entities/Player.java#L124) | — |
| [`private void logicUpdate(double dt)`](../src/main/java/Entities/Player.java#L180) | Reads Focus, advances the invulnerability timer, and enters GAMEOVER at zero HP. |
| [`private void updatePos(double dt)`](../src/main/java/Entities/Player.java#L192) | Reads movement keys, applies Focus speed, and normalizes diagonal input. |
| [`private void shoot(double dt)`](../src/main/java/Entities/Player.java#L229) | Updates the player spawner and toggles its activity based on Z. |
| [`public void resetInvincibleElapse()`](../src/main/java/Entities/Player.java#L241) | Starts one second of invulnerability after a hit, or two seconds during Ultimate. |
| [`public void resetPlayer()`](../src/main/java/Entities/Player.java#L246) | Restores HP and starting coordinates and clears the player projectile pool. |
| [`public void setDirectionX(int xDir)`](../src/main/java/Entities/Player.java#L264) | — |
| [`public int getDirectionX()`](../src/main/java/Entities/Player.java#L269) | — |
| [`public void setDirectionY(int yDir)`](../src/main/java/Entities/Player.java#L273) | — |
| [`public int getDirectionY()`](../src/main/java/Entities/Player.java#L278) | — |
| [`public boolean getIsMoving()`](../src/main/java/Entities/Player.java#L282) | — |
| [`public boolean isDown()`](../src/main/java/Entities/Player.java#L286) | — |
| [`public boolean isLeft()`](../src/main/java/Entities/Player.java#L290) | — |
| [`public boolean isRight()`](../src/main/java/Entities/Player.java#L294) | — |
| [`public boolean isUp()`](../src/main/java/Entities/Player.java#L298) | — |
| [`public void setDown(boolean down)`](../src/main/java/Entities/Player.java#L302) | — |
| [`public void setLeft(boolean left)`](../src/main/java/Entities/Player.java#L306) | — |
| [`public void setRight(boolean right)`](../src/main/java/Entities/Player.java#L310) | — |
| [`public void set_Up(boolean up)`](../src/main/java/Entities/Player.java#L314) | — |
| [`public static Player getInstance()`](../src/main/java/Entities/Player.java#L318) | — |
| [`public void setHitpoint(int hitpoint)`](../src/main/java/Entities/Player.java#L322) | — |
| [`public int getHitpoint()`](../src/main/java/Entities/Player.java#L326) | — |
| [`public double getHitpointPercent()`](../src/main/java/Entities/Player.java#L330) | — |
| [`public double getInvincibleElapse()`](../src/main/java/Entities/Player.java#L334) | — |

</details>

## Package `BossStates`

### BossState

Defines the lifecycle used by attack and transition states. [Source](../src/main/java/BossStates/BossState.java#L6)

<details>
<summary>Methods (5)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`void enter(Boss boss)`](../src/main/java/BossStates/BossState.java#L7) | Called when this state becomes active. |
| [`boolean update(Boss boss, double dt)`](../src/main/java/BossStates/BossState.java#L8) | Advances the state and returns true when it should end. |
| [`void exit(Boss boss)`](../src/main/java/BossStates/BossState.java#L9) | Called when this state leaves control of the boss. |
| [`void render(GraphicsContext gc)`](../src/main/java/BossStates/BossState.java#L10) | Draws any visuals owned by this state. |
| [`default boolean lowHpOnly()`](../src/main/java/BossStates/BossState.java#L12) | Returns false by default and can be overridden by a state. |

</details>

### PHASEDEATH

Defines the defeat state entered by the boss when the final phase ends. [Source](../src/main/java/BossStates/PHASEDEATH.java#L16)

<details>
<summary>Fields (5)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`private final double DURATION`](../src/main/java/BossStates/PHASEDEATH.java#L17) | Time limit for this state, in seconds. |
| [`private final List<BulletSpawner> spawners`](../src/main/java/BossStates/PHASEDEATH.java#L19) | — |
| [`private final List<TimedAction> actions`](../src/main/java/BossStates/PHASEDEATH.java#L20) | — |
| [`private double elapsed`](../src/main/java/BossStates/PHASEDEATH.java#L22) | Time since this state began, in seconds. |
| [`private int nextAction`](../src/main/java/BossStates/PHASEDEATH.java#L23) | — |

</details>

<details>
<summary>Methods (5)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`public PHASEDEATH(BulletPool pool)`](../src/main/java/BossStates/PHASEDEATH.java#L25) | — |
| [`public void enter(Boss boss)`](../src/main/java/BossStates/PHASEDEATH.java#L37) | Starts the state and initializes its timing and emitters. |
| [`public boolean update(Boss boss, double dt)`](../src/main/java/BossStates/PHASEDEATH.java#L46) | Advances the current state and reports whether it is finished. |
| [`public void exit(Boss boss)`](../src/main/java/BossStates/PHASEDEATH.java#L61) | Runs cleanup when this state ends. |
| [`public void render(GraphicsContext gc)`](../src/main/java/BossStates/PHASEDEATH.java#L67) | Runs the drawing hook for the state on the game Canvas. |

</details>

### PHASEEND

Plays the phase change sequence between attack pools. [Source](../src/main/java/BossStates/PHASEEND.java#L16)

<details>
<summary>Fields (5)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`private final double DURATION`](../src/main/java/BossStates/PHASEEND.java#L17) | Time limit for this state, in seconds. |
| [`private final List<BulletSpawner> spawners`](../src/main/java/BossStates/PHASEEND.java#L19) | — |
| [`private final List<TimedAction> actions`](../src/main/java/BossStates/PHASEEND.java#L20) | — |
| [`private double elapsed`](../src/main/java/BossStates/PHASEEND.java#L22) | Time since this state began, in seconds. |
| [`private int nextAction`](../src/main/java/BossStates/PHASEEND.java#L23) | — |

</details>

<details>
<summary>Methods (5)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`public PHASEEND(BulletPool pool)`](../src/main/java/BossStates/PHASEEND.java#L25) | — |
| [`public void enter(Boss boss)`](../src/main/java/BossStates/PHASEEND.java#L37) | Starts the state and initializes its timing and emitters. |
| [`public boolean update(Boss boss, double dt)`](../src/main/java/BossStates/PHASEEND.java#L46) | Advances the current state and reports whether it is finished. |
| [`public void exit(Boss boss)`](../src/main/java/BossStates/PHASEEND.java#L61) | Runs cleanup when this state ends. |
| [`public void render(GraphicsContext gc)`](../src/main/java/BossStates/PHASEEND.java#L67) | Runs the drawing hook for the state on the game Canvas. |

</details>

### PHASEENTER

Moves Constella into the arena, starts the boss theme, and enables damage to the boss. [Source](../src/main/java/BossStates/PHASEENTER.java#L14)

<details>
<summary>Fields (5)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`private final double DURATION`](../src/main/java/BossStates/PHASEENTER.java#L15) | Time limit for this state, in seconds. |
| [`private final List<BulletSpawner> spawners`](../src/main/java/BossStates/PHASEENTER.java#L17) | — |
| [`private final List<TimedAction> actions`](../src/main/java/BossStates/PHASEENTER.java#L18) | — |
| [`private double elapsed`](../src/main/java/BossStates/PHASEENTER.java#L20) | Time since this state began, in seconds. |
| [`private int nextAction`](../src/main/java/BossStates/PHASEENTER.java#L21) | — |

</details>

<details>
<summary>Methods (5)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`public PHASEENTER(BulletPool pool)`](../src/main/java/BossStates/PHASEENTER.java#L23) | — |
| [`public void enter(Boss boss)`](../src/main/java/BossStates/PHASEENTER.java#L35) | Starts the state and initializes its timing and emitters. |
| [`public boolean update(Boss boss, double dt)`](../src/main/java/BossStates/PHASEENTER.java#L44) | Advances the current state and reports whether it is finished. |
| [`public void exit(Boss boss)`](../src/main/java/BossStates/PHASEENTER.java#L59) | Runs cleanup when this state ends. |
| [`public void render(GraphicsContext gc)`](../src/main/java/BossStates/PHASEENTER.java#L65) | Runs the drawing hook for the state on the game Canvas. |

</details>

### Phase1State1

Fires three ring patterns in sequence while repositioning the boss. [Source](../src/main/java/BossStates/Phase1State1.java#L15)

<details>
<summary>Fields (8)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`private final double DURATION`](../src/main/java/BossStates/Phase1State1.java#L17) | Time limit for this state, in seconds. |
| [`private BaseSpawner ringspawner1`](../src/main/java/BossStates/Phase1State1.java#L20) | — |
| [`private BaseSpawner ringspawner2`](../src/main/java/BossStates/Phase1State1.java#L21) | — |
| [`private BaseSpawner ringspawner3`](../src/main/java/BossStates/Phase1State1.java#L22) | — |
| [`private final List<BaseSpawner> spawners`](../src/main/java/BossStates/Phase1State1.java#L24) | — |
| [`private final List<TimedAction> actions`](../src/main/java/BossStates/Phase1State1.java#L25) | — |
| [`private double elapsed`](../src/main/java/BossStates/Phase1State1.java#L27) | Time since this state began, in seconds. |
| [`private int nextAction`](../src/main/java/BossStates/Phase1State1.java#L28) | — |

</details>

<details>
<summary>Methods (6)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`public Phase1State1(BulletPool pool)`](../src/main/java/BossStates/Phase1State1.java#L30) | — |
| [`public void enter(Boss boss)`](../src/main/java/BossStates/Phase1State1.java#L64) | Starts the state and initializes its timing and emitters. |
| [`public void render(GraphicsContext gc)`](../src/main/java/BossStates/Phase1State1.java#L74) | Runs the drawing hook for the state on the game Canvas. |
| [`public boolean update(Boss boss, double dt)`](../src/main/java/BossStates/Phase1State1.java#L80) | Advances the current state and reports whether it is finished. |
| [`public void exit(Boss boss)`](../src/main/java/BossStates/Phase1State1.java#L106) | Runs cleanup when this state ends. |
| [`private void initSpawner(BulletPool pool)`](../src/main/java/BossStates/Phase1State1.java#L113) | — |

</details>

### Phase1State2

Combines 20-way ring patterns with timed boss movement and a later ring volley. [Source](../src/main/java/BossStates/Phase1State2.java#L15)

<details>
<summary>Fields (8)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`private final double DURATION`](../src/main/java/BossStates/Phase1State2.java#L17) | Time limit for this state, in seconds. |
| [`private BaseSpawner ringspawner1`](../src/main/java/BossStates/Phase1State2.java#L20) | — |
| [`private BaseSpawner ringspawner2`](../src/main/java/BossStates/Phase1State2.java#L21) | — |
| [`private BaseSpawner ringspawner3`](../src/main/java/BossStates/Phase1State2.java#L22) | — |
| [`private final List<BaseSpawner> spawners`](../src/main/java/BossStates/Phase1State2.java#L24) | — |
| [`private final List<TimedAction> actions`](../src/main/java/BossStates/Phase1State2.java#L25) | — |
| [`private double elapsed`](../src/main/java/BossStates/Phase1State2.java#L27) | Time since this state began, in seconds. |
| [`private int nextAction`](../src/main/java/BossStates/Phase1State2.java#L28) | — |

</details>

<details>
<summary>Methods (6)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`public Phase1State2(BulletPool pool)`](../src/main/java/BossStates/Phase1State2.java#L30) | — |
| [`public void enter(Boss boss)`](../src/main/java/BossStates/Phase1State2.java#L58) | Starts the state and initializes its timing and emitters. |
| [`public void render(GraphicsContext gc)`](../src/main/java/BossStates/Phase1State2.java#L68) | Runs the drawing hook for the state on the game Canvas. |
| [`public boolean update(Boss boss, double dt)`](../src/main/java/BossStates/Phase1State2.java#L74) | Advances the current state and reports whether it is finished. |
| [`public void exit(Boss boss)`](../src/main/java/BossStates/Phase1State2.java#L101) | Runs cleanup when this state ends. |
| [`private void initSpawner(BulletPool pool)`](../src/main/java/BossStates/Phase1State2.java#L108) | — |

</details>

### Phase1State3

Combines two boss-centered ring emitters with fans from the sides. [Source](../src/main/java/BossStates/Phase1State3.java#L15)

<details>
<summary>Fields (9)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`private final double DURATION`](../src/main/java/BossStates/Phase1State3.java#L17) | Time limit for this state, in seconds. |
| [`private BaseSpawner ringspawner1`](../src/main/java/BossStates/Phase1State3.java#L20) | — |
| [`private BaseSpawner ringspawner2`](../src/main/java/BossStates/Phase1State3.java#L21) | — |
| [`private BaseSpawner fanspawner1`](../src/main/java/BossStates/Phase1State3.java#L22) | — |
| [`private BaseSpawner fanspawner2`](../src/main/java/BossStates/Phase1State3.java#L23) | — |
| [`private final List<BaseSpawner> spawners`](../src/main/java/BossStates/Phase1State3.java#L25) | — |
| [`private final List<TimedAction> actions`](../src/main/java/BossStates/Phase1State3.java#L26) | — |
| [`private double elapsed`](../src/main/java/BossStates/Phase1State3.java#L28) | Time since this state began, in seconds. |
| [`private int nextAction`](../src/main/java/BossStates/Phase1State3.java#L29) | — |

</details>

<details>
<summary>Methods (6)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`public Phase1State3(BulletPool pool)`](../src/main/java/BossStates/Phase1State3.java#L31) | — |
| [`public void enter(Boss boss)`](../src/main/java/BossStates/Phase1State3.java#L60) | Starts the state and initializes its timing and emitters. |
| [`public boolean update(Boss boss, double dt)`](../src/main/java/BossStates/Phase1State3.java#L70) | Advances the current state and reports whether it is finished. |
| [`public void exit(Boss boss)`](../src/main/java/BossStates/Phase1State3.java#L94) | Runs cleanup when this state ends. |
| [`public void render(GraphicsContext gc)`](../src/main/java/BossStates/Phase1State3.java#L101) | Runs the drawing hook for the state on the game Canvas. |
| [`private void initSpawner(BulletPool pool)`](../src/main/java/BossStates/Phase1State3.java#L106) | — |

</details>

### Phase1State4

Moves the boss between random positions while emitting a ring and a three-shot spread. [Source](../src/main/java/BossStates/Phase1State4.java#L15)

<details>
<summary>Fields (7)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`private final double DURATION`](../src/main/java/BossStates/Phase1State4.java#L17) | Time limit for this state, in seconds. |
| [`private BaseSpawner ringspawner1`](../src/main/java/BossStates/Phase1State4.java#L20) | — |
| [`private BaseSpawner bulletspawner1`](../src/main/java/BossStates/Phase1State4.java#L21) | — |
| [`private final List<BaseSpawner> spawners`](../src/main/java/BossStates/Phase1State4.java#L23) | — |
| [`private final List<TimedAction> actions`](../src/main/java/BossStates/Phase1State4.java#L24) | — |
| [`private double elapsed`](../src/main/java/BossStates/Phase1State4.java#L26) | Time since this state began, in seconds. |
| [`private int nextAction`](../src/main/java/BossStates/Phase1State4.java#L27) | — |

</details>

<details>
<summary>Methods (6)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`public Phase1State4(BulletPool pool)`](../src/main/java/BossStates/Phase1State4.java#L29) | — |
| [`public void enter(Boss boss)`](../src/main/java/BossStates/Phase1State4.java#L51) | Starts the state and initializes its timing and emitters. |
| [`public boolean update(Boss boss, double dt)`](../src/main/java/BossStates/Phase1State4.java#L61) | Advances the current state and reports whether it is finished. |
| [`public void exit(Boss boss)`](../src/main/java/BossStates/Phase1State4.java#L87) | Runs cleanup when this state ends. |
| [`public void render(GraphicsContext gc)`](../src/main/java/BossStates/Phase1State4.java#L94) | Runs the drawing hook for the state on the game Canvas. |
| [`private void initSpawner(BulletPool pool)`](../src/main/java/BossStates/Phase1State4.java#L99) | — |

</details>

### Phase1State5

Uses two fixed randomized emitters and a separate emitter attached to the boss. [Source](../src/main/java/BossStates/Phase1State5.java#L14)

<details>
<summary>Fields (8)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`private final double DURATION`](../src/main/java/BossStates/Phase1State5.java#L16) | Time limit for this state, in seconds. |
| [`private BaseSpawner randomspawner1`](../src/main/java/BossStates/Phase1State5.java#L19) | — |
| [`private BaseSpawner randomspawner2`](../src/main/java/BossStates/Phase1State5.java#L20) | — |
| [`private BaseSpawner bulletspawner1`](../src/main/java/BossStates/Phase1State5.java#L21) | — |
| [`private final List<BaseSpawner> spawners`](../src/main/java/BossStates/Phase1State5.java#L23) | — |
| [`private final List<TimedAction> actions`](../src/main/java/BossStates/Phase1State5.java#L24) | — |
| [`private double elapsed`](../src/main/java/BossStates/Phase1State5.java#L26) | Time since this state began, in seconds. |
| [`private int nextAction`](../src/main/java/BossStates/Phase1State5.java#L27) | — |

</details>

<details>
<summary>Methods (7)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`public Phase1State5(BulletPool pool)`](../src/main/java/BossStates/Phase1State5.java#L29) | — |
| [`public void enter(Boss boss)`](../src/main/java/BossStates/Phase1State5.java#L55) | Starts the state and initializes its timing and emitters. |
| [`public boolean update(Boss boss, double dt)`](../src/main/java/BossStates/Phase1State5.java#L65) | Advances the current state and reports whether it is finished. |
| [`public void exit(Boss boss)`](../src/main/java/BossStates/Phase1State5.java#L91) | Runs cleanup when this state ends. |
| [`public void render(GraphicsContext gc)`](../src/main/java/BossStates/Phase1State5.java#L98) | Runs the drawing hook for the state on the game Canvas. |
| [`public void DisableAllSpawner()`](../src/main/java/BossStates/Phase1State5.java#L103) | — |
| [`private void initSpawner(BulletPool pool)`](../src/main/java/BossStates/Phase1State5.java#L109) | — |

</details>

### Phase1State6

Moves the boss and starts a single 15-way ring emitter. [Source](../src/main/java/BossStates/Phase1State6.java#L15)

<details>
<summary>Fields (6)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`private final double DURATION`](../src/main/java/BossStates/Phase1State6.java#L17) | Time limit for this state, in seconds. |
| [`private BaseSpawner ringspawner3`](../src/main/java/BossStates/Phase1State6.java#L20) | — |
| [`private final List<BaseSpawner> spawners`](../src/main/java/BossStates/Phase1State6.java#L22) | — |
| [`private final List<TimedAction> actions`](../src/main/java/BossStates/Phase1State6.java#L23) | — |
| [`private double elapsed`](../src/main/java/BossStates/Phase1State6.java#L25) | Time since this state began, in seconds. |
| [`private int nextAction`](../src/main/java/BossStates/Phase1State6.java#L26) | — |

</details>

<details>
<summary>Methods (6)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`public Phase1State6(BulletPool pool)`](../src/main/java/BossStates/Phase1State6.java#L28) | — |
| [`public void enter(Boss boss)`](../src/main/java/BossStates/Phase1State6.java#L47) | Starts the state and initializes its timing and emitters. |
| [`public void render(GraphicsContext gc)`](../src/main/java/BossStates/Phase1State6.java#L57) | Runs the drawing hook for the state on the game Canvas. |
| [`public boolean update(Boss boss, double dt)`](../src/main/java/BossStates/Phase1State6.java#L63) | Advances the current state and reports whether it is finished. |
| [`public void exit(Boss boss)`](../src/main/java/BossStates/Phase1State6.java#L85) | Runs cleanup when this state ends. |
| [`private void initSpawner(BulletPool pool)`](../src/main/java/BossStates/Phase1State6.java#L92) | — |

</details>

### Phase2State1

Combines emitters at the left and right edges with shots from the top. [Source](../src/main/java/BossStates/Phase2State1.java#L18)

<details>
<summary>Fields (13)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`private final double DURATION`](../src/main/java/BossStates/Phase2State1.java#L20) | Time limit for this state, in seconds. |
| [`private BaseSpawner edge1`](../src/main/java/BossStates/Phase2State1.java#L23) | — |
| [`private BaseSpawner edge2`](../src/main/java/BossStates/Phase2State1.java#L24) | — |
| [`private BaseSpawner edge3`](../src/main/java/BossStates/Phase2State1.java#L25) | — |
| [`private BaseSpawner edge4`](../src/main/java/BossStates/Phase2State1.java#L26) | — |
| [`private BaseSpawner edge5`](../src/main/java/BossStates/Phase2State1.java#L27) | — |
| [`private BaseSpawner edge6`](../src/main/java/BossStates/Phase2State1.java#L28) | — |
| [`private BaseSpawner ringspawner1`](../src/main/java/BossStates/Phase2State1.java#L29) | — |
| [`private BaseSpawner bulletspawner1`](../src/main/java/BossStates/Phase2State1.java#L30) | — |
| [`private final List<BaseSpawner> spawners`](../src/main/java/BossStates/Phase2State1.java#L32) | — |
| [`private final List<TimedAction> actions`](../src/main/java/BossStates/Phase2State1.java#L33) | — |
| [`private double elapsed`](../src/main/java/BossStates/Phase2State1.java#L35) | Time since this state began, in seconds. |
| [`private int nextAction`](../src/main/java/BossStates/Phase2State1.java#L36) | — |

</details>

<details>
<summary>Methods (7)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`public Phase2State1(BulletPool pool)`](../src/main/java/BossStates/Phase2State1.java#L38) | — |
| [`public void enter(Boss boss)`](../src/main/java/BossStates/Phase2State1.java#L80) | Starts the state and initializes its timing and emitters. |
| [`public boolean update(Boss boss, double dt)`](../src/main/java/BossStates/Phase2State1.java#L90) | Advances the current state and reports whether it is finished. |
| [`public void exit(Boss boss)`](../src/main/java/BossStates/Phase2State1.java#L121) | Runs cleanup when this state ends. |
| [`public void render(GraphicsContext gc)`](../src/main/java/BossStates/Phase2State1.java#L128) | Runs the drawing hook for the state on the game Canvas. |
| [`public void DisableAllSpawner()`](../src/main/java/BossStates/Phase2State1.java#L133) | — |
| [`private void initSpawner(BulletPool pool)`](../src/main/java/BossStates/Phase2State1.java#L139) | — |

</details>

### Phase2State2

Stages four ring emitters and a top emitter over a timed sequence. [Source](../src/main/java/BossStates/Phase2State2.java#L15)

<details>
<summary>Fields (10)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`private final double DURATION`](../src/main/java/BossStates/Phase2State2.java#L17) | Time limit for this state, in seconds. |
| [`private BaseSpawner ringspawner1`](../src/main/java/BossStates/Phase2State2.java#L20) | — |
| [`private BaseSpawner ringspawner2`](../src/main/java/BossStates/Phase2State2.java#L21) | — |
| [`private BaseSpawner ringspawner4`](../src/main/java/BossStates/Phase2State2.java#L22) | — |
| [`private BaseSpawner ringspawner3`](../src/main/java/BossStates/Phase2State2.java#L23) | — |
| [`private BaseSpawner bulletspawner1`](../src/main/java/BossStates/Phase2State2.java#L25) | — |
| [`private final List<BaseSpawner> spawners`](../src/main/java/BossStates/Phase2State2.java#L27) | — |
| [`private final List<TimedAction> actions`](../src/main/java/BossStates/Phase2State2.java#L28) | — |
| [`private double elapsed`](../src/main/java/BossStates/Phase2State2.java#L30) | Time since this state began, in seconds. |
| [`private int nextAction`](../src/main/java/BossStates/Phase2State2.java#L31) | — |

</details>

<details>
<summary>Methods (7)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`public Phase2State2(BulletPool pool)`](../src/main/java/BossStates/Phase2State2.java#L33) | — |
| [`public void enter(Boss boss)`](../src/main/java/BossStates/Phase2State2.java#L66) | Starts the state and initializes its timing and emitters. |
| [`public boolean update(Boss boss, double dt)`](../src/main/java/BossStates/Phase2State2.java#L76) | Advances the current state and reports whether it is finished. |
| [`public void exit(Boss boss)`](../src/main/java/BossStates/Phase2State2.java#L106) | Runs cleanup when this state ends. |
| [`public void render(GraphicsContext gc)`](../src/main/java/BossStates/Phase2State2.java#L113) | Runs the drawing hook for the state on the game Canvas. |
| [`public void DisableAllSpawner()`](../src/main/java/BossStates/Phase2State2.java#L118) | — |
| [`private void initSpawner(BulletPool pool)`](../src/main/java/BossStates/Phase2State2.java#L124) | — |

</details>

### Phase2State3

Layers edge fire with wrapping and bouncing star emitters. [Source](../src/main/java/BossStates/Phase2State3.java#L24)

<details>
<summary>Fields (18)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`private final double DURATION`](../src/main/java/BossStates/Phase2State3.java#L26) | Time limit for this state, in seconds. |
| [`private BaseSpawner edge1`](../src/main/java/BossStates/Phase2State3.java#L29) | — |
| [`private BaseSpawner edge2`](../src/main/java/BossStates/Phase2State3.java#L30) | — |
| [`private BaseSpawner edge3`](../src/main/java/BossStates/Phase2State3.java#L31) | — |
| [`private BaseSpawner StarSpawner1`](../src/main/java/BossStates/Phase2State3.java#L33) | — |
| [`private BaseSpawner StarSpawner2`](../src/main/java/BossStates/Phase2State3.java#L34) | — |
| [`private BaseSpawner StarSpawner3`](../src/main/java/BossStates/Phase2State3.java#L35) | — |
| [`private BaseSpawner StarSpawner4`](../src/main/java/BossStates/Phase2State3.java#L36) | — |
| [`private BaseSpawner StarSpawner5`](../src/main/java/BossStates/Phase2State3.java#L37) | — |
| [`private BaseSpawner StarSpawner6`](../src/main/java/BossStates/Phase2State3.java#L38) | — |
| [`private BaseSpawner StarSpawner7`](../src/main/java/BossStates/Phase2State3.java#L39) | — |
| [`private BaseSpawner StarSpawner8`](../src/main/java/BossStates/Phase2State3.java#L40) | — |
| [`private BounceSpawner bouncespawner1`](../src/main/java/BossStates/Phase2State3.java#L42) | — |
| [`private BounceSpawner bouncespawner2`](../src/main/java/BossStates/Phase2State3.java#L43) | — |
| [`private final List<BaseSpawner> spawners`](../src/main/java/BossStates/Phase2State3.java#L46) | — |
| [`private final List<TimedAction> actions`](../src/main/java/BossStates/Phase2State3.java#L47) | — |
| [`private double elapsed`](../src/main/java/BossStates/Phase2State3.java#L49) | Time since this state began, in seconds. |
| [`private int nextAction`](../src/main/java/BossStates/Phase2State3.java#L50) | — |

</details>

<details>
<summary>Methods (8)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`public Phase2State3(BulletPool pool)`](../src/main/java/BossStates/Phase2State3.java#L52) | — |
| [`public void enter(Boss boss)`](../src/main/java/BossStates/Phase2State3.java#L119) | Starts the state and initializes its timing and emitters. |
| [`public void render(GraphicsContext gc)`](../src/main/java/BossStates/Phase2State3.java#L134) | Runs the drawing hook for the state on the game Canvas. |
| [`public boolean update(Boss boss, double dt)`](../src/main/java/BossStates/Phase2State3.java#L140) | Advances the current state and reports whether it is finished. |
| [`public void exit(Boss boss)`](../src/main/java/BossStates/Phase2State3.java#L162) | Runs cleanup when this state ends. |
| [`public void DisableAllSpawner()`](../src/main/java/BossStates/Phase2State3.java#L169) | — |
| [`public void DAllSpawner()`](../src/main/java/BossStates/Phase2State3.java#L175) | — |
| [`private void initSpawner(BulletPool pool)`](../src/main/java/BossStates/Phase2State3.java#L182) | — |

</details>

### Phase2State4

Coordinates one large and two small star emitters. [Source](../src/main/java/BossStates/Phase2State4.java#L20)

<details>
<summary>Fields (8)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`private final double DURATION`](../src/main/java/BossStates/Phase2State4.java#L22) | Time limit for this state, in seconds. |
| [`private BaseSpawner BigStar1`](../src/main/java/BossStates/Phase2State4.java#L25) | — |
| [`private BaseSpawner SmallStar1`](../src/main/java/BossStates/Phase2State4.java#L26) | — |
| [`private BaseSpawner SmallStar2`](../src/main/java/BossStates/Phase2State4.java#L27) | — |
| [`private final List<BaseSpawner> spawners`](../src/main/java/BossStates/Phase2State4.java#L29) | — |
| [`private final List<TimedAction> actions`](../src/main/java/BossStates/Phase2State4.java#L30) | — |
| [`private double elapsed`](../src/main/java/BossStates/Phase2State4.java#L32) | Time since this state began, in seconds. |
| [`private int nextAction`](../src/main/java/BossStates/Phase2State4.java#L33) | — |

</details>

<details>
<summary>Methods (8)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`public Phase2State4(BulletPool pool)`](../src/main/java/BossStates/Phase2State4.java#L35) | — |
| [`public void enter(Boss boss)`](../src/main/java/BossStates/Phase2State4.java#L62) | Starts the state and initializes its timing and emitters. |
| [`public void render(GraphicsContext gc)`](../src/main/java/BossStates/Phase2State4.java#L75) | Runs the drawing hook for the state on the game Canvas. |
| [`public boolean update(Boss boss, double dt)`](../src/main/java/BossStates/Phase2State4.java#L81) | Advances the current state and reports whether it is finished. |
| [`public void exit(Boss boss)`](../src/main/java/BossStates/Phase2State4.java#L103) | Runs cleanup when this state ends. |
| [`public void DisableAllSpawner()`](../src/main/java/BossStates/Phase2State4.java#L110) | — |
| [`public void DAllSpawner()`](../src/main/java/BossStates/Phase2State4.java#L116) | — |
| [`private void initSpawner(BulletPool pool)`](../src/main/java/BossStates/Phase2State4.java#L123) | — |

</details>

### Phase2State5

Combines area fire, top and bottom edge fire, a ring, and a moving star. [Source](../src/main/java/BossStates/Phase2State5.java#L23)

<details>
<summary>Fields (10)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`private final double DURATION`](../src/main/java/BossStates/Phase2State5.java#L25) | Time limit for this state, in seconds. |
| [`private BaseSpawner areaSpawner1`](../src/main/java/BossStates/Phase2State5.java#L28) | — |
| [`private BaseSpawner edge1`](../src/main/java/BossStates/Phase2State5.java#L29) | — |
| [`private BaseSpawner edge2`](../src/main/java/BossStates/Phase2State5.java#L30) | — |
| [`private BaseSpawner ringspawner1`](../src/main/java/BossStates/Phase2State5.java#L31) | — |
| [`private BaseSpawner Star1`](../src/main/java/BossStates/Phase2State5.java#L32) | — |
| [`private List<BaseSpawner> spawners`](../src/main/java/BossStates/Phase2State5.java#L35) | — |
| [`private final List<TimedAction> actions`](../src/main/java/BossStates/Phase2State5.java#L36) | — |
| [`private double elapsed`](../src/main/java/BossStates/Phase2State5.java#L38) | Time since this state began, in seconds. |
| [`private int nextAction`](../src/main/java/BossStates/Phase2State5.java#L39) | — |

</details>

<details>
<summary>Methods (8)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`public Phase2State5(BulletPool pool)`](../src/main/java/BossStates/Phase2State5.java#L41) | — |
| [`public void enter(Boss boss)`](../src/main/java/BossStates/Phase2State5.java#L71) | Starts the state and initializes its timing and emitters. |
| [`public void render(GraphicsContext gc)`](../src/main/java/BossStates/Phase2State5.java#L84) | Runs the drawing hook for the state on the game Canvas. |
| [`public boolean update(Boss boss, double dt)`](../src/main/java/BossStates/Phase2State5.java#L90) | Advances the current state and reports whether it is finished. |
| [`public void exit(Boss boss)`](../src/main/java/BossStates/Phase2State5.java#L114) | Runs cleanup when this state ends. |
| [`public void DisableAllSpawner()`](../src/main/java/BossStates/Phase2State5.java#L123) | — |
| [`public void DisableAllObject()`](../src/main/java/BossStates/Phase2State5.java#L129) | — |
| [`private void initSpawner(BulletPool pool)`](../src/main/java/BossStates/Phase2State5.java#L136) | — |

</details>

### Phase2State6

Sends small stars down the arena and a larger star across it. [Source](../src/main/java/BossStates/Phase2State6.java#L20)

<details>
<summary>Fields (8)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`private final double DURATION`](../src/main/java/BossStates/Phase2State6.java#L22) | Time limit for this state, in seconds. |
| [`private BaseSpawner BigStar1`](../src/main/java/BossStates/Phase2State6.java#L25) | — |
| [`private BaseSpawner SmallStar1`](../src/main/java/BossStates/Phase2State6.java#L26) | — |
| [`private BaseSpawner SmallStar2`](../src/main/java/BossStates/Phase2State6.java#L27) | — |
| [`private final List<BaseSpawner> spawners`](../src/main/java/BossStates/Phase2State6.java#L29) | — |
| [`private final List<TimedAction> actions`](../src/main/java/BossStates/Phase2State6.java#L30) | — |
| [`private double elapsed`](../src/main/java/BossStates/Phase2State6.java#L32) | Time since this state began, in seconds. |
| [`private int nextAction`](../src/main/java/BossStates/Phase2State6.java#L33) | — |

</details>

<details>
<summary>Methods (8)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`public Phase2State6(BulletPool pool)`](../src/main/java/BossStates/Phase2State6.java#L35) | — |
| [`public void enter(Boss boss)`](../src/main/java/BossStates/Phase2State6.java#L62) | Starts the state and initializes its timing and emitters. |
| [`public void render(GraphicsContext gc)`](../src/main/java/BossStates/Phase2State6.java#L75) | Runs the drawing hook for the state on the game Canvas. |
| [`public boolean update(Boss boss, double dt)`](../src/main/java/BossStates/Phase2State6.java#L81) | Advances the current state and reports whether it is finished. |
| [`public void exit(Boss boss)`](../src/main/java/BossStates/Phase2State6.java#L103) | Runs cleanup when this state ends. |
| [`public void DisableAllSpawner()`](../src/main/java/BossStates/Phase2State6.java#L110) | — |
| [`public void DAllSpawner()`](../src/main/java/BossStates/Phase2State6.java#L116) | — |
| [`private void initSpawner(BulletPool pool)`](../src/main/java/BossStates/Phase2State6.java#L123) | — |

</details>

### Phase2State7

Uses small stars, border stars, and a ring emitter in the same attack. [Source](../src/main/java/BossStates/Phase2State7.java#L21)

<details>
<summary>Fields (12)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`private final double DURATION`](../src/main/java/BossStates/Phase2State7.java#L23) | Time limit for this state, in seconds. |
| [`private BaseSpawner SmallStar1`](../src/main/java/BossStates/Phase2State7.java#L27) | — |
| [`private BaseSpawner SmallStar2`](../src/main/java/BossStates/Phase2State7.java#L28) | — |
| [`private BaseSpawner BorderStar1`](../src/main/java/BossStates/Phase2State7.java#L29) | — |
| [`private BaseSpawner BorderStar2`](../src/main/java/BossStates/Phase2State7.java#L30) | — |
| [`private BaseSpawner BorderStar3`](../src/main/java/BossStates/Phase2State7.java#L31) | — |
| [`private BaseSpawner BorderStar4`](../src/main/java/BossStates/Phase2State7.java#L32) | — |
| [`private BaseSpawner RingSpawner1`](../src/main/java/BossStates/Phase2State7.java#L33) | — |
| [`private final List<BaseSpawner> spawners`](../src/main/java/BossStates/Phase2State7.java#L35) | — |
| [`private final List<TimedAction> actions`](../src/main/java/BossStates/Phase2State7.java#L36) | — |
| [`private double elapsed`](../src/main/java/BossStates/Phase2State7.java#L38) | Time since this state began, in seconds. |
| [`private int nextAction`](../src/main/java/BossStates/Phase2State7.java#L39) | — |

</details>

<details>
<summary>Methods (8)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`public Phase2State7(BulletPool pool)`](../src/main/java/BossStates/Phase2State7.java#L41) | — |
| [`public void enter(Boss boss)`](../src/main/java/BossStates/Phase2State7.java#L87) | Starts the state and initializes its timing and emitters. |
| [`public void render(GraphicsContext gc)`](../src/main/java/BossStates/Phase2State7.java#L101) | Runs the drawing hook for the state on the game Canvas. |
| [`public boolean update(Boss boss, double dt)`](../src/main/java/BossStates/Phase2State7.java#L107) | Advances the current state and reports whether it is finished. |
| [`public void exit(Boss boss)`](../src/main/java/BossStates/Phase2State7.java#L130) | Runs cleanup when this state ends. |
| [`public void DisableAllSpawner()`](../src/main/java/BossStates/Phase2State7.java#L137) | — |
| [`public void DAllSpawner()`](../src/main/java/BossStates/Phase2State7.java#L143) | — |
| [`private void initSpawner(BulletPool pool)`](../src/main/java/BossStates/Phase2State7.java#L150) | — |

</details>

### Phase2_3Shared

Reuses a ring attack in both later boss phases. [Source](../src/main/java/BossStates/Phase2_3Shared.java#L13)

<details>
<summary>Fields (6)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`private final double DURATION`](../src/main/java/BossStates/Phase2_3Shared.java#L15) | Time limit for this state, in seconds. |
| [`private BaseSpawner ringspawner3`](../src/main/java/BossStates/Phase2_3Shared.java#L18) | — |
| [`private final List<BaseSpawner> spawners`](../src/main/java/BossStates/Phase2_3Shared.java#L20) | — |
| [`private final List<TimedAction> actions`](../src/main/java/BossStates/Phase2_3Shared.java#L21) | — |
| [`private double elapsed`](../src/main/java/BossStates/Phase2_3Shared.java#L23) | Time since this state began, in seconds. |
| [`private int nextAction`](../src/main/java/BossStates/Phase2_3Shared.java#L24) | — |

</details>

<details>
<summary>Methods (6)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`public Phase2_3Shared(BulletPool pool)`](../src/main/java/BossStates/Phase2_3Shared.java#L26) | — |
| [`public void enter(Boss boss)`](../src/main/java/BossStates/Phase2_3Shared.java#L45) | Starts the state and initializes its timing and emitters. |
| [`public void render(GraphicsContext gc)`](../src/main/java/BossStates/Phase2_3Shared.java#L55) | Runs the drawing hook for the state on the game Canvas. |
| [`public boolean update(Boss boss, double dt)`](../src/main/java/BossStates/Phase2_3Shared.java#L61) | Advances the current state and reports whether it is finished. |
| [`public void exit(Boss boss)`](../src/main/java/BossStates/Phase2_3Shared.java#L83) | Runs cleanup when this state ends. |
| [`private void initSpawner(BulletPool pool)`](../src/main/java/BossStates/Phase2_3Shared.java#L90) | — |

</details>

### Phase3State1

Activates edge and star emitters in successive waves. [Source](../src/main/java/BossStates/Phase3State1.java#L24)

<details>
<summary>Fields (41)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`private final double DURATION`](../src/main/java/BossStates/Phase3State1.java#L26) | Time limit for this state, in seconds. |
| [`private BaseSpawner edge1`](../src/main/java/BossStates/Phase3State1.java#L29) | — |
| [`private BaseSpawner edge2`](../src/main/java/BossStates/Phase3State1.java#L30) | — |
| [`private BaseSpawner edge3`](../src/main/java/BossStates/Phase3State1.java#L31) | — |
| [`private BaseSpawner StarSpawner1`](../src/main/java/BossStates/Phase3State1.java#L33) | — |
| [`private BaseSpawner StarSpawner2`](../src/main/java/BossStates/Phase3State1.java#L34) | — |
| [`private BaseSpawner StarSpawner3`](../src/main/java/BossStates/Phase3State1.java#L35) | — |
| [`private BaseSpawner StarSpawner4`](../src/main/java/BossStates/Phase3State1.java#L36) | — |
| [`private BaseSpawner StarSpawner5`](../src/main/java/BossStates/Phase3State1.java#L37) | — |
| [`private BaseSpawner StarSpawner6`](../src/main/java/BossStates/Phase3State1.java#L38) | — |
| [`private BaseSpawner StarSpawner7`](../src/main/java/BossStates/Phase3State1.java#L39) | — |
| [`private BaseSpawner StarSpawner8`](../src/main/java/BossStates/Phase3State1.java#L40) | — |
| [`private BaseSpawner StarSpawner9`](../src/main/java/BossStates/Phase3State1.java#L41) | — |
| [`private BaseSpawner StarSpawner10`](../src/main/java/BossStates/Phase3State1.java#L42) | — |
| [`private BaseSpawner StarSpawner11`](../src/main/java/BossStates/Phase3State1.java#L43) | — |
| [`private BaseSpawner StarSpawner12`](../src/main/java/BossStates/Phase3State1.java#L44) | — |
| [`private BaseSpawner StarSpawner13`](../src/main/java/BossStates/Phase3State1.java#L45) | — |
| [`private BaseSpawner StarSpawner14`](../src/main/java/BossStates/Phase3State1.java#L46) | — |
| [`private BaseSpawner StarSpawner15`](../src/main/java/BossStates/Phase3State1.java#L47) | — |
| [`private BaseSpawner StarSpawner16`](../src/main/java/BossStates/Phase3State1.java#L48) | — |
| [`private BaseSpawner StarSpawner17`](../src/main/java/BossStates/Phase3State1.java#L49) | — |
| [`private BaseSpawner StarSpawner18`](../src/main/java/BossStates/Phase3State1.java#L50) | — |
| [`private BaseSpawner StarSpawner19`](../src/main/java/BossStates/Phase3State1.java#L51) | — |
| [`private BaseSpawner StarSpawner20`](../src/main/java/BossStates/Phase3State1.java#L52) | — |
| [`private BaseSpawner StarSpawner21`](../src/main/java/BossStates/Phase3State1.java#L53) | — |
| [`private BaseSpawner StarSpawner22`](../src/main/java/BossStates/Phase3State1.java#L54) | — |
| [`private BaseSpawner StarSpawner23`](../src/main/java/BossStates/Phase3State1.java#L55) | — |
| [`private BaseSpawner StarSpawner24`](../src/main/java/BossStates/Phase3State1.java#L56) | — |
| [`private BaseSpawner StarSpawner25`](../src/main/java/BossStates/Phase3State1.java#L57) | — |
| [`private BaseSpawner StarSpawner26`](../src/main/java/BossStates/Phase3State1.java#L58) | — |
| [`private BaseSpawner StarSpawner27`](../src/main/java/BossStates/Phase3State1.java#L59) | — |
| [`private BaseSpawner StarSpawner28`](../src/main/java/BossStates/Phase3State1.java#L60) | — |
| [`private BaseSpawner StarSpawner29`](../src/main/java/BossStates/Phase3State1.java#L61) | — |
| [`private BaseSpawner StarSpawner30`](../src/main/java/BossStates/Phase3State1.java#L62) | — |
| [`private BaseSpawner StarSpawner31`](../src/main/java/BossStates/Phase3State1.java#L63) | — |
| [`private BaseSpawner StarSpawner32`](../src/main/java/BossStates/Phase3State1.java#L64) | — |
| [`private BaseSpawner RingSpawner1`](../src/main/java/BossStates/Phase3State1.java#L66) | — |
| [`private final List<BaseSpawner> spawners`](../src/main/java/BossStates/Phase3State1.java#L69) | — |
| [`private final List<TimedAction> actions`](../src/main/java/BossStates/Phase3State1.java#L70) | — |
| [`private double elapsed`](../src/main/java/BossStates/Phase3State1.java#L72) | Time since this state began, in seconds. |
| [`private int nextAction`](../src/main/java/BossStates/Phase3State1.java#L73) | — |

</details>

<details>
<summary>Methods (7)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`public Phase3State1(BulletPool pool)`](../src/main/java/BossStates/Phase3State1.java#L75) | — |
| [`public void enter(Boss boss)`](../src/main/java/BossStates/Phase3State1.java#L148) | Starts the state and initializes its timing and emitters. |
| [`public void render(GraphicsContext gc)`](../src/main/java/BossStates/Phase3State1.java#L161) | Runs the drawing hook for the state on the game Canvas. |
| [`public boolean update(Boss boss, double dt)`](../src/main/java/BossStates/Phase3State1.java#L167) | Advances the current state and reports whether it is finished. |
| [`public void exit(Boss boss)`](../src/main/java/BossStates/Phase3State1.java#L194) | Runs cleanup when this state ends. |
| [`public void DisableAllSpawner()`](../src/main/java/BossStates/Phase3State1.java#L202) | — |
| [`private void initSpawner(BulletPool pool)`](../src/main/java/BossStates/Phase3State1.java#L209) | — |

</details>

### Phase3State2

Layers three radial emitters in a timed ring attack. [Source](../src/main/java/BossStates/Phase3State2.java#L18)

<details>
<summary>Fields (8)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`private final double DURATION`](../src/main/java/BossStates/Phase3State2.java#L20) | Time limit for this state, in seconds. |
| [`private BaseSpawner ringspawner1`](../src/main/java/BossStates/Phase3State2.java#L23) | — |
| [`private BaseSpawner ringspawner2`](../src/main/java/BossStates/Phase3State2.java#L24) | — |
| [`private BaseSpawner ringspawner3`](../src/main/java/BossStates/Phase3State2.java#L25) | — |
| [`private final List<BaseSpawner> spawners`](../src/main/java/BossStates/Phase3State2.java#L27) | — |
| [`private final List<TimedAction> actions`](../src/main/java/BossStates/Phase3State2.java#L28) | — |
| [`private double elapsed`](../src/main/java/BossStates/Phase3State2.java#L30) | Time since this state began, in seconds. |
| [`private int nextAction`](../src/main/java/BossStates/Phase3State2.java#L31) | — |

</details>

<details>
<summary>Methods (6)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`public Phase3State2(BulletPool pool)`](../src/main/java/BossStates/Phase3State2.java#L33) | — |
| [`public void enter(Boss boss)`](../src/main/java/BossStates/Phase3State2.java#L67) | Starts the state and initializes its timing and emitters. |
| [`public boolean update(Boss boss, double dt)`](../src/main/java/BossStates/Phase3State2.java#L77) | Advances the current state and reports whether it is finished. |
| [`public void exit(Boss boss)`](../src/main/java/BossStates/Phase3State2.java#L96) | Runs cleanup when this state ends. |
| [`public void render(GraphicsContext gc)`](../src/main/java/BossStates/Phase3State2.java#L103) | Runs the drawing hook for the state on the game Canvas. |
| [`private void initSpawner(BulletPool pool)`](../src/main/java/BossStates/Phase3State2.java#L108) | — |

</details>

### Phase3State3

Schedules multiple edge and star emitters around the arena. [Source](../src/main/java/BossStates/Phase3State3.java#L23)

<details>
<summary>Fields (17)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`private final double DURATION`](../src/main/java/BossStates/Phase3State3.java#L25) | Time limit for this state, in seconds. |
| [`private BaseSpawner EdgeSpawner1`](../src/main/java/BossStates/Phase3State3.java#L28) | — |
| [`private BaseSpawner EdgeSpawner2`](../src/main/java/BossStates/Phase3State3.java#L29) | — |
| [`private BaseSpawner EdgeSpawner3`](../src/main/java/BossStates/Phase3State3.java#L30) | — |
| [`private BaseSpawner EdgeSpawner4`](../src/main/java/BossStates/Phase3State3.java#L31) | — |
| [`private BaseSpawner EdgeSpawner5`](../src/main/java/BossStates/Phase3State3.java#L32) | — |
| [`private BaseSpawner EdgeSpawner6`](../src/main/java/BossStates/Phase3State3.java#L33) | — |
| [`private BaseSpawner EdgeSpawner7`](../src/main/java/BossStates/Phase3State3.java#L34) | — |
| [`private BaseSpawner EdgeSpawner8`](../src/main/java/BossStates/Phase3State3.java#L35) | — |
| [`private BaseSpawner StarSpawner1`](../src/main/java/BossStates/Phase3State3.java#L37) | — |
| [`private BaseSpawner StarSpawner2`](../src/main/java/BossStates/Phase3State3.java#L38) | — |
| [`private BaseSpawner StarSpawner3`](../src/main/java/BossStates/Phase3State3.java#L39) | — |
| [`private BaseSpawner StarSpawner4`](../src/main/java/BossStates/Phase3State3.java#L40) | — |
| [`private final List<BaseSpawner> spawners`](../src/main/java/BossStates/Phase3State3.java#L43) | — |
| [`private final List<TimedAction> actions`](../src/main/java/BossStates/Phase3State3.java#L44) | — |
| [`private double elapsed`](../src/main/java/BossStates/Phase3State3.java#L46) | Time since this state began, in seconds. |
| [`private int nextAction`](../src/main/java/BossStates/Phase3State3.java#L47) | — |

</details>

<details>
<summary>Methods (7)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`public Phase3State3(BulletPool pool)`](../src/main/java/BossStates/Phase3State3.java#L49) | — |
| [`public void DisableAllSpawner()`](../src/main/java/BossStates/Phase3State3.java#L128) | — |
| [`public void enter(Boss boss)`](../src/main/java/BossStates/Phase3State3.java#L134) | Starts the state and initializes its timing and emitters. |
| [`public boolean update(Boss boss, double dt)`](../src/main/java/BossStates/Phase3State3.java#L144) | Advances the current state and reports whether it is finished. |
| [`public void exit(Boss boss)`](../src/main/java/BossStates/Phase3State3.java#L164) | Runs cleanup when this state ends. |
| [`public void render(GraphicsContext gc)`](../src/main/java/BossStates/Phase3State3.java#L171) | Runs the drawing hook for the state on the game Canvas. |
| [`private void initSpawner(BulletPool pool)`](../src/main/java/BossStates/Phase3State3.java#L178) | — |

</details>

### Phase3State4

Combines visible ring emitters with additional radial volleys. [Source](../src/main/java/BossStates/Phase3State4.java#L21)

<details>
<summary>Fields (13)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`private final double DURATION`](../src/main/java/BossStates/Phase3State4.java#L23) | Time limit for this state, in seconds. |
| [`private BaseSpawner RingSpawner1`](../src/main/java/BossStates/Phase3State4.java#L26) | — |
| [`private BaseSpawner RingSpawner2`](../src/main/java/BossStates/Phase3State4.java#L27) | — |
| [`private BaseSpawner RingSpawner3`](../src/main/java/BossStates/Phase3State4.java#L28) | — |
| [`private BaseSpawner RingSpawner4`](../src/main/java/BossStates/Phase3State4.java#L29) | — |
| [`private BaseSpawner RingSpawner5`](../src/main/java/BossStates/Phase3State4.java#L30) | — |
| [`private BaseSpawner RingSpawner6`](../src/main/java/BossStates/Phase3State4.java#L32) | — |
| [`private BaseSpawner RingSpawner7`](../src/main/java/BossStates/Phase3State4.java#L33) | — |
| [`private BaseSpawner RingSpawner8`](../src/main/java/BossStates/Phase3State4.java#L34) | — |
| [`private final List<BaseSpawner> spawners`](../src/main/java/BossStates/Phase3State4.java#L38) | — |
| [`private final List<TimedAction> actions`](../src/main/java/BossStates/Phase3State4.java#L39) | — |
| [`private double elapsed`](../src/main/java/BossStates/Phase3State4.java#L41) | Time since this state began, in seconds. |
| [`private int nextAction`](../src/main/java/BossStates/Phase3State4.java#L42) | — |

</details>

<details>
<summary>Methods (7)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`public Phase3State4(BulletPool pool)`](../src/main/java/BossStates/Phase3State4.java#L44) | — |
| [`public void DisableAllSpawner()`](../src/main/java/BossStates/Phase3State4.java#L97) | — |
| [`public void enter(Boss boss)`](../src/main/java/BossStates/Phase3State4.java#L103) | Starts the state and initializes its timing and emitters. |
| [`public boolean update(Boss boss, double dt)`](../src/main/java/BossStates/Phase3State4.java#L113) | Advances the current state and reports whether it is finished. |
| [`public void exit(Boss boss)`](../src/main/java/BossStates/Phase3State4.java#L151) | Runs cleanup when this state ends. |
| [`public void render(GraphicsContext gc)`](../src/main/java/BossStates/Phase3State4.java#L158) | Runs the drawing hook for the state on the game Canvas. |
| [`private void initSpawner(BulletPool pool)`](../src/main/java/BossStates/Phase3State4.java#L165) | — |

</details>

## Package `ProjectiesLogic`

### Bullet

Stores a reusable projectile's position, movement, lifetime, visual state, and hitbox. [Source](../src/main/java/ProjectiesLogic/Bullet.java#L12)

<details>
<summary>Fields (17)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`private boolean isPlayer`](../src/main/java/ProjectiesLogic/Bullet.java#L13) | — |
| [`private boolean active`](../src/main/java/ProjectiesLogic/Bullet.java#L14) | — |
| [`private double x`](../src/main/java/ProjectiesLogic/Bullet.java#L15) | — |
| [`private double y`](../src/main/java/ProjectiesLogic/Bullet.java#L15) | — |
| [`private double vx`](../src/main/java/ProjectiesLogic/Bullet.java#L16) | — |
| [`private double vy`](../src/main/java/ProjectiesLogic/Bullet.java#L16) | — |
| [`private double currentSpeed`](../src/main/java/ProjectiesLogic/Bullet.java#L17) | — |
| [`private double maxSpeed`](../src/main/java/ProjectiesLogic/Bullet.java#L17) | — |
| [`private double acceleration`](../src/main/java/ProjectiesLogic/Bullet.java#L18) | — |
| [`private double currentDegree`](../src/main/java/ProjectiesLogic/Bullet.java#L19) | — |
| [`private double angularVelocity`](../src/main/java/ProjectiesLogic/Bullet.java#L19) | — |
| [`private BulletType type`](../src/main/java/ProjectiesLogic/Bullet.java#L20) | — |
| [`private double visualSpinSpeed`](../src/main/java/ProjectiesLogic/Bullet.java#L21) | — |
| [`private double lifetime`](../src/main/java/ProjectiesLogic/Bullet.java#L22) | — |
| [`private double age`](../src/main/java/ProjectiesLogic/Bullet.java#L22) | — |
| [`private double Size`](../src/main/java/ProjectiesLogic/Bullet.java#L23) | — |
| [`private double hitboxSize`](../src/main/java/ProjectiesLogic/Bullet.java#L24) | — |

</details>

<details>
<summary>Methods (9)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`public Bullet()`](../src/main/java/ProjectiesLogic/Bullet.java#L26) | — |
| [`public void update(double dt)`](../src/main/java/ProjectiesLogic/Bullet.java#L43) | Advances velocity, heading, position, and lifetime by the time step. |
| [`public void reset(BulletType type, double visualSpinSpeed, double x, double y, double newSpeed, double newAngle, double newAcceleration, double newAngularVelocity, boolean isPlayer, double lifetime)`](../src/main/java/ProjectiesLogic/Bullet.java#L63) | Loads all position, movement, sprite, ownership, and lifetime data into a projectile for reuse. |
| [`public void render(GraphicsContext gc)`](../src/main/java/ProjectiesLogic/Bullet.java#L81) | — |
| [`public boolean isActive()`](../src/main/java/ProjectiesLogic/Bullet.java#L106) | — |
| [`public void setActive(boolean active)`](../src/main/java/ProjectiesLogic/Bullet.java#L110) | — |
| [`public double getX()`](../src/main/java/ProjectiesLogic/Bullet.java#L114) | — |
| [`public double getY()`](../src/main/java/ProjectiesLogic/Bullet.java#L118) | — |
| [`public double getHitboxSize()`](../src/main/java/ProjectiesLogic/Bullet.java#L122) | — |

</details>

### BulletConfig

Sets projectile types, speed range, acceleration, angular velocity, lifetime, and aim mode. [Source](../src/main/java/ProjectiesLogic/BulletConfig.java#L8)

<details>
<summary>Fields (10)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`private final List<BulletType> types`](../src/main/java/ProjectiesLogic/BulletConfig.java#L10) | — |
| [`private final double visualSpinSpeed`](../src/main/java/ProjectiesLogic/BulletConfig.java#L11) | — |
| [`private final double minSpeed`](../src/main/java/ProjectiesLogic/BulletConfig.java#L13) | — |
| [`private final double maxSpeed`](../src/main/java/ProjectiesLogic/BulletConfig.java#L14) | — |
| [`private final double acceleration`](../src/main/java/ProjectiesLogic/BulletConfig.java#L16) | — |
| [`private final double angularVelocity`](../src/main/java/ProjectiesLogic/BulletConfig.java#L17) | — |
| [`private final double lifetime`](../src/main/java/ProjectiesLogic/BulletConfig.java#L19) | — |
| [`private final boolean playerBullet`](../src/main/java/ProjectiesLogic/BulletConfig.java#L21) | — |
| [`private final boolean Lockon`](../src/main/java/ProjectiesLogic/BulletConfig.java#L22) | — |
| [`Random random`](../src/main/java/ProjectiesLogic/BulletConfig.java#L25) | — |

</details>

<details>
<summary>Methods (10)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`public BulletConfig(List<BulletType> types, double visualSpinSpeed, double minSpeed, double maxSpeed, double acceleration, double angularVelocity, double lifetime, boolean playerBullet, boolean lockON)`](../src/main/java/ProjectiesLogic/BulletConfig.java#L27) | — |
| [`public List<BulletType> getTypes()`](../src/main/java/ProjectiesLogic/BulletConfig.java#L49) | — |
| [`public BulletType getRandomType()`](../src/main/java/ProjectiesLogic/BulletConfig.java#L53) | Samples a type from the configured projectile sprite choices. |
| [`public double getRandomSpeed()`](../src/main/java/ProjectiesLogic/BulletConfig.java#L57) | Samples a speed from the configured range. |
| [`public double getAcceleration()`](../src/main/java/ProjectiesLogic/BulletConfig.java#L61) | — |
| [`public double getAngularVelocity()`](../src/main/java/ProjectiesLogic/BulletConfig.java#L62) | — |
| [`public double getLifetime()`](../src/main/java/ProjectiesLogic/BulletConfig.java#L63) | — |
| [`public boolean isPlayerBullet()`](../src/main/java/ProjectiesLogic/BulletConfig.java#L64) | — |
| [`public boolean isLockon()`](../src/main/java/ProjectiesLogic/BulletConfig.java#L65) | — |
| [`public double getVisualSpinSpeed()`](../src/main/java/ProjectiesLogic/BulletConfig.java#L66) | — |

</details>

### BulletPattern

Specifies bullet count and angular spread for a volley. [Source](../src/main/java/ProjectiesLogic/BulletPattern.java#L3)

<details>
<summary>Fields (2)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`private int bulletCount`](../src/main/java/ProjectiesLogic/BulletPattern.java#L5) | — |
| [`private double spreadAngle`](../src/main/java/ProjectiesLogic/BulletPattern.java#L6) | — |

</details>

<details>
<summary>Methods (3)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`public BulletPattern(int bulletCount, double spreadAngle)`](../src/main/java/ProjectiesLogic/BulletPattern.java#L8) | — |
| [`public double getSpreadAngle()`](../src/main/java/ProjectiesLogic/BulletPattern.java#L15) | — |
| [`public int getBulletCount()`](../src/main/java/ProjectiesLogic/BulletPattern.java#L19) | — |

</details>

### BulletPool

Maintains active and free projectile collections so bullet objects can be reused. [Source](../src/main/java/ProjectiesLogic/BulletPool.java#L16)

<details>
<summary>Fields (2)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`private final ArrayList<Bullet> activeBullets`](../src/main/java/ProjectiesLogic/BulletPool.java#L18) | Projectiles tracked by the update loop, including inactive entries awaiting recycle. |
| [`private final Deque<Bullet> free`](../src/main/java/ProjectiesLogic/BulletPool.java#L19) | Pool entries available for reuse. |

</details>

<details>
<summary>Methods (7)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`public BulletPool(int capacity)`](../src/main/java/ProjectiesLogic/BulletPool.java#L21) | — |
| [`public Bullet obtain()`](../src/main/java/ProjectiesLogic/BulletPool.java#L27) | Takes an available projectile or allocates one and adds it to the active list. |
| [`public void updateAll(double dt)`](../src/main/java/ProjectiesLogic/BulletPool.java#L41) | Updates live projectiles and recycles inactive ones with swap removal. |
| [`public void renderAll(GraphicsContext gc)`](../src/main/java/ProjectiesLogic/BulletPool.java#L73) | Draws projectiles that are still marked active. |
| [`public ArrayList<Bullet> getActiveBullets()`](../src/main/java/ProjectiesLogic/BulletPool.java#L81) | — |
| [`public Deque<Bullet> getFreeBullets()`](../src/main/java/ProjectiesLogic/BulletPool.java#L85) | — |
| [`public void clearAll()`](../src/main/java/ProjectiesLogic/BulletPool.java#L89) | Marks projectiles inactive and emits flashes for eligible positions. The current loop exits at the first already inactive entry. |

</details>

### BulletSpawner

Schedules bursts, calculates angles, and initializes bullets from a pool. [Source](../src/main/java/ProjectiesLogic/BulletSpawner.java#L14)

<details>
<summary>Fields (16)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`private final BulletPool bulletPool`](../src/main/java/ProjectiesLogic/BulletSpawner.java#L17) | — |
| [`private boolean isActive`](../src/main/java/ProjectiesLogic/BulletSpawner.java#L19) | — |
| [`private double x`](../src/main/java/ProjectiesLogic/BulletSpawner.java#L20) | — |
| [`private double y`](../src/main/java/ProjectiesLogic/BulletSpawner.java#L20) | — |
| [`private double baseAngle`](../src/main/java/ProjectiesLogic/BulletSpawner.java#L23) | — |
| [`private double spinSpeed`](../src/main/java/ProjectiesLogic/BulletSpawner.java#L24) | — |
| [`private double spawnRandomAngle`](../src/main/java/ProjectiesLogic/BulletSpawner.java#L26) | — |
| [`private BulletPattern bPattern`](../src/main/java/ProjectiesLogic/BulletSpawner.java#L29) | — |
| [`private BulletConfig bConfig`](../src/main/java/ProjectiesLogic/BulletSpawner.java#L32) | — |
| [`public double burstInterval`](../src/main/java/ProjectiesLogic/BulletSpawner.java#L35) | — |
| [`public int shotsPerBurst`](../src/main/java/ProjectiesLogic/BulletSpawner.java#L36) | — |
| [`public double cooldownTime`](../src/main/java/ProjectiesLogic/BulletSpawner.java#L37) | — |
| [`public double elapse`](../src/main/java/ProjectiesLogic/BulletSpawner.java#L38) | — |
| [`private int shotsFired`](../src/main/java/ProjectiesLogic/BulletSpawner.java#L41) | — |
| [`private boolean inCooldown`](../src/main/java/ProjectiesLogic/BulletSpawner.java#L42) | — |
| [`private SoundId soundId`](../src/main/java/ProjectiesLogic/BulletSpawner.java#L44) | — |

</details>

<details>
<summary>Methods (31)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`public BulletSpawner(BulletPool bulletPool, double x, double y, SpawnerConfig spawnerConfig, BulletConfig bConfig, BulletPattern bPattern)`](../src/main/java/ProjectiesLogic/BulletSpawner.java#L48) | — |
| [`public void update(double dt)`](../src/main/java/ProjectiesLogic/BulletSpawner.java#L86) | Advances spin and cooldown or burst timers, then fires when the active emitter is due. |
| [`private void fire()`](../src/main/java/ProjectiesLogic/BulletSpawner.java#L114) | Computes the shot angles and resets bullets obtained from the pool. |
| [`public void start()`](../src/main/java/ProjectiesLogic/BulletSpawner.java#L152) | Enables emission and resets burst counters if the spawner was inactive. |
| [`public void stop()`](../src/main/java/ProjectiesLogic/BulletSpawner.java#L161) | Disables emission. |
| [`public BulletConfig getbConfig()`](../src/main/java/ProjectiesLogic/BulletSpawner.java#L166) | — |
| [`public void setbConfig(BulletConfig bconfig)`](../src/main/java/ProjectiesLogic/BulletSpawner.java#L170) | — |
| [`public BulletPattern getbPattern()`](../src/main/java/ProjectiesLogic/BulletSpawner.java#L175) | — |
| [`public void setbPattern(BulletPattern bulletPattern)`](../src/main/java/ProjectiesLogic/BulletSpawner.java#L179) | — |
| [`public BulletPool getBulletPool()`](../src/main/java/ProjectiesLogic/BulletSpawner.java#L184) | — |
| [`public void setActive(boolean active)`](../src/main/java/ProjectiesLogic/BulletSpawner.java#L188) | — |
| [`public boolean isActive()`](../src/main/java/ProjectiesLogic/BulletSpawner.java#L192) | — |
| [`public void setX(double x)`](../src/main/java/ProjectiesLogic/BulletSpawner.java#L196) | — |
| [`public double getX()`](../src/main/java/ProjectiesLogic/BulletSpawner.java#L200) | — |
| [`public void setY(double y)`](../src/main/java/ProjectiesLogic/BulletSpawner.java#L204) | — |
| [`public double getY()`](../src/main/java/ProjectiesLogic/BulletSpawner.java#L208) | — |
| [`public void setBaseAngle(double baseAngle)`](../src/main/java/ProjectiesLogic/BulletSpawner.java#L212) | — |
| [`public double getBaseAngle()`](../src/main/java/ProjectiesLogic/BulletSpawner.java#L216) | — |
| [`public double getSpawnRandomAngle()`](../src/main/java/ProjectiesLogic/BulletSpawner.java#L220) | — |
| [`public void setSpawnRandomAngle(double spawnRandomAngle)`](../src/main/java/ProjectiesLogic/BulletSpawner.java#L224) | — |
| [`public void setSpinSpeed(double spinSpeed)`](../src/main/java/ProjectiesLogic/BulletSpawner.java#L228) | — |
| [`public double getSpinSpeed()`](../src/main/java/ProjectiesLogic/BulletSpawner.java#L232) | — |
| [`public void setBurstInterval(double burstInterval)`](../src/main/java/ProjectiesLogic/BulletSpawner.java#L236) | — |
| [`public double getBurstInterval()`](../src/main/java/ProjectiesLogic/BulletSpawner.java#L240) | — |
| [`public void setShotsPerBurst(int shotsPerBurst)`](../src/main/java/ProjectiesLogic/BulletSpawner.java#L244) | — |
| [`public int getShotsFired()`](../src/main/java/ProjectiesLogic/BulletSpawner.java#L248) | — |
| [`public void setCooldownTime(double cooldownTime)`](../src/main/java/ProjectiesLogic/BulletSpawner.java#L252) | — |
| [`public double getCooldownTime()`](../src/main/java/ProjectiesLogic/BulletSpawner.java#L256) | — |
| [`public boolean isInCooldown()`](../src/main/java/ProjectiesLogic/BulletSpawner.java#L260) | — |
| [`public double getElapse()`](../src/main/java/ProjectiesLogic/BulletSpawner.java#L264) | — |
| [`public void setSoundId(SoundId soundId)`](../src/main/java/ProjectiesLogic/BulletSpawner.java#L268) | — |

</details>

### SpawnerConfig

Provides a spawner's initial angle, angular randomness, spin, and burst timing. [Source](../src/main/java/ProjectiesLogic/SpawnerConfig.java#L3)

<details>
<summary>Fields (6)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`private double baseAngle`](../src/main/java/ProjectiesLogic/SpawnerConfig.java#L4) | — |
| [`private double spinSpeed`](../src/main/java/ProjectiesLogic/SpawnerConfig.java#L5) | — |
| [`private double spawnRandomAngle`](../src/main/java/ProjectiesLogic/SpawnerConfig.java#L6) | — |
| [`private double burstInterval`](../src/main/java/ProjectiesLogic/SpawnerConfig.java#L8) | — |
| [`private int shotsPerBurst`](../src/main/java/ProjectiesLogic/SpawnerConfig.java#L9) | — |
| [`private double cooldownTime`](../src/main/java/ProjectiesLogic/SpawnerConfig.java#L10) | — |

</details>

<details>
<summary>Methods (7)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`public SpawnerConfig(double baseAngle, double spinSpeed, double spawnRandomAngle, double burstInterval, int shotsPerBurst, double cooldownTime)`](../src/main/java/ProjectiesLogic/SpawnerConfig.java#L12) | — |
| [`public double getBaseAngle()`](../src/main/java/ProjectiesLogic/SpawnerConfig.java#L30) | — |
| [`public double getSpawnRandomAngle()`](../src/main/java/ProjectiesLogic/SpawnerConfig.java#L34) | — |
| [`public double getCooldownTime()`](../src/main/java/ProjectiesLogic/SpawnerConfig.java#L38) | — |
| [`public double getSpinSpeed()`](../src/main/java/ProjectiesLogic/SpawnerConfig.java#L42) | — |
| [`public int getShotsPerBurst()`](../src/main/java/ProjectiesLogic/SpawnerConfig.java#L46) | — |
| [`public double getBurstInterval()`](../src/main/java/ProjectiesLogic/SpawnerConfig.java#L50) | — |

</details>

## Package `PrefabPattern`

### BaseSpawner

Wraps a bullet emitter in an entity that can be positioned, rendered, and enabled independently. [Source](../src/main/java/PrefabPattern/BaseSpawner.java#L13)

<details>
<summary>Fields (4)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`protected Image sprite`](../src/main/java/PrefabPattern/BaseSpawner.java#L15) | — |
| [`protected final double visualSpinSpeed`](../src/main/java/PrefabPattern/BaseSpawner.java#L16) | — |
| [`protected boolean active`](../src/main/java/PrefabPattern/BaseSpawner.java#L18) | — |
| [`protected BulletSpawner bulletSpawner`](../src/main/java/PrefabPattern/BaseSpawner.java#L20) | — |

</details>

<details>
<summary>Methods (11)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`public BaseSpawner(double x, double y, double visualSize, double hitboxPercentage, BulletPool bulletPool, boolean canHit, Image sprite, double visualSpinSpeed, BulletConfig bulletConfig, BulletPattern bulletPattern, SpawnerConfig spawnerConfig)`](../src/main/java/PrefabPattern/BaseSpawner.java#L22) | — |
| [`public void update(double dt)`](../src/main/java/PrefabPattern/BaseSpawner.java#L44) | — |
| [`public void render(GraphicsContext gc)`](../src/main/java/PrefabPattern/BaseSpawner.java#L51) | — |
| [`public void StopSpawn()`](../src/main/java/PrefabPattern/BaseSpawner.java#L78) | — |
| [`public void StartSpawn()`](../src/main/java/PrefabPattern/BaseSpawner.java#L83) | Starts emission from the underlying BulletSpawner. |
| [`public void StartObject()`](../src/main/java/PrefabPattern/BaseSpawner.java#L88) | Enables the emitter entity. |
| [`public void StopObject()`](../src/main/java/PrefabPattern/BaseSpawner.java#L95) | — |
| [`public BulletSpawner getBulletSpawner()`](../src/main/java/PrefabPattern/BaseSpawner.java#L103) | Provides access to the wrapped emitter for attack scripting. |
| [`public void setX(double x)`](../src/main/java/PrefabPattern/BaseSpawner.java#L108) | — |
| [`public void setY(double y)`](../src/main/java/PrefabPattern/BaseSpawner.java#L113) | — |
| [`public boolean isActive()`](../src/main/java/PrefabPattern/BaseSpawner.java#L118) | — |

</details>

### BounceSpawner

Moves an emitter and reverses velocity at an arena boundary. [Source](../src/main/java/PrefabPattern/BounceSpawner.java#L14)

<details>
<summary>Fields (6)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`private double vx`](../src/main/java/PrefabPattern/BounceSpawner.java#L16) | — |
| [`private double vy`](../src/main/java/PrefabPattern/BounceSpawner.java#L17) | — |
| [`private double Startx`](../src/main/java/PrefabPattern/BounceSpawner.java#L19) | — |
| [`private double Starty`](../src/main/java/PrefabPattern/BounceSpawner.java#L20) | — |
| [`private double Startvy`](../src/main/java/PrefabPattern/BounceSpawner.java#L22) | — |
| [`private double Startvx`](../src/main/java/PrefabPattern/BounceSpawner.java#L23) | — |

</details>

<details>
<summary>Methods (6)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`public BounceSpawner(double x, double y, double visualSize, double hitboxPercentage, BulletPool bulletPool, boolean canHit, Image sprite, double visualSpinSpeed, BulletConfig bulletConfig, BulletPattern bulletPattern, SpawnerConfig spawnerConfig, double vx, double vy)`](../src/main/java/PrefabPattern/BounceSpawner.java#L25) | — |
| [`public BounceSpawner(double x, double y, double visualSize, double hitboxPercentage, BulletPool bulletPool, boolean canHit, Image sprite, double visualSpinSpeed, BulletConfig bulletConfig, BulletPattern bulletPattern, SpawnerConfig spawnerConfig, double Speed)`](../src/main/java/PrefabPattern/BounceSpawner.java#L51) | — |
| [`public void update(double dt)`](../src/main/java/PrefabPattern/BounceSpawner.java#L77) | — |
| [`public void render(GraphicsContext gc)`](../src/main/java/PrefabPattern/BounceSpawner.java#L83) | — |
| [`private void moveLogic(double dt)`](../src/main/java/PrefabPattern/BounceSpawner.java#L87) | — |
| [`public void ResetMove()`](../src/main/java/PrefabPattern/BounceSpawner.java#L108) | — |

</details>

### BoundSpawner

Moves an emitter continuously and wraps it to the opposite side of the arena. [Source](../src/main/java/PrefabPattern/BoundSpawner.java#L11)

<details>
<summary>Fields (4)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`private double vx`](../src/main/java/PrefabPattern/BoundSpawner.java#L13) | — |
| [`private double vy`](../src/main/java/PrefabPattern/BoundSpawner.java#L14) | — |
| [`private double Startx`](../src/main/java/PrefabPattern/BoundSpawner.java#L16) | — |
| [`private double Starty`](../src/main/java/PrefabPattern/BoundSpawner.java#L17) | — |

</details>

<details>
<summary>Methods (5)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`public BoundSpawner(double x, double y, double visualSize, double hitboxPercentage, BulletPool bulletPool, boolean canHit, Image sprite, double visualSpinSpeed, BulletConfig bulletConfig, BulletPattern bulletPattern, SpawnerConfig spawnerConfig, double vx, double vy)`](../src/main/java/PrefabPattern/BoundSpawner.java#L19) | — |
| [`public void update(double dt)`](../src/main/java/PrefabPattern/BoundSpawner.java#L42) | — |
| [`public void render(GraphicsContext gc)`](../src/main/java/PrefabPattern/BoundSpawner.java#L48) | — |
| [`private void moveLogic(double dt)`](../src/main/java/PrefabPattern/BoundSpawner.java#L52) | — |
| [`public void ResetMove()`](../src/main/java/PrefabPattern/BoundSpawner.java#L68) | — |

</details>

### IResetMove

Declares the reset operation for moving spawners. [Source](../src/main/java/PrefabPattern/IResetMove.java#L3)

<details>
<summary>Methods (1)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`public void ResetMove()`](../src/main/java/PrefabPattern/IResetMove.java#L4) | — |

</details>

### SpeedSpawner

Moves an emitter until it exits the extended arena, then deactivates and resets it. [Source](../src/main/java/PrefabPattern/SpeedSpawner.java#L11)

<details>
<summary>Fields (4)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`private double vx`](../src/main/java/PrefabPattern/SpeedSpawner.java#L12) | — |
| [`private double vy`](../src/main/java/PrefabPattern/SpeedSpawner.java#L13) | — |
| [`private double Startx`](../src/main/java/PrefabPattern/SpeedSpawner.java#L15) | — |
| [`private double Starty`](../src/main/java/PrefabPattern/SpeedSpawner.java#L16) | — |

</details>

<details>
<summary>Methods (5)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`public SpeedSpawner(double x, double y, double visualSize, double hitboxPercentage, BulletPool bulletPool, boolean canHit, Image sprite, double visualSpinSpeed, BulletConfig bulletConfig, BulletPattern bulletPattern, SpawnerConfig spawnerConfig, double vx, double vy)`](../src/main/java/PrefabPattern/SpeedSpawner.java#L18) | — |
| [`public void update(double dt)`](../src/main/java/PrefabPattern/SpeedSpawner.java#L41) | — |
| [`public void render(GraphicsContext gc)`](../src/main/java/PrefabPattern/SpeedSpawner.java#L47) | — |
| [`private void moveLogic(double dt)`](../src/main/java/PrefabPattern/SpeedSpawner.java#L51) | — |
| [`public void ResetMove()`](../src/main/java/PrefabPattern/SpeedSpawner.java#L79) | — |

</details>

## Package `System`

### CollisionSystem

Tests circular hitboxes and applies damage, score, invulnerability, and hit feedback. [Source](../src/main/java/System/CollisionSystem.java#L16)

<details>
<summary>Methods (4)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`public static boolean checkCollisionCircle(double x1, double y1, double radius1, double x2, double y2, double radius2)`](../src/main/java/System/CollisionSystem.java#L18) | Compares squared center distance with the square of the combined radii. |
| [`public static void CheckPlayerHit(BulletPool bulletPool, Player player)`](../src/main/java/System/CollisionSystem.java#L33) | Applies one point of damage from a boss bullet when Amy is vulnerable. |
| [`public static void CheckBossHit(BulletPool bulletPool, Boss boss)`](../src/main/java/System/CollisionSystem.java#L59) | Processes player projectile hits and applies either normal or Ultimate damage and score. |
| [`public static void CheckPlayerHitObject(BaseSpawner baseSpawner, Player player)`](../src/main/java/System/CollisionSystem.java#L79) | Checks contact damage from an active spawner with collision enabled. |

</details>

### ParticleSystem

Reuses flash objects for projectile clears and other visual effects. [Source](../src/main/java/System/ParticleSystem.java#L18)

<details>
<summary>Fields (3)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`public static final ParticleSystem INSTANCE`](../src/main/java/System/ParticleSystem.java#L21) | — |
| [`private final ArrayList<Flash> active`](../src/main/java/System/ParticleSystem.java#L23) | — |
| [`private final ArrayDeque<Flash> free`](../src/main/java/System/ParticleSystem.java#L24) | Pool entries available for reuse. |

</details>

<details>
<summary>Methods (7)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`public ParticleSystem(int capacity)`](../src/main/java/System/ParticleSystem.java#L26) | — |
| [`public void update(double dt)`](../src/main/java/System/ParticleSystem.java#L32) | — |
| [`public void render(GraphicsContext gc)`](../src/main/java/System/ParticleSystem.java#L54) | — |
| [`public Flash obtain()`](../src/main/java/System/ParticleSystem.java#L63) | Obtains a reusable flash and adds it to the active list. |
| [`public void flashCircle(double x, double y, double duration)`](../src/main/java/System/ParticleSystem.java#L77) | Sets up a circular flash at the given position. |
| [`public void flashCircle(double x, double y, double duration, int Size)`](../src/main/java/System/ParticleSystem.java#L83) | Sets up a circular flash at the given position. |
| [`public void resetParticleSystem()`](../src/main/java/System/ParticleSystem.java#L90) | — |

</details>

### ParticleSystem.Flash

[Source](../src/main/java/System/ParticleSystem.java#L98)

<details>
<summary>Fields (7)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`double x`](../src/main/java/System/ParticleSystem.java#L99) | — |
| [`double y`](../src/main/java/System/ParticleSystem.java#L99) | — |
| [`double duration`](../src/main/java/System/ParticleSystem.java#L100) | — |
| [`double age`](../src/main/java/System/ParticleSystem.java#L101) | — |
| [`boolean active`](../src/main/java/System/ParticleSystem.java#L102) | — |
| [`int Size`](../src/main/java/System/ParticleSystem.java#L103) | — |
| [`private Image sprite`](../src/main/java/System/ParticleSystem.java#L104) | — |

</details>

<details>
<summary>Methods (5)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`void reset(double x, double y, double duration, int Size)`](../src/main/java/System/ParticleSystem.java#L106) | — |
| [`void update(double dt)`](../src/main/java/System/ParticleSystem.java#L115) | — |
| [`boolean isFinished()`](../src/main/java/System/ParticleSystem.java#L125) | — |
| [`void render(GraphicsContext gc)`](../src/main/java/System/ParticleSystem.java#L129) | — |
| [`private double flashEnvelope(double age, double attack, double duration)`](../src/main/java/System/ParticleSystem.java#L147) | — |

</details>

### ScreenShake

Tracks a short-lived camera offset for combat feedback. [Source](../src/main/java/System/ScreenShake.java#L3)

<details>
<summary>Fields (4)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`private double elapsed`](../src/main/java/System/ScreenShake.java#L4) | Elapsed time for this component, in seconds. |
| [`private double remaining`](../src/main/java/System/ScreenShake.java#L5) | — |
| [`private double duration`](../src/main/java/System/ScreenShake.java#L6) | — |
| [`private double strength`](../src/main/java/System/ScreenShake.java#L7) | — |

</details>

<details>
<summary>Methods (4)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`public void trigger(double duration, double strength)`](../src/main/java/System/ScreenShake.java#L9) | Starts a shake with the requested duration and strength. |
| [`public void update(double dt)`](../src/main/java/System/ScreenShake.java#L16) | — |
| [`public double getX()`](../src/main/java/System/ScreenShake.java#L23) | — |
| [`public double getY()`](../src/main/java/System/ScreenShake.java#L29) | — |

</details>

## Package `UI`

### BackGround

Updates and draws the arena background. [Source](../src/main/java/UI/BackGround.java#L9)

<details>
<summary>Fields (15)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`private final double width`](../src/main/java/UI/BackGround.java#L11) | — |
| [`private final double height`](../src/main/java/UI/BackGround.java#L12) | — |
| [`private final Image Stars1`](../src/main/java/UI/BackGround.java#L14) | — |
| [`private final Image Stars2`](../src/main/java/UI/BackGround.java#L15) | — |
| [`private final Image Stars3`](../src/main/java/UI/BackGround.java#L17) | — |
| [`private final Image Stars4`](../src/main/java/UI/BackGround.java#L18) | — |
| [`private final Image Stars5`](../src/main/java/UI/BackGround.java#L20) | — |
| [`private final Image Stars6`](../src/main/java/UI/BackGround.java#L21) | — |
| [`private final Image Stars7`](../src/main/java/UI/BackGround.java#L23) | — |
| [`private final Image Stars8`](../src/main/java/UI/BackGround.java#L24) | — |
| [`private final Image bgOverlay`](../src/main/java/UI/BackGround.java#L26) | — |
| [`private double offsetY1`](../src/main/java/UI/BackGround.java#L27) | — |
| [`private double offsetY2`](../src/main/java/UI/BackGround.java#L28) | — |
| [`private double offsetY3`](../src/main/java/UI/BackGround.java#L29) | — |
| [`private double offsetY4`](../src/main/java/UI/BackGround.java#L30) | — |

</details>

<details>
<summary>Methods (2)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`public void update(double dt)`](../src/main/java/UI/BackGround.java#L32) | — |
| [`public void render(GraphicsContext gc)`](../src/main/java/UI/BackGround.java#L47) | — |

</details>

### Border

Draws black strips outside the central play area. [Source](../src/main/java/UI/Border.java#L6)

<details>
<summary>Methods (1)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`public void render(GraphicsContext gc)`](../src/main/java/UI/Border.java#L7) | — |

</details>

### GameFinishScreen

Draws the common result panel with score, time, and controls. [Source](../src/main/java/UI/GameFinishScreen.java#L16)

<details>
<summary>Fields (7)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`public static GameFinishScreen INSTANCE`](../src/main/java/UI/GameFinishScreen.java#L17) | — |
| [`private double elapsed`](../src/main/java/UI/GameFinishScreen.java#L18) | Elapsed time for this component, in seconds. |
| [`private boolean start`](../src/main/java/UI/GameFinishScreen.java#L19) | — |
| [`private Font Bigfont`](../src/main/java/UI/GameFinishScreen.java#L20) | — |
| [`private Font Smallfont`](../src/main/java/UI/GameFinishScreen.java#L21) | — |
| [`private Font Tinyfont`](../src/main/java/UI/GameFinishScreen.java#L22) | — |
| [`private Image GameWin`](../src/main/java/UI/GameFinishScreen.java#L24) | — |

</details>

<details>
<summary>Methods (4)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`public void reset()`](../src/main/java/UI/GameFinishScreen.java#L26) | — |
| [`public void update(double dt)`](../src/main/java/UI/GameFinishScreen.java#L31) | — |
| [`public void start()`](../src/main/java/UI/GameFinishScreen.java#L36) | — |
| [`public void render(GraphicsContext gc)`](../src/main/java/UI/GameFinishScreen.java#L40) | — |

</details>

### GameOverScreen

Runs the game over presentation and starts the shared result panel. [Source](../src/main/java/UI/GameOverScreen.java#L12)

<details>
<summary>Fields (3)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`private double elapsed`](../src/main/java/UI/GameOverScreen.java#L13) | Elapsed time for this component, in seconds. |
| [`private boolean Songplayed`](../src/main/java/UI/GameOverScreen.java#L14) | — |
| [`private Image sprite`](../src/main/java/UI/GameOverScreen.java#L15) | — |

</details>

<details>
<summary>Methods (5)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`public GameOverScreen()`](../src/main/java/UI/GameOverScreen.java#L17) | — |
| [`public void render(GraphicsContext gc)`](../src/main/java/UI/GameOverScreen.java#L20) | — |
| [`public void update(double dt)`](../src/main/java/UI/GameOverScreen.java#L30) | — |
| [`public void updateLogic(double dt)`](../src/main/java/UI/GameOverScreen.java#L36) | — |
| [`public void reset()`](../src/main/java/UI/GameOverScreen.java#L45) | — |

</details>

### GameStatUI

Formats and renders the current score and time in the HUD. [Source](../src/main/java/UI/GameStatUI.java#L11)

<details>
<summary>Fields (2)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`private Font Bigfont`](../src/main/java/UI/GameStatUI.java#L14) | — |
| [`private Font Smallfont`](../src/main/java/UI/GameStatUI.java#L15) | — |

</details>

<details>
<summary>Methods (1)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`public void render(GraphicsContext gc)`](../src/main/java/UI/GameStatUI.java#L17) | — |

</details>

### GameWinScreen

Runs the victory presentation and enables exit from the result screen. [Source](../src/main/java/UI/GameWinScreen.java#L10)

<details>
<summary>Fields (3)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`public static GameWinScreen INSTANCE`](../src/main/java/UI/GameWinScreen.java#L11) | — |
| [`private double elapsed`](../src/main/java/UI/GameWinScreen.java#L12) | Elapsed time for this component, in seconds. |
| [`private boolean Songplayed`](../src/main/java/UI/GameWinScreen.java#L13) | — |

</details>

<details>
<summary>Methods (5)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`public GameWinScreen()`](../src/main/java/UI/GameWinScreen.java#L15) | — |
| [`public void render(GraphicsContext gc)`](../src/main/java/UI/GameWinScreen.java#L18) | — |
| [`public void update(double dt)`](../src/main/java/UI/GameWinScreen.java#L21) | — |
| [`public void updateLogic(double dt)`](../src/main/java/UI/GameWinScreen.java#L27) | — |
| [`public void reset()`](../src/main/java/UI/GameWinScreen.java#L36) | — |

</details>

### Healthbar

Renders Constella's health above the arena and Amy's health in the HUD. [Source](../src/main/java/UI/Healthbar.java#L11)

<details>
<summary>Fields (2)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`private Image hpBar`](../src/main/java/UI/Healthbar.java#L13) | — |
| [`private Image hpBarBorder`](../src/main/java/UI/Healthbar.java#L14) | — |

</details>

<details>
<summary>Methods (1)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`public void render(GraphicsContext gc)`](../src/main/java/UI/Healthbar.java#L15) | — |

</details>

### MainMenu

Draws the title state surface. GameManager handles the start key. [Source](../src/main/java/UI/MainMenu.java#L9)

<details>
<summary>Methods (2)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`public void update(double dt)`](../src/main/java/UI/MainMenu.java#L12) | — |
| [`public void render(GraphicsContext gc)`](../src/main/java/UI/MainMenu.java#L16) | — |

</details>

### ScreenFade

Renders the overlay that follows the game transition timer. [Source](../src/main/java/UI/ScreenFade.java#L10)

<details>
<summary>Methods (1)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`public void render(GraphicsContext gc)`](../src/main/java/UI/ScreenFade.java#L11) | — |

</details>

### UltimateBar

Charges, activates and drains Ultimate, and renders its gauge and concert effects. [Source](../src/main/java/UI/UltimateBar.java#L20)

<details>
<summary>Fields (18)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`public static UltimateBar Instance`](../src/main/java/UI/UltimateBar.java#L21) | — |
| [`private final double MAXULTENERGY`](../src/main/java/UI/UltimateBar.java#L23) | Charge needed to activate Ultimate (50). |
| [`private double GAINULTRATE`](../src/main/java/UI/UltimateBar.java#L24) | — |
| [`private double currentEnergy`](../src/main/java/UI/UltimateBar.java#L25) | — |
| [`private final double UlTDURATION`](../src/main/java/UI/UltimateBar.java#L27) | Target Ultimate duration (30 seconds). |
| [`private double UlTtimer`](../src/main/java/UI/UltimateBar.java#L28) | — |
| [`private boolean InUltimate`](../src/main/java/UI/UltimateBar.java#L29) | — |
| [`private final double drainRate`](../src/main/java/UI/UltimateBar.java#L30) | — |
| [`private Image[] UltAnimation`](../src/main/java/UI/UltimateBar.java#L33) | — |
| [`private Image UltBar`](../src/main/java/UI/UltimateBar.java#L34) | — |
| [`private Image UltBarBorder`](../src/main/java/UI/UltimateBar.java#L35) | — |
| [`private Image UltBarDetail`](../src/main/java/UI/UltimateBar.java#L36) | — |
| [`private Image UltBarText`](../src/main/java/UI/UltimateBar.java#L37) | — |
| [`private Image UltDetail1`](../src/main/java/UI/UltimateBar.java#L38) | — |
| [`private Image EdgeGradient`](../src/main/java/UI/UltimateBar.java#L39) | — |
| [`private int spriteIndex`](../src/main/java/UI/UltimateBar.java#L45) | — |
| [`private int spriteCounter`](../src/main/java/UI/UltimateBar.java#L46) | — |
| [`private int animationSpeed`](../src/main/java/UI/UltimateBar.java#L47) | — |

</details>

<details>
<summary>Methods (7)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`public UltimateBar()`](../src/main/java/UI/UltimateBar.java#L51) | — |
| [`public void update(double dt)`](../src/main/java/UI/UltimateBar.java#L65) | Charges energy or drains it during Ultimate and reads the activation key. |
| [`public void render(GraphicsContext gc)`](../src/main/java/UI/UltimateBar.java#L90) | — |
| [`public void playULTIMATE()`](../src/main/java/UI/UltimateBar.java#L124) | Starts the concert theme, clears boss bullets, and triggers activation feedback during play. |
| [`public void resetUltBar()`](../src/main/java/UI/UltimateBar.java#L135) | — |
| [`public boolean isInUltimate()`](../src/main/java/UI/UltimateBar.java#L142) | — |
| [`private void barRender(GraphicsContext gc)`](../src/main/java/UI/UltimateBar.java#L146) | Draws the gauge fill, border, detail overlay, and full-charge prompt. |

</details>

## Package `SpriteLoader`

### BulletType

Associates projectile types with their sprite and hitbox settings. [Source](../src/main/java/SpriteLoader/BulletType.java#L7)

<details>
<summary>Fields (97)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`public static final BulletType ENEMY_ORB1`](../src/main/java/SpriteLoader/BulletType.java#L9) | — |
| [`public static final BulletType ENEMY_ORB2`](../src/main/java/SpriteLoader/BulletType.java#L10) | — |
| [`public static final BulletType ENEMY_ORB3`](../src/main/java/SpriteLoader/BulletType.java#L11) | — |
| [`public static final BulletType ENEMY_ORB4`](../src/main/java/SpriteLoader/BulletType.java#L12) | — |
| [`public static final BulletType ENEMY_ORB5`](../src/main/java/SpriteLoader/BulletType.java#L13) | — |
| [`public static final BulletType ENEMY_ORB6`](../src/main/java/SpriteLoader/BulletType.java#L14) | — |
| [`public static final BulletType ENEMY_ORB7`](../src/main/java/SpriteLoader/BulletType.java#L15) | — |
| [`public static final BulletType ENEMY_ORB8`](../src/main/java/SpriteLoader/BulletType.java#L16) | — |
| [`public static final BulletType ENEMY_ORB9`](../src/main/java/SpriteLoader/BulletType.java#L17) | — |
| [`public static final BulletType ENEMY_ORB10`](../src/main/java/SpriteLoader/BulletType.java#L18) | — |
| [`public static final BulletType ENEMY_ORB11`](../src/main/java/SpriteLoader/BulletType.java#L19) | — |
| [`public static final BulletType ENEMY_ORB12`](../src/main/java/SpriteLoader/BulletType.java#L20) | — |
| [`public static final BulletType ENEMY_ORB13`](../src/main/java/SpriteLoader/BulletType.java#L21) | — |
| [`public static final BulletType ENEMY_ORB14`](../src/main/java/SpriteLoader/BulletType.java#L22) | — |
| [`public static final BulletType ENEMY_ORB15`](../src/main/java/SpriteLoader/BulletType.java#L23) | — |
| [`public static final BulletType ENEMY_HORB1`](../src/main/java/SpriteLoader/BulletType.java#L24) | — |
| [`public static final BulletType ENEMY_HORB2`](../src/main/java/SpriteLoader/BulletType.java#L25) | — |
| [`public static final BulletType ENEMY_HORB3`](../src/main/java/SpriteLoader/BulletType.java#L26) | — |
| [`public static final BulletType ENEMY_HORB4`](../src/main/java/SpriteLoader/BulletType.java#L27) | — |
| [`public static final BulletType ENEMY_HORB5`](../src/main/java/SpriteLoader/BulletType.java#L28) | — |
| [`public static final BulletType ENEMY_HORB6`](../src/main/java/SpriteLoader/BulletType.java#L29) | — |
| [`public static final BulletType ENEMY_HORB7`](../src/main/java/SpriteLoader/BulletType.java#L30) | — |
| [`public static final BulletType ENEMY_HORB8`](../src/main/java/SpriteLoader/BulletType.java#L31) | — |
| [`public static final BulletType ENEMY_HORB9`](../src/main/java/SpriteLoader/BulletType.java#L32) | — |
| [`public static final BulletType ENEMY_HORB10`](../src/main/java/SpriteLoader/BulletType.java#L33) | — |
| [`public static final BulletType ENEMY_HORB11`](../src/main/java/SpriteLoader/BulletType.java#L34) | — |
| [`public static final BulletType ENEMY_HORB12`](../src/main/java/SpriteLoader/BulletType.java#L35) | — |
| [`public static final BulletType ENEMY_HORB13`](../src/main/java/SpriteLoader/BulletType.java#L36) | — |
| [`public static final BulletType ENEMY_HORB14`](../src/main/java/SpriteLoader/BulletType.java#L37) | — |
| [`public static final BulletType ENEMY_HORB15`](../src/main/java/SpriteLoader/BulletType.java#L38) | — |
| [`public static final BulletType ENEMY_Bullet1`](../src/main/java/SpriteLoader/BulletType.java#L39) | — |
| [`public static final BulletType ENEMY_Bullet2`](../src/main/java/SpriteLoader/BulletType.java#L40) | — |
| [`public static final BulletType ENEMY_Bullet3`](../src/main/java/SpriteLoader/BulletType.java#L41) | — |
| [`public static final BulletType ENEMY_Bullet4`](../src/main/java/SpriteLoader/BulletType.java#L42) | — |
| [`public static final BulletType ENEMY_Bullet5`](../src/main/java/SpriteLoader/BulletType.java#L43) | — |
| [`public static final BulletType ENEMY_Bullet6`](../src/main/java/SpriteLoader/BulletType.java#L44) | — |
| [`public static final BulletType ENEMY_Bullet7`](../src/main/java/SpriteLoader/BulletType.java#L45) | — |
| [`public static final BulletType ENEMY_Bullet8`](../src/main/java/SpriteLoader/BulletType.java#L46) | — |
| [`public static final BulletType ENEMY_Bullet9`](../src/main/java/SpriteLoader/BulletType.java#L47) | — |
| [`public static final BulletType ENEMY_Bullet10`](../src/main/java/SpriteLoader/BulletType.java#L48) | — |
| [`public static final BulletType ENEMY_Bullet11`](../src/main/java/SpriteLoader/BulletType.java#L49) | — |
| [`public static final BulletType ENEMY_Bullet12`](../src/main/java/SpriteLoader/BulletType.java#L50) | — |
| [`public static final BulletType ENEMY_Bullet13`](../src/main/java/SpriteLoader/BulletType.java#L51) | — |
| [`public static final BulletType ENEMY_Bullet14`](../src/main/java/SpriteLoader/BulletType.java#L52) | — |
| [`public static final BulletType ENEMY_Bullet15`](../src/main/java/SpriteLoader/BulletType.java#L53) | — |
| [`public static final BulletType ENEMY_Star1`](../src/main/java/SpriteLoader/BulletType.java#L54) | — |
| [`public static final BulletType ENEMY_Star2`](../src/main/java/SpriteLoader/BulletType.java#L55) | — |
| [`public static final BulletType ENEMY_Star3`](../src/main/java/SpriteLoader/BulletType.java#L56) | — |
| [`public static final BulletType ENEMY_Star4`](../src/main/java/SpriteLoader/BulletType.java#L57) | — |
| [`public static final BulletType ENEMY_Star5`](../src/main/java/SpriteLoader/BulletType.java#L58) | — |
| [`public static final BulletType ENEMY_Star6`](../src/main/java/SpriteLoader/BulletType.java#L59) | — |
| [`public static final BulletType ENEMY_Star7`](../src/main/java/SpriteLoader/BulletType.java#L60) | — |
| [`public static final BulletType ENEMY_Star8`](../src/main/java/SpriteLoader/BulletType.java#L61) | — |
| [`public static final BulletType ENEMY_Star9`](../src/main/java/SpriteLoader/BulletType.java#L62) | — |
| [`public static final BulletType ENEMY_Star10`](../src/main/java/SpriteLoader/BulletType.java#L63) | — |
| [`public static final BulletType ENEMY_Star11`](../src/main/java/SpriteLoader/BulletType.java#L64) | — |
| [`public static final BulletType ENEMY_Star12`](../src/main/java/SpriteLoader/BulletType.java#L65) | — |
| [`public static final BulletType ENEMY_Star13`](../src/main/java/SpriteLoader/BulletType.java#L66) | — |
| [`public static final BulletType ENEMY_Star14`](../src/main/java/SpriteLoader/BulletType.java#L67) | — |
| [`public static final BulletType ENEMY_Star15`](../src/main/java/SpriteLoader/BulletType.java#L68) | — |
| [`public static final BulletType ENEMY_HStar1`](../src/main/java/SpriteLoader/BulletType.java#L69) | — |
| [`public static final BulletType ENEMY_HStar2`](../src/main/java/SpriteLoader/BulletType.java#L70) | — |
| [`public static final BulletType ENEMY_HStar3`](../src/main/java/SpriteLoader/BulletType.java#L71) | — |
| [`public static final BulletType ENEMY_HStar4`](../src/main/java/SpriteLoader/BulletType.java#L72) | — |
| [`public static final BulletType ENEMY_HStar5`](../src/main/java/SpriteLoader/BulletType.java#L73) | — |
| [`public static final BulletType ENEMY_HStar6`](../src/main/java/SpriteLoader/BulletType.java#L74) | — |
| [`public static final BulletType ENEMY_HStar7`](../src/main/java/SpriteLoader/BulletType.java#L75) | — |
| [`public static final BulletType ENEMY_HStar8`](../src/main/java/SpriteLoader/BulletType.java#L76) | — |
| [`public static final BulletType ENEMY_HStar9`](../src/main/java/SpriteLoader/BulletType.java#L77) | — |
| [`public static final BulletType ENEMY_HStar10`](../src/main/java/SpriteLoader/BulletType.java#L78) | — |
| [`public static final BulletType ENEMY_HStar11`](../src/main/java/SpriteLoader/BulletType.java#L79) | — |
| [`public static final BulletType ENEMY_HStar12`](../src/main/java/SpriteLoader/BulletType.java#L80) | — |
| [`public static final BulletType ENEMY_HStar13`](../src/main/java/SpriteLoader/BulletType.java#L81) | — |
| [`public static final BulletType ENEMY_HStar14`](../src/main/java/SpriteLoader/BulletType.java#L82) | — |
| [`public static final BulletType ENEMY_HStar15`](../src/main/java/SpriteLoader/BulletType.java#L83) | — |
| [`public static final BulletType Player_Bullet1`](../src/main/java/SpriteLoader/BulletType.java#L84) | — |
| [`public static final BulletType Player_Bullet2`](../src/main/java/SpriteLoader/BulletType.java#L85) | — |
| [`public static final BulletType Player_Bullet3`](../src/main/java/SpriteLoader/BulletType.java#L86) | — |
| [`public static final BulletType Player_Bullet4`](../src/main/java/SpriteLoader/BulletType.java#L87) | — |
| [`public static final BulletType ENEMY_BSTAR1`](../src/main/java/SpriteLoader/BulletType.java#L88) | — |
| [`public static final BulletType ENEMY_BSTAR2`](../src/main/java/SpriteLoader/BulletType.java#L89) | — |
| [`public static final BulletType ENEMY_BSTAR3`](../src/main/java/SpriteLoader/BulletType.java#L90) | — |
| [`public static final BulletType ENEMY_BSTAR4`](../src/main/java/SpriteLoader/BulletType.java#L91) | — |
| [`public static final BulletType ENEMY_BSTAR5`](../src/main/java/SpriteLoader/BulletType.java#L92) | — |
| [`public static final BulletType ENEMY_BSTAR6`](../src/main/java/SpriteLoader/BulletType.java#L93) | — |
| [`public static final BulletType ENEMY_BSTAR7`](../src/main/java/SpriteLoader/BulletType.java#L94) | — |
| [`public static final BulletType ENEMY_BSTAR8`](../src/main/java/SpriteLoader/BulletType.java#L95) | — |
| [`public static final BulletType ENEMY_BSTAR9`](../src/main/java/SpriteLoader/BulletType.java#L96) | — |
| [`public static final BulletType ENEMY_BSTAR10`](../src/main/java/SpriteLoader/BulletType.java#L97) | — |
| [`public static final BulletType ENEMY_BSTAR11`](../src/main/java/SpriteLoader/BulletType.java#L98) | — |
| [`public static final BulletType ENEMY_BSTAR12`](../src/main/java/SpriteLoader/BulletType.java#L99) | — |
| [`public static final BulletType ENEMY_BSTAR13`](../src/main/java/SpriteLoader/BulletType.java#L100) | — |
| [`public static final BulletType ENEMY_BSTAR14`](../src/main/java/SpriteLoader/BulletType.java#L101) | — |
| [`public static final BulletType ENEMY_BSTAR15`](../src/main/java/SpriteLoader/BulletType.java#L102) | — |
| [`public double visualSize`](../src/main/java/SpriteLoader/BulletType.java#L105) | — |
| [`public double hitRadiusPecentage`](../src/main/java/SpriteLoader/BulletType.java#L106) | — |
| [`public final Image sprite`](../src/main/java/SpriteLoader/BulletType.java#L107) | — |

</details>

<details>
<summary>Methods (1)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`BulletType(int visualSize, double hitRadiusPercentage, int col, int row)`](../src/main/java/SpriteLoader/BulletType.java#L109) | — |

</details>

### SpriteAnimationLoder

Declares an empty class reserved for sprite animation loading. [Source](../src/main/java/SpriteLoader/SpriteAnimationLoder.java#L3)

### SpriteLoader

Caches source sheets and crops sprite images from them. [Source](../src/main/java/SpriteLoader/SpriteLoader.java#L10)

<details>
<summary>Fields (1)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`private static final Map<String, Image> SHEETS`](../src/main/java/SpriteLoader/SpriteLoader.java#L11) | — |

</details>

<details>
<summary>Methods (2)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`public static Image loadSprite(String sourcepath, int frameWidth, int frameHeight, int column, int row)`](../src/main/java/SpriteLoader/SpriteLoader.java#L13) | — |
| [`public static Image loadSpriteSheet(String sourcepath)`](../src/main/java/SpriteLoader/SpriteLoader.java#L35) | — |

</details>

## Package `Sound`

### SoundBus

Enumerates the playback categories controlled by the mixer. [Source](../src/main/java/Sound/SoundBus.java#L3)

<details>
<summary>Fields (4)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`public static final SoundBus SFX`](../src/main/java/Sound/SoundBus.java#L4) | — |
| [`public static final SoundBus MUSIC`](../src/main/java/Sound/SoundBus.java#L4) | — |
| [`public static final SoundBus AMBIENCE`](../src/main/java/Sound/SoundBus.java#L4) | — |
| [`public static final SoundBus UI`](../src/main/java/Sound/SoundBus.java#L4) | — |

</details>

### SoundId

Maps effect IDs to audio paths, bus settings, and playback limits. [Source](../src/main/java/Sound/SoundId.java#L3)

<details>
<summary>Fields (10)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`public static final SoundId STAR_SHOT`](../src/main/java/Sound/SoundId.java#L4) | — |
| [`public static final SoundId PLAYER_SHOT`](../src/main/java/Sound/SoundId.java#L5) | — |
| [`public static final SoundId BOSSCLEARSCREEN`](../src/main/java/Sound/SoundId.java#L6) | — |
| [`public static final SoundId SPAWNSFX1`](../src/main/java/Sound/SoundId.java#L7) | — |
| [`public static final SoundId PLAYER_HIT`](../src/main/java/Sound/SoundId.java#L8) | — |
| [`public static final SoundId PLAYERDEAD`](../src/main/java/Sound/SoundId.java#L9) | — |
| [`public final String path`](../src/main/java/Sound/SoundId.java#L11) | — |
| [`public final SoundBus bus`](../src/main/java/Sound/SoundId.java#L12) | — |
| [`public final long minimumIntervalMs`](../src/main/java/Sound/SoundId.java#L13) | — |
| [`public final double volume`](../src/main/java/Sound/SoundId.java#L14) | — |

</details>

<details>
<summary>Methods (1)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`SoundId(String path, SoundBus bus, long minimumIntervalMs, double volume)`](../src/main/java/Sound/SoundId.java#L16) | — |

</details>

## Package `Utils`

### Settings

Holds window and arena dimensions, timing targets, combat defaults, and debug flags. [Source](../src/main/java/Utils/Settings.java#L3)

<details>
<summary>Fields (12)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`public static final int HORIZONTAL_RESOLUTION`](../src/main/java/Utils/Settings.java#L5) | — |
| [`public static final int VERTICAL_RESOLUTION`](../src/main/java/Utils/Settings.java#L6) | — |
| [`public static final int FPS`](../src/main/java/Utils/Settings.java#L7) | — |
| [`public static final int UPS`](../src/main/java/Utils/Settings.java#L8) | — |
| [`public static final int PIXELSCALE`](../src/main/java/Utils/Settings.java#L9) | — |
| [`public static final int PlayAreaX`](../src/main/java/Utils/Settings.java#L12) | — |
| [`public static final int PlayAreaY`](../src/main/java/Utils/Settings.java#L13) | — |
| [`public static final int BOSSHP`](../src/main/java/Utils/Settings.java#L17) | — |
| [`public static final int PLAYERHITPOINT`](../src/main/java/Utils/Settings.java#L18) | — |
| [`public static final boolean DEBUG_DRAW_HITBOXES`](../src/main/java/Utils/Settings.java#L23) | — |
| [`public static final boolean DEBUG_PLAYER_HIT`](../src/main/java/Utils/Settings.java#L24) | — |
| [`public static final boolean DEBUG_BULLET_POOLCOUNT`](../src/main/java/Utils/Settings.java#L25) | — |

</details>

### TimedAction

Pairs a time offset with a callback that acts on the boss. [Source](../src/main/java/Utils/TimedAction.java#L7)

<details>
<summary>Fields (2)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`private final double time`](../src/main/java/Utils/TimedAction.java#L8) | — |
| [`private final Consumer<Boss> action`](../src/main/java/Utils/TimedAction.java#L9) | — |

</details>

<details>
<summary>Methods (3)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`public TimedAction(double time, Consumer<Boss> action)`](../src/main/java/Utils/TimedAction.java#L11) | — |
| [`public double getTime()`](../src/main/java/Utils/TimedAction.java#L16) | — |
| [`public void run(Boss boss)`](../src/main/java/Utils/TimedAction.java#L20) | Invokes the scheduled callback with the active boss. |

</details>

### Utility

Provides normalization, random sampling, easing, resource loading, and coordinate conversion. [Source](../src/main/java/Utils/Utility.java#L9)

<details>
<summary>Fields (1)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`private static final Random rand`](../src/main/java/Utils/Utility.java#L11) | — |

</details>

<details>
<summary>Methods (10)</summary>

| Declaration | Behavior or purpose |
| --- | --- |
| [`public static double Normalize(int x, int y)`](../src/main/java/Utils/Utility.java#L15) | Supplies the factor used to keep diagonal movement at the intended speed. |
| [`public static double Distance(double x, double y)`](../src/main/java/Utils/Utility.java#L21) | — |
| [`public static double RandomDouble(double x, double y)`](../src/main/java/Utils/Utility.java#L25) | — |
| [`public static int RandomInt(int x, int y)`](../src/main/java/Utils/Utility.java#L29) | Samples an integer from the inclusive lower and upper bounds. |
| [`public static Image loadSprite(String resourcePath)`](../src/main/java/Utils/Utility.java#L33) | — |
| [`public static double shiftCordX(double x)`](../src/main/java/Utils/Utility.java#L38) | Converts an arena-centered x coordinate into a Canvas x coordinate. |
| [`public static double shiftCordY(double y)`](../src/main/java/Utils/Utility.java#L42) | Converts an upward-positive arena y coordinate into a Canvas y coordinate. |
| [`public static double smoothStep(double t)`](../src/main/java/Utils/Utility.java#L46) | — |
| [`public static double easeOutCubic(double t)`](../src/main/java/Utils/Utility.java#L51) | — |
| [`public static Font loadFont(String resourcePath, int Size)`](../src/main/java/Utils/Utility.java#L56) | — |

</details>

## Package `Collectable`

### ICollectable

Declares an empty marker interface for collectible types. [Source](../src/main/java/Collectable/ICollectable.java#L3)

### PowerUp

Implements the collectible marker and currently contains no pickup behavior. [Source](../src/main/java/Collectable/PowerUp.java#L3)

# Project Documentation

[Automated tests and verification scope](TESTING.md)

[Game Overview](../README.md) · [Game Development Details](DEV.md) · [Project Setup](SETUP.md) · [Testing](TESTING.md)

The reference follows the Java package names and lists declarations from the source. Each type has **Fields** and **Methods** tables for its declared members, with a link to each source line. Java modifiers are written directly in the signatures. Constructors appear with methods, and enum values appear with fields. Inherited members are listed under the type that declares them.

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

## Package `main`

### Game

Owns the game loop, entity updates, collision checks, and rendering for each game state. [Source](../src/main/java/main/Game.java#L33)

#### `Game` Fields

| Field | Behavior or purpose |
| --- | --- |
| [`public static Game INSTANCE`](../src/main/java/main/Game.java#L35) | Shared instance used by other game components. |
| [`private static final double TARGET_UPS`](../src/main/java/main/Game.java#L38) | Configured target number of fixed simulation updates per second. |
| [`private static final double TARGET_RENDER_FPS`](../src/main/java/main/Game.java#L39) | Configured target number of draws per second. |
| [`private static final double FIXED_DT`](../src/main/java/main/Game.java#L40) | Seconds per simulation update. |
| [`private static final double RENDER_DT`](../src/main/java/main/Game.java#L41) | Minimum render interval in seconds. |
| [`private static final double MAX_FRAME_TIME`](../src/main/java/main/Game.java#L42) | Maximum real frame interval added to the game loop, 0.25 seconds. |
| [`private final Canvas canvas`](../src/main/java/main/Game.java#L44) | JavaFX surface on which the game draws. |
| [`private final GraphicsContext gc`](../src/main/java/main/Game.java#L45) | JavaFX drawing context associated with the Canvas. |
| [`private Player player`](../src/main/java/main/Game.java#L47) | Active Amy entity for the current run. |
| [`private BulletPool bossBulletPool`](../src/main/java/main/Game.java#L50) | Projectile pool reserved for boss attacks. |
| [`private BulletPool playerbulletPool`](../src/main/java/main/Game.java#L53) | Projectile pool reserved for Amy's shots. |
| [`private long previousNanoTime`](../src/main/java/main/Game.java#L57) | Timestamp from the preceding JavaFX animation callback. |
| [`private double accumulator`](../src/main/java/main/Game.java#L58) | Simulation time waiting to be processed in fixed steps. |
| [`private double renderAccumulator`](../src/main/java/main/Game.java#L59) | Time accumulated since the last scheduled Canvas render. |
| [`private long fpsTimerNano`](../src/main/java/main/Game.java#L61) | Timestamp used to reset the per-second update and render counters. |
| [`private int framesThisSecond`](../src/main/java/main/Game.java#L62) | Number of Canvas renders in the current one-second interval. |
| [`private int updatesThisSecond`](../src/main/java/main/Game.java#L63) | Number of simulation steps in the current one-second interval. |
| [`private Bloom bloom`](../src/main/java/main/Game.java#L65) | Bloom effect applied to the JavaFX Canvas. |
| [`private BackGround background`](../src/main/java/main/Game.java#L71) | Renderer for the scrolling combat background. |
| [`private Healthbar healthbar`](../src/main/java/main/Game.java#L72) | Renderer for Amy's and Constella's health indicators. |
| [`private Border border`](../src/main/java/main/Game.java#L73) | Renderer for the black side strips around the arena. |
| [`private UltimateBar ultimateBar`](../src/main/java/main/Game.java#L74) | Controller and renderer for Ultimate charge and effects. |
| [`private ScreenFade screenFade`](../src/main/java/main/Game.java#L75) | Renderer for the overlay used during state transitions. |
| [`private GameStatUI gameStatUI`](../src/main/java/main/Game.java#L76) | HUD renderer for score and elapsed gameplay time. |
| [`private MainMenu mainMenu`](../src/main/java/main/Game.java#L78) | Title state renderer. |
| [`private GameOverScreen gameOverScreen`](../src/main/java/main/Game.java#L79) | Renderer and sequence controller for a failed run. |
| [`private CharacterScroller characterScroller`](../src/main/java/main/Game.java#L80) | Updates and draws the shared Amy and Constella portrait overlay. |
| [`private Boss boss`](../src/main/java/main/Game.java#L83) | Active Constella entity for the current run. |
| [`Bloom bloom1`](../src/main/java/main/Game.java#L162) | Bloom effect prepared for gameplay rendering. |
| [`Glow glow1`](../src/main/java/main/Game.java#L163) | Glow used as the input for a secondary bloom effect. |

#### `Game` Methods

| Method | Behavior or purpose |
| --- | --- |
| [`public Game(Canvas canvas)`](../src/main/java/main/Game.java#L85) | Stores the Canvas and its drawing context, registers the game instance, and initializes combat and audio. |
| [`private void initClasses()`](../src/main/java/main/Game.java#L92) | Creates Amy and her projectile pool, then loads the audio resources. |
| [`public void handle(long now)`](../src/main/java/main/Game.java#L113) | Accumulates frame time, caps a long frame at 0.25 seconds, runs fixed simulation steps, and schedules drawing. |
| [`public void stop()`](../src/main/java/main/Game.java#L154) | Stops the animation timer and resets the previous-frame timestamp and simulation accumulator. |
| [`private void render()`](../src/main/java/main/Game.java#L166) | Selects the render path for MENU, PLAYING, WIN, or GAMEOVER and draws the fade last. |
| [`private void update(double dt)`](../src/main/java/main/Game.java#L195) | Advances the manager and routes updates according to the current game state. |
| [`private void renderUI(GraphicsContext gc)`](../src/main/java/main/Game.java#L231) | Draws the arena border, Ultimate effects, character portrait, health, score, timer, and controls. |
| [`private void RenderGame(GraphicsContext gc)`](../src/main/java/main/Game.java#L242) | Draws the arena and combatants in the camera's translated coordinate space. |
| [`private void UpdateGame(double dt)`](../src/main/java/main/Game.java#L274) | Updates the background, entities, projectiles, and particles, then checks projectile collisions. |
| [`private void updateUI(double dt)`](../src/main/java/main/Game.java#L291) | Advances the Ultimate gauge and portrait animation. |
| [`public void resetGame()`](../src/main/java/main/Game.java#L297) | Resets combatants, Ultimate, particles, score, time, and title and result screen state. |

### Main

Creates the stage, Canvas, game instance, and scene keyboard listener. [Source](../src/main/java/main/Main.java#L15)

#### `Main` Fields

| Field | Behavior or purpose |
| --- | --- |
| [`private KeyBoardInput keyBoardInput`](../src/main/java/main/Main.java#L17) | Scene keyboard listener used to track held keys. |
| [`private Game game`](../src/main/java/main/Main.java#L18) | Game loop created for the application window. |

#### `Main` Methods

| Method | Behavior or purpose |
| --- | --- |
| [`public void start(Stage primaryStage)`](../src/main/java/main/Main.java#L21) | Creates the fixed-size window, attaches keyboard input, and starts the game. |
| [`public static void main(String[] args)`](../src/main/java/main/Main.java#L55) | Calls the JavaFX application launcher. |

## Package `Managers`

### GameManager

Tracks the current and next game states, score, elapsed time, and fade transitions. [Source](../src/main/java/Managers/GameManager.java#L8)

#### `GameManager` Fields

| Field | Behavior or purpose |
| --- | --- |
| [`public static final GameManager instance`](../src/main/java/Managers/GameManager.java#L10) | Shared instance used by other game components. |
| [`private final ScreenShake screenShake`](../src/main/java/Managers/GameManager.java#L11) | Combat camera shake whose offsets are applied to the arena drawing. |
| [`private GameState gameState`](../src/main/java/Managers/GameManager.java#L13) | Game state currently controlling update and render routing. |
| [`private GameState nextState`](../src/main/java/Managers/GameManager.java#L14) | Destination waiting for the current screen transition. |
| [`public int Score`](../src/main/java/Managers/GameManager.java#L16) | Points accumulated from hits, phase bonuses, and the victory bonus. |
| [`private double timer`](../src/main/java/Managers/GameManager.java#L19) | Elapsed gameplay time in seconds, advanced while PLAYING. |
| [`private static final double TRANSITION_DURATION`](../src/main/java/Managers/GameManager.java#L21) | Time allotted to a fade transition, in seconds. |
| [`private double transitiontime`](../src/main/java/Managers/GameManager.java#L22) | Elapsed time in the currently pending screen transition. |
| [`private boolean Cantrasition`](../src/main/java/Managers/GameManager.java#L23) | Gate that allows result-screen input once the result sequence is ready. |
| [`private boolean startTransition`](../src/main/java/Managers/GameManager.java#L24) | Whether a pending game-state transition is in progress. |

#### `GameManager` Methods

| Method | Behavior or purpose |
| --- | --- |
| [`public GameManager()`](../src/main/java/Managers/GameManager.java#L26) | Starts in the menu with zero gameplay time and transitions enabled. |
| [`public void update(double dt)`](../src/main/java/Managers/GameManager.java#L33) | Processes keys and gameplay time, applies a pending state after the fade midpoint, and then clears a finished transition. |
| [`public void StateTransition(GameState state)`](../src/main/java/Managers/GameManager.java#L102) | Queues a faded transition when the state is different and no other transition is active. |
| [`public void StateChange(GameState state)`](../src/main/java/Managers/GameManager.java#L108) | Applies the state immediately and clears any pending fade. |
| [`public void GameReset()`](../src/main/java/Managers/GameManager.java#L115) | Resets elapsed time and score. |
| [`public static GameManager getInstance()`](../src/main/java/Managers/GameManager.java#L121) | Returns the shared GameManager instance used by the game. |
| [`public ScreenShake getScreenShake()`](../src/main/java/Managers/GameManager.java#L125) | Returns the combat camera shake whose offsets are applied to the arena drawing. |
| [`public double getGameTime()`](../src/main/java/Managers/GameManager.java#L129) | Returns the elapsed gameplay time in seconds, advanced while PLAYING. |
| [`public double getTransitiontime()`](../src/main/java/Managers/GameManager.java#L133) | Returns the elapsed time in the currently pending screen transition. |
| [`public void setGameState(GameState gameState)`](../src/main/java/Managers/GameManager.java#L137) | Changes the current game state directly by assigning gameState. |
| [`public GameState getGameState()`](../src/main/java/Managers/GameManager.java#L141) | Returns the game state currently controlling update and render routing. |
| [`public int getScore()`](../src/main/java/Managers/GameManager.java#L145) | Returns the points accumulated from hits, phase bonuses, and the victory bonus. |
| [`public void setCantrasition(boolean cantrasition)`](../src/main/java/Managers/GameManager.java#L149) | Sets whether the current result screen can accept a transition request. |
| [`public boolean isCantrasition()`](../src/main/java/Managers/GameManager.java#L154) | Reports whether the current result screen can accept a transition request. |

### GameState

Enumerates the title, gameplay, victory, and game over states. [Source](../src/main/java/Managers/GameState.java#L3)

#### `GameState` Fields

| Field | Behavior or purpose |
| --- | --- |
| [`public static final GameState MENU`](../src/main/java/Managers/GameState.java#L4) | Title screen state that waits for the start key. |
| [`public static final GameState PLAYING`](../src/main/java/Managers/GameState.java#L5) | Active gameplay state with simulation, HUD, and elapsed time. |
| [`public static final GameState GAMEOVER`](../src/main/java/Managers/GameState.java#L6) | Defeat state entered when Amy reaches zero HP. |
| [`public static final GameState WIN`](../src/main/java/Managers/GameState.java#L7) | Victory state entered when Constella is defeated. |

### SoundManager

Loads one-shot clips, controls bus volume, and plays looping music. [Source](../src/main/java/Managers/SoundManager.java#L13)

#### `SoundManager` Fields

| Field | Behavior or purpose |
| --- | --- |
| [`public static final SoundManager instance`](../src/main/java/Managers/SoundManager.java#L14) | Shared instance used by other game components. |
| [`private final Map<SoundId, AudioClip> clips`](../src/main/java/Managers/SoundManager.java#L16) | Loaded sound effect clips indexed by sound ID. |
| [`private final Map<SoundId, Long> lastPlayed`](../src/main/java/Managers/SoundManager.java#L17) | Most recent playback timestamp for each sound ID, used for cooldowns. |
| [`private final Map<SoundBus, Double> busVolumes`](../src/main/java/Managers/SoundManager.java#L18) | Volume multiplier stored for each playback category. |
| [`private MediaPlayer musicPlayer`](../src/main/java/Managers/SoundManager.java#L64) | JavaFX player for the current looping music track. |

#### `SoundManager` Methods

| Method | Behavior or purpose |
| --- | --- |
| [`private SoundManager()`](../src/main/java/Managers/SoundManager.java#L20) | Initializes every audio bus to full volume. |
| [`public void load()`](../src/main/java/Managers/SoundManager.java#L27) | Loads each configured clip from the classpath and reports a missing resource as an error. |
| [`public boolean play(SoundId id)`](../src/main/java/Managers/SoundManager.java#L40) | Plays the requested effect when its clip is loaded and its cooldown has passed. |
| [`public void setBusVolume(SoundBus bus, double volume)`](../src/main/java/Managers/SoundManager.java#L60) | Stores the bus multiplier clamped to the range from 0 to 1. |
| [`public void playMusic(String path)`](../src/main/java/Managers/SoundManager.java#L66) | Loads a music resource into a looping JavaFX MediaPlayer. |
| [`public void stopMusic()`](../src/main/java/Managers/SoundManager.java#L97) | Stops the current track. The player is disposed when replaced by playMusic. |

## Package `input`

### KeyBoardInput

Attaches JavaFX key filters and tracks which keys are held across ticks. [Source](../src/main/java/input/KeyBoardInput.java#L11)

#### `KeyBoardInput` Fields

| Field | Behavior or purpose |
| --- | --- |
| [`private static volatile KeyBoardInput instance`](../src/main/java/input/KeyBoardInput.java#L13) | Shared instance used by other game components. |
| [`private final Set<KeyCode> heldKeys`](../src/main/java/input/KeyBoardInput.java#L15) | Set of keys currently pressed. |

#### `KeyBoardInput` Methods

| Method | Behavior or purpose |
| --- | --- |
| [`public KeyBoardInput()`](../src/main/java/input/KeyBoardInput.java#L17) | Registers the instance that scene and game code use for held-key queries. |
| [`public static KeyBoardInput getInstance()`](../src/main/java/input/KeyBoardInput.java#L20) | Returns the shared KeyBoardInput instance used by the game. |
| [`public void attachTo(Scene scene)`](../src/main/java/input/KeyBoardInput.java#L24) | Registers pressed, released, and typed event filters on a JavaFX scene. |
| [`public boolean isHeld(KeyCode code)`](../src/main/java/input/KeyBoardInput.java#L30) | Checks if a non-null key is currently recorded as pressed. |
| [`public void clearHeldKeys()`](../src/main/java/input/KeyBoardInput.java#L34) | Clears the entire held-key set. |
| [`public void keyReleased(KeyEvent e)`](../src/main/java/input/KeyBoardInput.java#L38) | Removes the key from the set of held keys. |
| [`public void keyPressed(KeyEvent e)`](../src/main/java/input/KeyBoardInput.java#L42) | Adds the key to the set of held keys. |
| [`public void keyTyped(KeyEvent e)`](../src/main/java/input/KeyBoardInput.java#L46) | Implements the typed event hook without changing held-key state. |

## Package `Entities`

### Boss

Moves Constella, tracks health and phase, chooses attacks, and triggers the victory state. [Source](../src/main/java/Entities/Boss.java#L19)

#### `Boss` Fields

| Field | Behavior or purpose |
| --- | --- |
| [`private final BulletPool bossbulletPool`](../src/main/java/Entities/Boss.java#L21) | Projectile pool shared by Constella and all her attack states. |
| [`public static Boss instance`](../src/main/java/Entities/Boss.java#L23) | Shared instance used by other game components. |
| [`private final List<BossState> states`](../src/main/java/Entities/Boss.java#L25) | Ordered attack-state list used by the per-phase index ranges. |
| [`private static final double MIN_RANDOM_MOVE_DISTANCE`](../src/main/java/Entities/Boss.java#L27) | Minimum distance in pixels between Constella's current and randomly selected destination. |
| [`private boolean isAlive`](../src/main/java/Entities/Boss.java#L29) | Whether the boss can receive projectile hits. |
| [`private int hp`](../src/main/java/Entities/Boss.java#L30) | Constella's current health in hit points. |
| [`private int maxHp`](../src/main/java/Entities/Boss.java#L31) | Constella's maximum health used when computing phase thresholds. |
| [`private int prevstateIndex`](../src/main/java/Entities/Boss.java#L32) | Index of the most recent attack, excluded from the next selection. |
| [`private int prevprevstateIndex`](../src/main/java/Entities/Boss.java#L33) | Index of the second most recent attack, excluded from the next selection. |
| [`private BossState currentState`](../src/main/java/Entities/Boss.java#L34) | Boss attack or transition currently controlling Constella. |
| [`private final BossState phaseEnd`](../src/main/java/Entities/Boss.java#L35) | Transition state used on entry to Phase 2 and Phase 3. |
| [`private final double AmpetudeSwing`](../src/main/java/Entities/Boss.java#L37) | Amplitude factor used by the boss's idle vertical oscillation. |
| [`private final double AmpetudeSwingTime`](../src/main/java/Entities/Boss.java#L38) | Divisor used when applying the boss's idle oscillation. |
| [`private Image ringImage`](../src/main/java/Entities/Boss.java#L40) | Image for the ring drawn behind Constella. |
| [`private double ringRotation`](../src/main/java/Entities/Boss.java#L41) | Current draw angle for Constella's decorative ring. |
| [`private double rotateSpeed`](../src/main/java/Entities/Boss.java#L42) | Angular speed of Constella's decorative ring in degrees per second. |
| [`private Phase phase`](../src/main/java/Entities/Boss.java#L54) | Current stage of Constella's encounter. |
| [`private double startX`](../src/main/java/Entities/Boss.java#L56) | Horizontal coordinate captured at the start of movement. |
| [`private double startY`](../src/main/java/Entities/Boss.java#L56) | Vertical coordinate captured at the start of movement. |
| [`private double targetX`](../src/main/java/Entities/Boss.java#L57) | Destination x coordinate for the boss's current movement. |
| [`private double targetY`](../src/main/java/Entities/Boss.java#L57) | Destination y coordinate for the boss's current movement. |
| [`private double moveDuration`](../src/main/java/Entities/Boss.java#L58) | Time allotted to complete the boss's current movement. |
| [`private double moveElapsed`](../src/main/java/Entities/Boss.java#L58) | Seconds spent on the boss's current movement. |
| [`private boolean isMoving`](../src/main/java/Entities/Boss.java#L59) | Whether movement is underway or movement input is active. |
| [`private Interpolator moveEasing`](../src/main/java/Entities/Boss.java#L60) | JavaFX interpolator used to compute progress for the current move. |
| [`private final Image[] sprites`](../src/main/java/Entities/Boss.java#L62) | Sprite frames used to animate the character. |
| [`private int spriteIndex`](../src/main/java/Entities/Boss.java#L63) | Index of the active animation frame. |
| [`private int spriteCounter`](../src/main/java/Entities/Boss.java#L64) | Counts rendered frames until the next animation frame. |
| [`private int animationSpeed`](../src/main/java/Entities/Boss.java#L65) | Number of render calls between sprite frame changes. |
| [`private final BossState phaseEnter`](../src/main/java/Entities/Boss.java#L67) | Entrance state run when the boss is created or reset. |
| [`private final BossState phaseDeath`](../src/main/java/Entities/Boss.java#L68) | State entered when Constella reaches zero HP and the game enters WIN. |
| [`private final BossState phaseLast`](../src/main/java/Entities/Boss.java#L69) | State that runs the final scripted attack until the boss is defeated. |

#### `Boss` Methods

| Method | Behavior or purpose |
| --- | --- |
| [`public Boss(double x, double y, double hitboxPercentage, double visualSize, BulletPool bossbulletPool)`](../src/main/java/Entities/Boss.java#L73) | Initializes health, sprites, the projectile pool, and the attack states, then enters the entrance sequence. |
| [`public void render(GraphicsContext gc)`](../src/main/java/Entities/Boss.java#L118) | Draws the boss, decorative ring, animation frame, and current state's visuals. |
| [`private void renderRing(GraphicsContext gc)`](../src/main/java/Entities/Boss.java#L146) | Draws the ring around the boss at its current rotation. |
| [`public void update(double dt)`](../src/main/java/Entities/Boss.java#L157) | Advances movement and the current state, then applies each health threshold crossed in order. |
| [`private Phase nextPhaseAtCurrentHealth()`](../src/main/java/Entities/Boss.java#L180) | Returns the next phase when a health threshold is crossed. Phase 2, Phase 3, and Phase 4 require strictly less than 70%, 35%, and 5% HP respectively; defeat occurs at zero or less. |
| [`private void enterPhase(Phase nextPhase)`](../src/main/java/Entities/Boss.java#L191) | Awards the entry bonus, exits the current state, clears projectiles, and enters the next state. On defeat, awards the time bonus and triggers WIN with audio, shake, and flash feedback. |
| [`private void advanceState()`](../src/main/java/Entities/Boss.java#L217) | Chooses an attack from the active pool while excluding the two latest selections. The last phase keeps its dedicated state. |
| [`public void moveTo(double targetX, double targetY, double duration, Interpolator moveEasing)`](../src/main/java/Entities/Boss.java#L245) | Stores the target position, duration, and easing curve or moves immediately if duration is nonpositive. |
| [`public void moveToRandom(double duration)`](../src/main/java/Entities/Boss.java#L263) | Samples an in-arena destination at least 100 pixels away, falling back to the farthest corner after 16 unsuccessful samples. |
| [`private void updateMovement(double dt)`](../src/main/java/Entities/Boss.java#L284) | Uses the stored interpolator to advance the move and snaps to the destination at completion. |
| [`public void resetBoss()`](../src/main/java/Entities/Boss.java#L302) | Restores HP and starting position, clears bullets and recent attacks, and starts the entrance state. |
| [`public double getHpPercent()`](../src/main/java/Entities/Boss.java#L320) | Returns the fraction of boss HP remaining, or 1 if maximum HP is zero. |
| [`public void setHp(int hp)`](../src/main/java/Entities/Boss.java#L326) | Updates Constella's current health in hit points. |
| [`public int getHp()`](../src/main/java/Entities/Boss.java#L330) | Returns Constella's current health in hit points. |
| [`public BulletPool getbossbulletPool()`](../src/main/java/Entities/Boss.java#L334) | Returns the projectile pool reserved for boss attacks. |
| [`public boolean isAlive()`](../src/main/java/Entities/Boss.java#L338) | Reports whether the boss can receive projectile hits. |
| [`public void setAlive(boolean isAlive)`](../src/main/java/Entities/Boss.java#L342) | Controls whether collision checks can damage Constella. |

### Boss.Phase

[Source](../src/main/java/Entities/Boss.java#L44)

#### `Boss.Phase` Fields

| Field | Behavior or purpose |
| --- | --- |
| [`public static final Phase PHASE1`](../src/main/java/Entities/Boss.java#L45) | Initial attack pool. Entering it adds no score bonus. |
| [`public static final Phase PHASE2`](../src/main/java/Entities/Boss.java#L45) | Second attack pool, entered below 70% HP for 20,000 points. |
| [`public static final Phase PHASE3`](../src/main/java/Entities/Boss.java#L45) | Third attack pool, entered below 35% HP for 30,000 points. |
| [`public static final Phase PHASE4`](../src/main/java/Entities/Boss.java#L45) | Last attack, entered below 5% HP for 10,000 points. |
| [`public static final Phase DEATH`](../src/main/java/Entities/Boss.java#L45) | Terminal phase at zero or lower HP, with a 40,000-point entry bonus. |
| [`private final int entryBonus`](../src/main/java/Entities/Boss.java#L47) | Score bonus applied when the boss enters this phase. |

#### `Boss.Phase` Methods

| Method | Behavior or purpose |
| --- | --- |
| [`Phase(int entryBonus)`](../src/main/java/Entities/Boss.java#L49) | Stores the entry bonus associated with an enum value. |

### Entity

Defines shared coordinates, visual size, hitbox scale, bullet pool, and update and render contracts. [Source](../src/main/java/Entities/Entity.java#L6)

#### `Entity` Fields

| Field | Behavior or purpose |
| --- | --- |
| [`protected BulletPool bulletPool`](../src/main/java/Entities/Entity.java#L8) | Pool shared by this entity or spawner when it emits projectiles. |
| [`protected double x`](../src/main/java/Entities/Entity.java#L9) | Horizontal Canvas coordinate of the object's center. |
| [`protected double y`](../src/main/java/Entities/Entity.java#L10) | Vertical Canvas coordinate of the object's center. |
| [`protected double visualSize`](../src/main/java/Entities/Entity.java#L11) | Size used to draw the sprite and scale its collision geometry. |
| [`protected double hitboxPercentage`](../src/main/java/Entities/Entity.java#L12) | Ratio of the collision diameter to the displayed entity size. |
| [`protected boolean canHit`](../src/main/java/Entities/Entity.java#L13) | Whether contact with this entity is eligible for collision damage. |

#### `Entity` Methods

| Method | Behavior or purpose |
| --- | --- |
| [`public Entity(double x, double y, double visualSize, double hitboxPercentage, BulletPool bulletPool, boolean canHit)`](../src/main/java/Entities/Entity.java#L15) | Stores the initial coordinates, visual and collision sizes, projectile pool, and contact flag. |
| [`public abstract void update(double dt)`](../src/main/java/Entities/Entity.java#L24) | Declares the per-tick simulation hook implemented by concrete entities. |
| [`public abstract void render(GraphicsContext gc)`](../src/main/java/Entities/Entity.java#L26) | Declares the Canvas rendering hook implemented by concrete entities. |
| [`public double getx()`](../src/main/java/Entities/Entity.java#L28) | Returns the current x coordinate. |
| [`public void setX(double x)`](../src/main/java/Entities/Entity.java#L32) | Updates the current x coordinate. |
| [`public double gety()`](../src/main/java/Entities/Entity.java#L36) | Returns the current y coordinate. |
| [`public void setY(double y)`](../src/main/java/Entities/Entity.java#L40) | Updates the current y coordinate. |
| [`public boolean isCanHit()`](../src/main/java/Entities/Entity.java#L44) | Reports whether contact with this entity is eligible for collision damage. |
| [`public void setCanHit(boolean canHit)`](../src/main/java/Entities/Entity.java#L48) | Updates whether contact with this entity is eligible for collision damage. |
| [`public double getHitboxPercentage()`](../src/main/java/Entities/Entity.java#L52) | Returns the ratio of the collision diameter to the displayed entity size. |
| [`public void setHitboxPercentage(double hitboxPercentage)`](../src/main/java/Entities/Entity.java#L56) | Updates the ratio of the collision diameter to the displayed entity size. |
| [`public double getVisualSize()`](../src/main/java/Entities/Entity.java#L60) | Returns the size used to draw the sprite and scale its collision geometry. |
| [`public void setVisualSize(double visualSize)`](../src/main/java/Entities/Entity.java#L64) | Updates the size used to draw the sprite and scale its collision geometry. |

### Player

Moves Amy, fires shots, implements Focus mode, and tracks health and post-hit invulnerability. [Source](../src/main/java/Entities/Player.java#L28)

#### `Player` Fields

| Field | Behavior or purpose |
| --- | --- |
| [`public static Player Instance`](../src/main/java/Entities/Player.java#L31) | Shared instance used by other game components. |
| [`private double normalSpeed`](../src/main/java/Entities/Player.java#L33) | Amy's movement speed outside Focus mode, in pixels per second. |
| [`private double focusSpeed`](../src/main/java/Entities/Player.java#L34) | Amy's movement speed in Focus mode, in pixels per second. |
| [`private double hitboxPercentage`](../src/main/java/Entities/Player.java#L35) | Ratio of the collision diameter to the displayed entity size. |
| [`private int xDir`](../src/main/java/Entities/Player.java#L38) | Signed horizontal movement direction computed from the held keys. |
| [`private int yDir`](../src/main/java/Entities/Player.java#L39) | Signed vertical movement direction computed from the held keys. |
| [`private boolean isMoving`](../src/main/java/Entities/Player.java#L40) | Whether movement is underway or movement input is active. |
| [`private boolean left`](../src/main/java/Entities/Player.java#L41) | Whether leftward movement input is held. |
| [`private boolean right`](../src/main/java/Entities/Player.java#L41) | Whether rightward movement input is held. |
| [`private boolean up`](../src/main/java/Entities/Player.java#L41) | Whether upward movement input is held. |
| [`private boolean down`](../src/main/java/Entities/Player.java#L41) | Whether downward movement input is held. |
| [`private boolean shotting`](../src/main/java/Entities/Player.java#L42) | Whether Amy's fire key is currently held. |
| [`private boolean focus`](../src/main/java/Entities/Player.java#L43) | Whether Amy is currently moving in Focus mode. |
| [`private final double INVINCIBLE_TIME`](../src/main/java/Entities/Player.java#L45) | Duration of Amy's post-hit invulnerability outside Ultimate. |
| [`private final double ULTINVINCIBLE_TIME`](../src/main/java/Entities/Player.java#L46) | Duration of Amy's post-hit invulnerability during Ultimate. |
| [`private double invincibleElapse`](../src/main/java/Entities/Player.java#L47) | Seconds remaining before Amy can take damage again. |
| [`private int maxHitPoint`](../src/main/java/Entities/Player.java#L49) | Amy's maximum health for the current run. |
| [`private int hitpoint`](../src/main/java/Entities/Player.java#L50) | Amy's current health in hit points. |
| [`private final Image[] sprites`](../src/main/java/Entities/Player.java#L53) | Sprite frames used to animate the character. |
| [`private int spriteIndex`](../src/main/java/Entities/Player.java#L54) | Index of the active animation frame. |
| [`private int spriteCounter`](../src/main/java/Entities/Player.java#L55) | Counts rendered frames until the next animation frame. |
| [`private int animationSpeed`](../src/main/java/Entities/Player.java#L56) | Number of render calls between sprite frame changes. |
| [`private final Image HitboxSprite`](../src/main/java/Entities/Player.java#L58) | Marker for the center of Amy's collision area during Focus mode. |
| [`private DropShadow dropShadow`](../src/main/java/Entities/Player.java#L62) | Shadow effect used when rendering Amy's sprite. |
| [`private BaseSpawner playerbulletspawner1`](../src/main/java/Entities/Player.java#L65) | Amy's emitter, which follows her position and fires when Z is held. |

#### `Player` Methods

| Method | Behavior or purpose |
| --- | --- |
| [`public Player(double x, double y, double size, double hitboxPercentage, BulletPool playerbulletpool)`](../src/main/java/Entities/Player.java#L68) | Loads Amy's frames and hitbox marker, initializes health and controls, and sets up her projectile emitter. |
| [`public void update(double dt)`](../src/main/java/Entities/Player.java#L113) | Processes player logic, movement, and shooting, then moves the emitter to Amy's position. |
| [`public void render(GraphicsContext gc)`](../src/main/java/Entities/Player.java#L124) | Draws Amy's animation, shows damage flicker, and draws the hitbox marker while Focus is held. |
| [`private void logicUpdate(double dt)`](../src/main/java/Entities/Player.java#L180) | Reads Focus, advances invulnerability, and enters GAMEOVER when HP is zero or lower. |
| [`private void updatePos(double dt)`](../src/main/java/Entities/Player.java#L192) | Reads direction keys, chooses normal or Focus speed, normalizes diagonal motion, and clamps the new position in the same tick. |
| [`private void shoot(double dt)`](../src/main/java/Entities/Player.java#L211) | Updates the player spawner and toggles its activity based on Z. |
| [`public void resetInvincibleElapse()`](../src/main/java/Entities/Player.java#L223) | Starts one second of invulnerability after a hit, or two seconds during Ultimate. |
| [`public void resetPlayer()`](../src/main/java/Entities/Player.java#L228) | Restores HP and starting coordinates and clears the player projectile pool. |
| [`public void setDirectionX(int xDir)`](../src/main/java/Entities/Player.java#L246) | Updates the horizontal direction and sets the moving flag according to it. |
| [`public int getDirectionX()`](../src/main/java/Entities/Player.java#L251) | Returns the signed horizontal movement direction computed from the held keys. |
| [`public void setDirectionY(int yDir)`](../src/main/java/Entities/Player.java#L255) | Updates the vertical direction and sets the moving flag according to it. |
| [`public int getDirectionY()`](../src/main/java/Entities/Player.java#L260) | Returns the signed vertical movement direction computed from the held keys. |
| [`public boolean getIsMoving()`](../src/main/java/Entities/Player.java#L264) | Returns whether movement is underway or movement input is active. |
| [`public boolean isDown()`](../src/main/java/Entities/Player.java#L268) | Reports whether downward movement input is held. |
| [`public boolean isLeft()`](../src/main/java/Entities/Player.java#L272) | Reports whether leftward movement input is held. |
| [`public boolean isRight()`](../src/main/java/Entities/Player.java#L276) | Reports whether rightward movement input is held. |
| [`public boolean isUp()`](../src/main/java/Entities/Player.java#L280) | Reports whether upward movement input is held. |
| [`public void setDown(boolean down)`](../src/main/java/Entities/Player.java#L284) | Updates whether downward movement input is held. |
| [`public void setLeft(boolean left)`](../src/main/java/Entities/Player.java#L288) | Updates whether leftward movement input is held. |
| [`public void setRight(boolean right)`](../src/main/java/Entities/Player.java#L292) | Updates whether rightward movement input is held. |
| [`public void set_Up(boolean up)`](../src/main/java/Entities/Player.java#L296) | Sets the stored upward-input flag. |
| [`public static Player getInstance()`](../src/main/java/Entities/Player.java#L300) | Returns the shared Player instance used by the game. |
| [`public void setHitpoint(int hitpoint)`](../src/main/java/Entities/Player.java#L304) | Updates Amy's current health in hit points. |
| [`public int getHitpoint()`](../src/main/java/Entities/Player.java#L308) | Returns Amy's current health in hit points. |
| [`public double getHitpointPercent()`](../src/main/java/Entities/Player.java#L312) | Returns Amy's HP divided by her maximum HP. |
| [`public double getInvincibleElapse()`](../src/main/java/Entities/Player.java#L316) | Returns the seconds remaining before Amy can take damage again. |

## Package `BossStates`

### BossState

Defines the lifecycle used by attack and transition states. [Source](../src/main/java/BossStates/BossState.java#L6)

#### `BossState` Methods

| Method | Behavior or purpose |
| --- | --- |
| [`void enter(Boss boss)`](../src/main/java/BossStates/BossState.java#L7) | Called when this state becomes active. |
| [`boolean update(Boss boss, double dt)`](../src/main/java/BossStates/BossState.java#L8) | Advances the state and returns true when it should end. |
| [`void exit(Boss boss)`](../src/main/java/BossStates/BossState.java#L9) | Called when this state leaves control of the boss. |
| [`void render(GraphicsContext gc)`](../src/main/java/BossStates/BossState.java#L10) | Draws any visuals owned by this state. |
| [`default boolean lowHpOnly()`](../src/main/java/BossStates/BossState.java#L12) | Returns false by default and can be overridden by a state. |

### PHASEDEATH

Defines the defeat state entered by the boss when the final phase ends. [Source](../src/main/java/BossStates/PHASEDEATH.java#L16)

#### `PHASEDEATH` Fields

| Field | Behavior or purpose |
| --- | --- |
| [`private final double DURATION`](../src/main/java/BossStates/PHASEDEATH.java#L17) | Time limit tested by this state’s update method, 999 seconds. |
| [`private final List<BulletSpawner> spawners`](../src/main/java/BossStates/PHASEDEATH.java#L19) | Emitter collection held by this state. |
| [`private final List<TimedAction> actions`](../src/main/java/BossStates/PHASEDEATH.java#L20) | Ordered callbacks for movement, emitter control, and other events in this state. |
| [`private double elapsed`](../src/main/java/BossStates/PHASEDEATH.java#L22) | Time since this state began, in seconds. |
| [`private int nextAction`](../src/main/java/BossStates/PHASEDEATH.java#L23) | Index of the next entry in the state's timed action list. |

#### `PHASEDEATH` Methods

| Method | Behavior or purpose |
| --- | --- |
| [`public PHASEDEATH(BulletPool pool)`](../src/main/java/BossStates/PHASEDEATH.java#L25) | Stores the supplied boss projectile pool and prepares this state’s scripted actions and any emitters it uses. |
| [`public void enter(Boss boss)`](../src/main/java/BossStates/PHASEDEATH.java#L37) | Resets elapsed time and the timed action index, and stops any existing emission. |
| [`public boolean update(Boss boss, double dt)`](../src/main/java/BossStates/PHASEDEATH.java#L46) | Runs due timed actions, updates this state’s emitters, and reports completion at 999 seconds. |
| [`public void exit(Boss boss)`](../src/main/java/BossStates/PHASEDEATH.java#L61) | Stops new volleys from every emitter in this state. |
| [`public void render(GraphicsContext gc)`](../src/main/java/BossStates/PHASEDEATH.java#L67) | Runs the drawing hook for the state on the game Canvas. |

### PHASEEND

Plays the phase change sequence between attack pools. [Source](../src/main/java/BossStates/PHASEEND.java#L16)

#### `PHASEEND` Fields

| Field | Behavior or purpose |
| --- | --- |
| [`private final double DURATION`](../src/main/java/BossStates/PHASEEND.java#L17) | Time limit tested by this state’s update method, 3 seconds. |
| [`private final List<BulletSpawner> spawners`](../src/main/java/BossStates/PHASEEND.java#L19) | Emitter collection held by this state. |
| [`private final List<TimedAction> actions`](../src/main/java/BossStates/PHASEEND.java#L20) | Ordered callbacks for movement, emitter control, and other events in this state. |
| [`private double elapsed`](../src/main/java/BossStates/PHASEEND.java#L22) | Time since this state began, in seconds. |
| [`private int nextAction`](../src/main/java/BossStates/PHASEEND.java#L23) | Index of the next entry in the state's timed action list. |

#### `PHASEEND` Methods

| Method | Behavior or purpose |
| --- | --- |
| [`public PHASEEND(BulletPool pool)`](../src/main/java/BossStates/PHASEEND.java#L25) | Stores the supplied boss projectile pool and prepares this state’s scripted actions and any emitters it uses. |
| [`public void enter(Boss boss)`](../src/main/java/BossStates/PHASEEND.java#L37) | Resets elapsed time and the timed action index, and stops any existing emission. |
| [`public boolean update(Boss boss, double dt)`](../src/main/java/BossStates/PHASEEND.java#L46) | Runs due timed actions, updates this state’s emitters, and reports completion at 3 seconds. |
| [`public void exit(Boss boss)`](../src/main/java/BossStates/PHASEEND.java#L61) | Stops new volleys from every emitter in this state. |
| [`public void render(GraphicsContext gc)`](../src/main/java/BossStates/PHASEEND.java#L67) | Runs the drawing hook for the state on the game Canvas. |

### PHASEENTER

Moves Constella into the arena, starts the boss theme, and enables damage to the boss. [Source](../src/main/java/BossStates/PHASEENTER.java#L14)

#### `PHASEENTER` Fields

| Field | Behavior or purpose |
| --- | --- |
| [`private final double DURATION`](../src/main/java/BossStates/PHASEENTER.java#L15) | Time limit tested by this state’s update method, 7.5 seconds. |
| [`private final List<BulletSpawner> spawners`](../src/main/java/BossStates/PHASEENTER.java#L17) | Emitter collection held by this state. |
| [`private final List<TimedAction> actions`](../src/main/java/BossStates/PHASEENTER.java#L18) | Ordered callbacks for movement, emitter control, and other events in this state. |
| [`private double elapsed`](../src/main/java/BossStates/PHASEENTER.java#L20) | Time since this state began, in seconds. |
| [`private int nextAction`](../src/main/java/BossStates/PHASEENTER.java#L21) | Index of the next entry in the state's timed action list. |

#### `PHASEENTER` Methods

| Method | Behavior or purpose |
| --- | --- |
| [`public PHASEENTER(BulletPool pool)`](../src/main/java/BossStates/PHASEENTER.java#L23) | Stores the supplied boss projectile pool and prepares this state’s scripted actions and any emitters it uses. |
| [`public void enter(Boss boss)`](../src/main/java/BossStates/PHASEENTER.java#L35) | Resets elapsed time and the timed action index, and stops any existing emission. |
| [`public boolean update(Boss boss, double dt)`](../src/main/java/BossStates/PHASEENTER.java#L44) | Runs due timed actions, updates this state’s emitters, and reports completion at 7.5 seconds. |
| [`public void exit(Boss boss)`](../src/main/java/BossStates/PHASEENTER.java#L59) | Stops new volleys from every emitter in this state. |
| [`public void render(GraphicsContext gc)`](../src/main/java/BossStates/PHASEENTER.java#L65) | Runs the drawing hook for the state on the game Canvas. |

### PHASELAST

Runs Constella's final attack below 5% HP. It clears the arena, cues Constella's portrait, and starts three groups of emitters in sequence. [Source](../src/main/java/BossStates/PHASELAST.java#L22)

#### `PHASELAST` Fields

| Field | Behavior or purpose |
| --- | --- |
| [`private final double DURATION`](../src/main/java/BossStates/PHASELAST.java#L24) | Declared duration that the update loop does not read. The attack stays active until the boss is defeated. |
| [`private BaseSpawner bulletspawner1`](../src/main/java/BossStates/PHASELAST.java#L27) | Boss-area emitter that begins firing at one second. |
| [`private BaseSpawner StarSpawner1`](../src/main/java/BossStates/PHASELAST.java#L29) | Stationary star emitter 1 in the first firing group, which starts at 2 seconds. |
| [`private BaseSpawner StarSpawner2`](../src/main/java/BossStates/PHASELAST.java#L30) | Stationary star emitter 2 in the first firing group, which starts at 2 seconds. |
| [`private BaseSpawner StarSpawner3`](../src/main/java/BossStates/PHASELAST.java#L31) | Stationary star emitter 3 in the first firing group, which starts at 2 seconds. |
| [`private BaseSpawner StarSpawner4`](../src/main/java/BossStates/PHASELAST.java#L32) | Stationary star emitter 4 in the first firing group, which starts at 2 seconds. |
| [`private BaseSpawner StarSpawner5`](../src/main/java/BossStates/PHASELAST.java#L33) | Stationary star emitter 5 in the first firing group, which starts at 2 seconds. |
| [`private BaseSpawner StarSpawner6`](../src/main/java/BossStates/PHASELAST.java#L34) | Stationary star emitter 6 in the second firing group, which starts at 7 seconds. |
| [`private BaseSpawner StarSpawner7`](../src/main/java/BossStates/PHASELAST.java#L35) | Stationary star emitter 7 in the second firing group, which starts at 7 seconds. |
| [`private BaseSpawner StarSpawner8`](../src/main/java/BossStates/PHASELAST.java#L36) | Stationary star emitter 8 in the second firing group, which starts at 7 seconds. |
| [`private BaseSpawner StarSpawner9`](../src/main/java/BossStates/PHASELAST.java#L37) | Stationary star emitter 9 in the second firing group, which starts at 7 seconds. |
| [`private BaseSpawner StarSpawner10`](../src/main/java/BossStates/PHASELAST.java#L38) | Stationary star emitter 10 in the second firing group, which starts at 7 seconds. |
| [`private final List<BaseSpawner> spawners`](../src/main/java/BossStates/PHASELAST.java#L40) | Emitter objects updated and drawn by the state. |
| [`private final List<TimedAction> actions`](../src/main/java/BossStates/PHASELAST.java#L41) | Ordered callbacks for boss movement and emitter activation. |
| [`private double elapsed`](../src/main/java/BossStates/PHASELAST.java#L43) | Time since state entry, in seconds. |
| [`private int nextAction`](../src/main/java/BossStates/PHASELAST.java#L44) | Index of the next pending callback. |

#### `PHASELAST` Methods

| Method | Behavior or purpose |
| --- | --- |
| [`public PHASELAST(BulletPool pool)`](../src/main/java/BossStates/PHASELAST.java#L46) | Builds the emitters from the supplied projectile pool and defines their activation timeline. |
| [`public void enter(Boss boss)`](../src/main/java/BossStates/PHASELAST.java#L94) | Resets the attack timer and action index and stops existing emission. |
| [`public boolean update(Boss boss, double dt)`](../src/main/java/BossStates/PHASELAST.java#L104) | Runs due actions and updates the emitters. Returns false on every tick so the end of the phase is decided by boss health. |
| [`public void exit(Boss boss)`](../src/main/java/BossStates/PHASELAST.java#L122) | Stops the state's emitters when control leaves this attack. |
| [`public void render(GraphicsContext gc)`](../src/main/java/BossStates/PHASELAST.java#L129) | Draws the emitter objects for this state. |
| [`private void initSpawner(BulletPool pool)`](../src/main/java/BossStates/PHASELAST.java#L136) | Builds the state’s emitters with their projectile types, spread, and timing. |

### Phase1State1

Fires three ring patterns in sequence while repositioning the boss. [Source](../src/main/java/BossStates/Phase1State1.java#L15)

#### `Phase1State1` Fields

| Field | Behavior or purpose |
| --- | --- |
| [`private final double DURATION`](../src/main/java/BossStates/Phase1State1.java#L17) | Time limit tested by this state’s update method, 10 seconds. |
| [`private BaseSpawner ringspawner1`](../src/main/java/BossStates/Phase1State1.java#L20) | State-local emitter 1 for the radial volley pattern, controlled by the attack timeline. |
| [`private BaseSpawner ringspawner2`](../src/main/java/BossStates/Phase1State1.java#L21) | State-local emitter 2 for the radial volley pattern, controlled by the attack timeline. |
| [`private BaseSpawner ringspawner3`](../src/main/java/BossStates/Phase1State1.java#L22) | State-local emitter 3 for the radial volley pattern, controlled by the attack timeline. |
| [`private final List<BaseSpawner> spawners`](../src/main/java/BossStates/Phase1State1.java#L24) | Emitter collection held by this state. |
| [`private final List<TimedAction> actions`](../src/main/java/BossStates/Phase1State1.java#L25) | Ordered callbacks for movement, emitter control, and other events in this state. |
| [`private double elapsed`](../src/main/java/BossStates/Phase1State1.java#L27) | Time since this state began, in seconds. |
| [`private int nextAction`](../src/main/java/BossStates/Phase1State1.java#L28) | Index of the next entry in the state's timed action list. |

#### `Phase1State1` Methods

| Method | Behavior or purpose |
| --- | --- |
| [`public Phase1State1(BulletPool pool)`](../src/main/java/BossStates/Phase1State1.java#L30) | Stores the supplied boss projectile pool and prepares this state’s scripted actions and any emitters it uses. |
| [`public void enter(Boss boss)`](../src/main/java/BossStates/Phase1State1.java#L64) | Starts the state and initializes its timing and emitters. |
| [`public void render(GraphicsContext gc)`](../src/main/java/BossStates/Phase1State1.java#L74) | Draws the emitter objects managed by this state. |
| [`public boolean update(Boss boss, double dt)`](../src/main/java/BossStates/Phase1State1.java#L80) | Advances the current state and reports whether it is finished. |
| [`public void exit(Boss boss)`](../src/main/java/BossStates/Phase1State1.java#L106) | Runs cleanup when this state ends. |
| [`private void initSpawner(BulletPool pool)`](../src/main/java/BossStates/Phase1State1.java#L113) | Builds the emitters from this attack’s projectile, volley shape, and timing settings. |

### Phase1State2

Combines 20-way ring patterns with timed boss movement and a later ring volley. [Source](../src/main/java/BossStates/Phase1State2.java#L15)

#### `Phase1State2` Fields

| Field | Behavior or purpose |
| --- | --- |
| [`private final double DURATION`](../src/main/java/BossStates/Phase1State2.java#L17) | Time limit tested by this state’s update method, 10 seconds. |
| [`private BaseSpawner ringspawner1`](../src/main/java/BossStates/Phase1State2.java#L20) | State-local emitter 1 for the radial volley pattern, controlled by the attack timeline. |
| [`private BaseSpawner ringspawner2`](../src/main/java/BossStates/Phase1State2.java#L21) | State-local emitter 2 for the radial volley pattern, controlled by the attack timeline. |
| [`private BaseSpawner ringspawner3`](../src/main/java/BossStates/Phase1State2.java#L22) | State-local emitter 3 for the radial volley pattern, controlled by the attack timeline. |
| [`private final List<BaseSpawner> spawners`](../src/main/java/BossStates/Phase1State2.java#L24) | Emitter collection held by this state. |
| [`private final List<TimedAction> actions`](../src/main/java/BossStates/Phase1State2.java#L25) | Ordered callbacks for movement, emitter control, and other events in this state. |
| [`private double elapsed`](../src/main/java/BossStates/Phase1State2.java#L27) | Time since this state began, in seconds. |
| [`private int nextAction`](../src/main/java/BossStates/Phase1State2.java#L28) | Index of the next entry in the state's timed action list. |

#### `Phase1State2` Methods

| Method | Behavior or purpose |
| --- | --- |
| [`public Phase1State2(BulletPool pool)`](../src/main/java/BossStates/Phase1State2.java#L30) | Stores the supplied boss projectile pool and prepares this state’s scripted actions and any emitters it uses. |
| [`public void enter(Boss boss)`](../src/main/java/BossStates/Phase1State2.java#L58) | Starts the state and initializes its timing and emitters. |
| [`public void render(GraphicsContext gc)`](../src/main/java/BossStates/Phase1State2.java#L68) | Draws the emitter objects managed by this state. |
| [`public boolean update(Boss boss, double dt)`](../src/main/java/BossStates/Phase1State2.java#L74) | Advances the current state and reports whether it is finished. |
| [`public void exit(Boss boss)`](../src/main/java/BossStates/Phase1State2.java#L101) | Runs cleanup when this state ends. |
| [`private void initSpawner(BulletPool pool)`](../src/main/java/BossStates/Phase1State2.java#L108) | Builds the emitters from this attack’s projectile, volley shape, and timing settings. |

### Phase1State3

Combines two boss-centered ring emitters with fans from the sides. [Source](../src/main/java/BossStates/Phase1State3.java#L15)

#### `Phase1State3` Fields

| Field | Behavior or purpose |
| --- | --- |
| [`private final double DURATION`](../src/main/java/BossStates/Phase1State3.java#L17) | Time limit tested by this state’s update method, 15 seconds. |
| [`private BaseSpawner ringspawner1`](../src/main/java/BossStates/Phase1State3.java#L20) | State-local emitter 1 for the radial volley pattern, controlled by the attack timeline. |
| [`private BaseSpawner ringspawner2`](../src/main/java/BossStates/Phase1State3.java#L21) | State-local emitter 2 for the radial volley pattern, controlled by the attack timeline. |
| [`private BaseSpawner fanspawner1`](../src/main/java/BossStates/Phase1State3.java#L22) | State-local emitter 1 for the fan volley pattern, controlled by the attack timeline. |
| [`private BaseSpawner fanspawner2`](../src/main/java/BossStates/Phase1State3.java#L23) | State-local emitter 2 for the fan volley pattern, controlled by the attack timeline. |
| [`private final List<BaseSpawner> spawners`](../src/main/java/BossStates/Phase1State3.java#L25) | Emitter collection held by this state. |
| [`private final List<TimedAction> actions`](../src/main/java/BossStates/Phase1State3.java#L26) | Ordered callbacks for movement, emitter control, and other events in this state. |
| [`private double elapsed`](../src/main/java/BossStates/Phase1State3.java#L28) | Time since this state began, in seconds. |
| [`private int nextAction`](../src/main/java/BossStates/Phase1State3.java#L29) | Index of the next entry in the state's timed action list. |

#### `Phase1State3` Methods

| Method | Behavior or purpose |
| --- | --- |
| [`public Phase1State3(BulletPool pool)`](../src/main/java/BossStates/Phase1State3.java#L31) | Stores the supplied boss projectile pool and prepares this state’s scripted actions and any emitters it uses. |
| [`public void enter(Boss boss)`](../src/main/java/BossStates/Phase1State3.java#L60) | Starts the state and initializes its timing and emitters. |
| [`public boolean update(Boss boss, double dt)`](../src/main/java/BossStates/Phase1State3.java#L70) | Advances the current state and reports whether it is finished. |
| [`public void exit(Boss boss)`](../src/main/java/BossStates/Phase1State3.java#L94) | Runs cleanup when this state ends. |
| [`public void render(GraphicsContext gc)`](../src/main/java/BossStates/Phase1State3.java#L101) | Runs the drawing hook for the state on the game Canvas. |
| [`private void initSpawner(BulletPool pool)`](../src/main/java/BossStates/Phase1State3.java#L106) | Builds the emitters from this attack’s projectile, volley shape, and timing settings. |

### Phase1State4

Moves the boss between random positions while emitting a ring and a three-shot spread. [Source](../src/main/java/BossStates/Phase1State4.java#L15)

#### `Phase1State4` Fields

| Field | Behavior or purpose |
| --- | --- |
| [`private final double DURATION`](../src/main/java/BossStates/Phase1State4.java#L17) | Time limit tested by this state’s update method, 15 seconds. |
| [`private BaseSpawner ringspawner1`](../src/main/java/BossStates/Phase1State4.java#L20) | State-local emitter 1 for the radial volley pattern, controlled by the attack timeline. |
| [`private BaseSpawner bulletspawner1`](../src/main/java/BossStates/Phase1State4.java#L21) | State-local emitter 1 for the additional shot pattern, controlled by the attack timeline. |
| [`private final List<BaseSpawner> spawners`](../src/main/java/BossStates/Phase1State4.java#L23) | Emitter collection held by this state. |
| [`private final List<TimedAction> actions`](../src/main/java/BossStates/Phase1State4.java#L24) | Ordered callbacks for movement, emitter control, and other events in this state. |
| [`private double elapsed`](../src/main/java/BossStates/Phase1State4.java#L26) | Time since this state began, in seconds. |
| [`private int nextAction`](../src/main/java/BossStates/Phase1State4.java#L27) | Index of the next entry in the state's timed action list. |

#### `Phase1State4` Methods

| Method | Behavior or purpose |
| --- | --- |
| [`public Phase1State4(BulletPool pool)`](../src/main/java/BossStates/Phase1State4.java#L29) | Stores the supplied boss projectile pool and prepares this state’s scripted actions and any emitters it uses. |
| [`public void enter(Boss boss)`](../src/main/java/BossStates/Phase1State4.java#L51) | Starts the state and initializes its timing and emitters. |
| [`public boolean update(Boss boss, double dt)`](../src/main/java/BossStates/Phase1State4.java#L61) | Advances the current state and reports whether it is finished. |
| [`public void exit(Boss boss)`](../src/main/java/BossStates/Phase1State4.java#L87) | Runs cleanup when this state ends. |
| [`public void render(GraphicsContext gc)`](../src/main/java/BossStates/Phase1State4.java#L94) | Runs the drawing hook for the state on the game Canvas. |
| [`private void initSpawner(BulletPool pool)`](../src/main/java/BossStates/Phase1State4.java#L99) | Builds the emitters from this attack’s projectile, volley shape, and timing settings. |

### Phase1State5

Uses two fixed randomized emitters and a separate emitter attached to the boss. [Source](../src/main/java/BossStates/Phase1State5.java#L14)

#### `Phase1State5` Fields

| Field | Behavior or purpose |
| --- | --- |
| [`private final double DURATION`](../src/main/java/BossStates/Phase1State5.java#L16) | Time limit tested by this state’s update method, 15 seconds. |
| [`private BaseSpawner randomspawner1`](../src/main/java/BossStates/Phase1State5.java#L19) | State-local emitter 1 for the randomized volley pattern, controlled by the attack timeline. |
| [`private BaseSpawner randomspawner2`](../src/main/java/BossStates/Phase1State5.java#L20) | State-local emitter 2 for the randomized volley pattern, controlled by the attack timeline. |
| [`private BaseSpawner bulletspawner1`](../src/main/java/BossStates/Phase1State5.java#L21) | State-local emitter 1 for the additional shot pattern, controlled by the attack timeline. |
| [`private final List<BaseSpawner> spawners`](../src/main/java/BossStates/Phase1State5.java#L23) | Emitter collection held by this state. |
| [`private final List<TimedAction> actions`](../src/main/java/BossStates/Phase1State5.java#L24) | Ordered callbacks for movement, emitter control, and other events in this state. |
| [`private double elapsed`](../src/main/java/BossStates/Phase1State5.java#L26) | Time since this state began, in seconds. |
| [`private int nextAction`](../src/main/java/BossStates/Phase1State5.java#L27) | Index of the next entry in the state's timed action list. |

#### `Phase1State5` Methods

| Method | Behavior or purpose |
| --- | --- |
| [`public Phase1State5(BulletPool pool)`](../src/main/java/BossStates/Phase1State5.java#L29) | Stores the supplied boss projectile pool and prepares this state’s scripted actions and any emitters it uses. |
| [`public void enter(Boss boss)`](../src/main/java/BossStates/Phase1State5.java#L55) | Starts the state and initializes its timing and emitters. |
| [`public boolean update(Boss boss, double dt)`](../src/main/java/BossStates/Phase1State5.java#L65) | Advances the current state and reports whether it is finished. |
| [`public void exit(Boss boss)`](../src/main/java/BossStates/Phase1State5.java#L91) | Runs cleanup when this state ends. |
| [`public void render(GraphicsContext gc)`](../src/main/java/BossStates/Phase1State5.java#L98) | Runs the drawing hook for the state on the game Canvas. |
| [`public void DisableAllSpawner()`](../src/main/java/BossStates/Phase1State5.java#L103) | Stops new volleys from every emitter in this state. |
| [`private void initSpawner(BulletPool pool)`](../src/main/java/BossStates/Phase1State5.java#L109) | Builds the emitters from this attack’s projectile, volley shape, and timing settings. |

### Phase1State6

Moves the boss and starts a single 15-way ring emitter. [Source](../src/main/java/BossStates/Phase1State6.java#L15)

#### `Phase1State6` Fields

| Field | Behavior or purpose |
| --- | --- |
| [`private final double DURATION`](../src/main/java/BossStates/Phase1State6.java#L17) | Time limit tested by this state’s update method, 1.5 seconds. |
| [`private BaseSpawner ringspawner3`](../src/main/java/BossStates/Phase1State6.java#L20) | State-local emitter 3 for the radial volley pattern, controlled by the attack timeline. |
| [`private final List<BaseSpawner> spawners`](../src/main/java/BossStates/Phase1State6.java#L22) | Emitter collection held by this state. |
| [`private final List<TimedAction> actions`](../src/main/java/BossStates/Phase1State6.java#L23) | Ordered callbacks for movement, emitter control, and other events in this state. |
| [`private double elapsed`](../src/main/java/BossStates/Phase1State6.java#L25) | Time since this state began, in seconds. |
| [`private int nextAction`](../src/main/java/BossStates/Phase1State6.java#L26) | Index of the next entry in the state's timed action list. |

#### `Phase1State6` Methods

| Method | Behavior or purpose |
| --- | --- |
| [`public Phase1State6(BulletPool pool)`](../src/main/java/BossStates/Phase1State6.java#L28) | Stores the supplied boss projectile pool and prepares this state’s scripted actions and any emitters it uses. |
| [`public void enter(Boss boss)`](../src/main/java/BossStates/Phase1State6.java#L47) | Starts the state and initializes its timing and emitters. |
| [`public void render(GraphicsContext gc)`](../src/main/java/BossStates/Phase1State6.java#L57) | Draws the emitter objects managed by this state. |
| [`public boolean update(Boss boss, double dt)`](../src/main/java/BossStates/Phase1State6.java#L63) | Advances the current state and reports whether it is finished. |
| [`public void exit(Boss boss)`](../src/main/java/BossStates/Phase1State6.java#L85) | Runs cleanup when this state ends. |
| [`private void initSpawner(BulletPool pool)`](../src/main/java/BossStates/Phase1State6.java#L92) | Builds the emitters from this attack’s projectile, volley shape, and timing settings. |

### Phase2State1

Combines emitters at the left and right edges with shots from the top. [Source](../src/main/java/BossStates/Phase2State1.java#L20)

#### `Phase2State1` Fields

| Field | Behavior or purpose |
| --- | --- |
| [`private final double DURATION`](../src/main/java/BossStates/Phase2State1.java#L22) | Time limit tested by this state’s update method, 14 seconds. |
| [`private BaseSpawner edge1`](../src/main/java/BossStates/Phase2State1.java#L25) | State-local emitter 1 for the arena-edge pattern, controlled by the attack timeline. |
| [`private BaseSpawner edge2`](../src/main/java/BossStates/Phase2State1.java#L26) | State-local emitter 2 for the arena-edge pattern, controlled by the attack timeline. |
| [`private BaseSpawner edge3`](../src/main/java/BossStates/Phase2State1.java#L27) | State-local emitter 3 for the arena-edge pattern, controlled by the attack timeline. |
| [`private BaseSpawner edge4`](../src/main/java/BossStates/Phase2State1.java#L28) | State-local emitter 4 for the arena-edge pattern, controlled by the attack timeline. |
| [`private BaseSpawner edge5`](../src/main/java/BossStates/Phase2State1.java#L29) | State-local emitter 5 for the arena-edge pattern, controlled by the attack timeline. |
| [`private BaseSpawner edge6`](../src/main/java/BossStates/Phase2State1.java#L30) | State-local emitter 6 for the arena-edge pattern, controlled by the attack timeline. |
| [`private BaseSpawner ringspawner1`](../src/main/java/BossStates/Phase2State1.java#L31) | State-local emitter 1 for the radial volley pattern, controlled by the attack timeline. |
| [`private BaseSpawner bulletspawner1`](../src/main/java/BossStates/Phase2State1.java#L32) | State-local emitter 1 for the additional shot pattern, controlled by the attack timeline. |
| [`private final List<BaseSpawner> spawners`](../src/main/java/BossStates/Phase2State1.java#L34) | Emitter collection held by this state. |
| [`private final List<TimedAction> actions`](../src/main/java/BossStates/Phase2State1.java#L35) | Ordered callbacks for movement, emitter control, and other events in this state. |
| [`private double elapsed`](../src/main/java/BossStates/Phase2State1.java#L37) | Time since this state began, in seconds. |
| [`private int nextAction`](../src/main/java/BossStates/Phase2State1.java#L38) | Index of the next entry in the state's timed action list. |

#### `Phase2State1` Methods

| Method | Behavior or purpose |
| --- | --- |
| [`public Phase2State1(BulletPool pool)`](../src/main/java/BossStates/Phase2State1.java#L40) | Creates this attack’s emitters and schedules the opening clear and Constella portrait before the first volleys. |
| [`public void enter(Boss boss)`](../src/main/java/BossStates/Phase2State1.java#L83) | Starts the state and initializes its timing and emitters. |
| [`public boolean update(Boss boss, double dt)`](../src/main/java/BossStates/Phase2State1.java#L93) | Advances the current state and reports whether it is finished. |
| [`public void exit(Boss boss)`](../src/main/java/BossStates/Phase2State1.java#L124) | Runs cleanup when this state ends. |
| [`public void render(GraphicsContext gc)`](../src/main/java/BossStates/Phase2State1.java#L131) | Runs the drawing hook for the state on the game Canvas. |
| [`public void DisableAllSpawner()`](../src/main/java/BossStates/Phase2State1.java#L136) | Stops new volleys from every emitter in this state. |
| [`private void initSpawner(BulletPool pool)`](../src/main/java/BossStates/Phase2State1.java#L142) | Builds the emitters from this attack’s projectile, volley shape, and timing settings. |

### Phase2State2

Stages four ring emitters and a top emitter over a timed sequence. [Source](../src/main/java/BossStates/Phase2State2.java#L15)

#### `Phase2State2` Fields

| Field | Behavior or purpose |
| --- | --- |
| [`private final double DURATION`](../src/main/java/BossStates/Phase2State2.java#L17) | Time limit tested by this state’s update method, 18 seconds. |
| [`private BaseSpawner ringspawner1`](../src/main/java/BossStates/Phase2State2.java#L20) | State-local emitter 1 for the radial volley pattern, controlled by the attack timeline. |
| [`private BaseSpawner ringspawner2`](../src/main/java/BossStates/Phase2State2.java#L21) | State-local emitter 2 for the radial volley pattern, controlled by the attack timeline. |
| [`private BaseSpawner ringspawner4`](../src/main/java/BossStates/Phase2State2.java#L22) | State-local emitter 4 for the radial volley pattern, controlled by the attack timeline. |
| [`private BaseSpawner ringspawner3`](../src/main/java/BossStates/Phase2State2.java#L23) | State-local emitter 3 for the radial volley pattern, controlled by the attack timeline. |
| [`private BaseSpawner bulletspawner1`](../src/main/java/BossStates/Phase2State2.java#L25) | State-local emitter 1 for the additional shot pattern, controlled by the attack timeline. |
| [`private final List<BaseSpawner> spawners`](../src/main/java/BossStates/Phase2State2.java#L27) | Emitter collection held by this state. |
| [`private final List<TimedAction> actions`](../src/main/java/BossStates/Phase2State2.java#L28) | Ordered callbacks for movement, emitter control, and other events in this state. |
| [`private double elapsed`](../src/main/java/BossStates/Phase2State2.java#L30) | Time since this state began, in seconds. |
| [`private int nextAction`](../src/main/java/BossStates/Phase2State2.java#L31) | Index of the next entry in the state's timed action list. |

#### `Phase2State2` Methods

| Method | Behavior or purpose |
| --- | --- |
| [`public Phase2State2(BulletPool pool)`](../src/main/java/BossStates/Phase2State2.java#L33) | Stores the supplied boss projectile pool and prepares this state’s scripted actions and any emitters it uses. |
| [`public void enter(Boss boss)`](../src/main/java/BossStates/Phase2State2.java#L66) | Starts the state and initializes its timing and emitters. |
| [`public boolean update(Boss boss, double dt)`](../src/main/java/BossStates/Phase2State2.java#L76) | Advances the current state and reports whether it is finished. |
| [`public void exit(Boss boss)`](../src/main/java/BossStates/Phase2State2.java#L106) | Runs cleanup when this state ends. |
| [`public void render(GraphicsContext gc)`](../src/main/java/BossStates/Phase2State2.java#L113) | Runs the drawing hook for the state on the game Canvas. |
| [`public void DisableAllSpawner()`](../src/main/java/BossStates/Phase2State2.java#L118) | Deactivates the emitter objects and stops their volleys. |
| [`private void initSpawner(BulletPool pool)`](../src/main/java/BossStates/Phase2State2.java#L124) | Builds the emitters from this attack’s projectile, volley shape, and timing settings. |

### Phase2State3

Layers edge fire with wrapping and bouncing star emitters. [Source](../src/main/java/BossStates/Phase2State3.java#L24)

#### `Phase2State3` Fields

| Field | Behavior or purpose |
| --- | --- |
| [`private final double DURATION`](../src/main/java/BossStates/Phase2State3.java#L26) | Time limit tested by this state’s update method, 15 seconds. |
| [`private BaseSpawner edge1`](../src/main/java/BossStates/Phase2State3.java#L29) | State-local emitter 1 for the arena-edge pattern, controlled by the attack timeline. |
| [`private BaseSpawner edge2`](../src/main/java/BossStates/Phase2State3.java#L30) | State-local emitter 2 for the arena-edge pattern, controlled by the attack timeline. |
| [`private BaseSpawner edge3`](../src/main/java/BossStates/Phase2State3.java#L31) | State-local emitter 3 for the arena-edge pattern, controlled by the attack timeline. |
| [`private BaseSpawner StarSpawner1`](../src/main/java/BossStates/Phase2State3.java#L33) | State-local emitter 1 for the moving star pattern, controlled by the attack timeline. |
| [`private BaseSpawner StarSpawner2`](../src/main/java/BossStates/Phase2State3.java#L34) | State-local emitter 2 for the moving star pattern, controlled by the attack timeline. |
| [`private BaseSpawner StarSpawner3`](../src/main/java/BossStates/Phase2State3.java#L35) | State-local emitter 3 for the moving star pattern, controlled by the attack timeline. |
| [`private BaseSpawner StarSpawner4`](../src/main/java/BossStates/Phase2State3.java#L36) | State-local emitter 4 for the moving star pattern, controlled by the attack timeline. |
| [`private BaseSpawner StarSpawner5`](../src/main/java/BossStates/Phase2State3.java#L37) | State-local emitter 5 for the moving star pattern, controlled by the attack timeline. |
| [`private BaseSpawner StarSpawner6`](../src/main/java/BossStates/Phase2State3.java#L38) | State-local emitter 6 for the moving star pattern, controlled by the attack timeline. |
| [`private BaseSpawner StarSpawner7`](../src/main/java/BossStates/Phase2State3.java#L39) | State-local emitter 7 for the moving star pattern, controlled by the attack timeline. |
| [`private BaseSpawner StarSpawner8`](../src/main/java/BossStates/Phase2State3.java#L40) | State-local emitter 8 for the moving star pattern, controlled by the attack timeline. |
| [`private BounceSpawner bouncespawner1`](../src/main/java/BossStates/Phase2State3.java#L42) | State-local emitter 1 for the bouncing star pattern, controlled by the attack timeline. |
| [`private BounceSpawner bouncespawner2`](../src/main/java/BossStates/Phase2State3.java#L43) | State-local emitter 2 for the bouncing star pattern, controlled by the attack timeline. |
| [`private final List<BaseSpawner> spawners`](../src/main/java/BossStates/Phase2State3.java#L46) | Emitter collection held by this state. |
| [`private final List<TimedAction> actions`](../src/main/java/BossStates/Phase2State3.java#L47) | Ordered callbacks for movement, emitter control, and other events in this state. |
| [`private double elapsed`](../src/main/java/BossStates/Phase2State3.java#L49) | Time since this state began, in seconds. |
| [`private int nextAction`](../src/main/java/BossStates/Phase2State3.java#L50) | Index of the next entry in the state's timed action list. |

#### `Phase2State3` Methods

| Method | Behavior or purpose |
| --- | --- |
| [`public Phase2State3(BulletPool pool)`](../src/main/java/BossStates/Phase2State3.java#L52) | Stores the supplied boss projectile pool and prepares this state’s scripted actions and any emitters it uses. |
| [`public void enter(Boss boss)`](../src/main/java/BossStates/Phase2State3.java#L119) | Starts the state and initializes its timing and emitters. |
| [`public void render(GraphicsContext gc)`](../src/main/java/BossStates/Phase2State3.java#L134) | Draws the emitter objects managed by this state. |
| [`public boolean update(Boss boss, double dt)`](../src/main/java/BossStates/Phase2State3.java#L140) | Advances the current state and reports whether it is finished. |
| [`public void exit(Boss boss)`](../src/main/java/BossStates/Phase2State3.java#L162) | Runs cleanup when this state ends. |
| [`public void DisableAllSpawner()`](../src/main/java/BossStates/Phase2State3.java#L169) | Deactivates the emitter objects and stops their volleys. |
| [`public void DAllSpawner()`](../src/main/java/BossStates/Phase2State3.java#L175) | Stops new volleys from every emitter in this state. |
| [`private void initSpawner(BulletPool pool)`](../src/main/java/BossStates/Phase2State3.java#L182) | Builds the emitters from this attack’s projectile, volley shape, and timing settings. |

### Phase2State4

Coordinates one large and two small star emitters. [Source](../src/main/java/BossStates/Phase2State4.java#L20)

#### `Phase2State4` Fields

| Field | Behavior or purpose |
| --- | --- |
| [`private final double DURATION`](../src/main/java/BossStates/Phase2State4.java#L22) | Time limit tested by this state’s update method, 3 seconds. |
| [`private BaseSpawner BigStar1`](../src/main/java/BossStates/Phase2State4.java#L25) | State-local emitter 1 for the large moving star pattern, controlled by the attack timeline. |
| [`private BaseSpawner SmallStar1`](../src/main/java/BossStates/Phase2State4.java#L26) | State-local emitter 1 for the small moving star pattern, controlled by the attack timeline. |
| [`private BaseSpawner SmallStar2`](../src/main/java/BossStates/Phase2State4.java#L27) | State-local emitter 2 for the small moving star pattern, controlled by the attack timeline. |
| [`private final List<BaseSpawner> spawners`](../src/main/java/BossStates/Phase2State4.java#L29) | Emitter collection held by this state. |
| [`private final List<TimedAction> actions`](../src/main/java/BossStates/Phase2State4.java#L30) | Ordered callbacks for movement, emitter control, and other events in this state. |
| [`private double elapsed`](../src/main/java/BossStates/Phase2State4.java#L32) | Time since this state began, in seconds. |
| [`private int nextAction`](../src/main/java/BossStates/Phase2State4.java#L33) | Index of the next entry in the state's timed action list. |

#### `Phase2State4` Methods

| Method | Behavior or purpose |
| --- | --- |
| [`public Phase2State4(BulletPool pool)`](../src/main/java/BossStates/Phase2State4.java#L35) | Stores the supplied boss projectile pool and prepares this state’s scripted actions and any emitters it uses. |
| [`public void enter(Boss boss)`](../src/main/java/BossStates/Phase2State4.java#L62) | Resets the timer and action index, disables the emitter objects, and restores their starting motion. |
| [`public void render(GraphicsContext gc)`](../src/main/java/BossStates/Phase2State4.java#L75) | Draws the emitter objects managed by this state. |
| [`public boolean update(Boss boss, double dt)`](../src/main/java/BossStates/Phase2State4.java#L81) | Advances the current state and reports whether it is finished. |
| [`public void exit(Boss boss)`](../src/main/java/BossStates/Phase2State4.java#L103) | Runs cleanup when this state ends. |
| [`public void DisableAllSpawner()`](../src/main/java/BossStates/Phase2State4.java#L110) | Deactivates the emitter objects and stops their volleys. |
| [`public void DAllSpawner()`](../src/main/java/BossStates/Phase2State4.java#L116) | Stops new volleys from every emitter in this state. |
| [`private void initSpawner(BulletPool pool)`](../src/main/java/BossStates/Phase2State4.java#L123) | Builds the emitters from this attack’s projectile, volley shape, and timing settings. |

### Phase2State5

Combines area fire, top and bottom edge fire, a ring, and a moving star. [Source](../src/main/java/BossStates/Phase2State5.java#L23)

#### `Phase2State5` Fields

| Field | Behavior or purpose |
| --- | --- |
| [`private final double DURATION`](../src/main/java/BossStates/Phase2State5.java#L25) | Time limit tested by this state’s update method, 20 seconds. |
| [`private BaseSpawner areaSpawner1`](../src/main/java/BossStates/Phase2State5.java#L28) | State-local emitter 1 for the area volley pattern, controlled by the attack timeline. |
| [`private BaseSpawner edge1`](../src/main/java/BossStates/Phase2State5.java#L29) | State-local emitter 1 for the arena-edge pattern, controlled by the attack timeline. |
| [`private BaseSpawner edge2`](../src/main/java/BossStates/Phase2State5.java#L30) | State-local emitter 2 for the arena-edge pattern, controlled by the attack timeline. |
| [`private BaseSpawner ringspawner1`](../src/main/java/BossStates/Phase2State5.java#L31) | State-local emitter 1 for the radial volley pattern, controlled by the attack timeline. |
| [`private BaseSpawner Star1`](../src/main/java/BossStates/Phase2State5.java#L32) | State-local emitter 1 for the moving star pattern, controlled by the attack timeline. |
| [`private List<BaseSpawner> spawners`](../src/main/java/BossStates/Phase2State5.java#L35) | Emitter collection held by this state. |
| [`private final List<TimedAction> actions`](../src/main/java/BossStates/Phase2State5.java#L36) | Ordered callbacks for movement, emitter control, and other events in this state. |
| [`private double elapsed`](../src/main/java/BossStates/Phase2State5.java#L38) | Time since this state began, in seconds. |
| [`private int nextAction`](../src/main/java/BossStates/Phase2State5.java#L39) | Index of the next entry in the state's timed action list. |

#### `Phase2State5` Methods

| Method | Behavior or purpose |
| --- | --- |
| [`public Phase2State5(BulletPool pool)`](../src/main/java/BossStates/Phase2State5.java#L41) | Stores the supplied boss projectile pool and prepares this state’s scripted actions and any emitters it uses. |
| [`public void enter(Boss boss)`](../src/main/java/BossStates/Phase2State5.java#L71) | Resets the timer and action index, disables the emitter objects, and restores their starting motion. |
| [`public void render(GraphicsContext gc)`](../src/main/java/BossStates/Phase2State5.java#L84) | Draws the emitter objects managed by this state. |
| [`public boolean update(Boss boss, double dt)`](../src/main/java/BossStates/Phase2State5.java#L90) | Advances the current state and reports whether it is finished. |
| [`public void exit(Boss boss)`](../src/main/java/BossStates/Phase2State5.java#L114) | Runs cleanup when this state ends. |
| [`public void DisableAllSpawner()`](../src/main/java/BossStates/Phase2State5.java#L123) | Deactivates the emitter objects and stops their volleys. |
| [`public void DisableAllObject()`](../src/main/java/BossStates/Phase2State5.java#L129) | Stops new volleys from every emitter in this state. |
| [`private void initSpawner(BulletPool pool)`](../src/main/java/BossStates/Phase2State5.java#L136) | Builds the emitters from this attack’s projectile, volley shape, and timing settings. |

### Phase2State6

Sends small stars down the arena and a larger star across it. [Source](../src/main/java/BossStates/Phase2State6.java#L20)

#### `Phase2State6` Fields

| Field | Behavior or purpose |
| --- | --- |
| [`private final double DURATION`](../src/main/java/BossStates/Phase2State6.java#L22) | Time limit tested by this state’s update method, 4 seconds. |
| [`private BaseSpawner BigStar1`](../src/main/java/BossStates/Phase2State6.java#L25) | State-local emitter 1 for the large moving star pattern, controlled by the attack timeline. |
| [`private BaseSpawner SmallStar1`](../src/main/java/BossStates/Phase2State6.java#L26) | State-local emitter 1 for the small moving star pattern, controlled by the attack timeline. |
| [`private BaseSpawner SmallStar2`](../src/main/java/BossStates/Phase2State6.java#L27) | State-local emitter 2 for the small moving star pattern, controlled by the attack timeline. |
| [`private final List<BaseSpawner> spawners`](../src/main/java/BossStates/Phase2State6.java#L29) | Emitter collection held by this state. |
| [`private final List<TimedAction> actions`](../src/main/java/BossStates/Phase2State6.java#L30) | Ordered callbacks for movement, emitter control, and other events in this state. |
| [`private double elapsed`](../src/main/java/BossStates/Phase2State6.java#L32) | Time since this state began, in seconds. |
| [`private int nextAction`](../src/main/java/BossStates/Phase2State6.java#L33) | Index of the next entry in the state's timed action list. |

#### `Phase2State6` Methods

| Method | Behavior or purpose |
| --- | --- |
| [`public Phase2State6(BulletPool pool)`](../src/main/java/BossStates/Phase2State6.java#L35) | Stores the supplied boss projectile pool and prepares this state’s scripted actions and any emitters it uses. |
| [`public void enter(Boss boss)`](../src/main/java/BossStates/Phase2State6.java#L62) | Resets the timer and action index, disables the emitter objects, and restores their starting motion. |
| [`public void render(GraphicsContext gc)`](../src/main/java/BossStates/Phase2State6.java#L75) | Draws the emitter objects managed by this state. |
| [`public boolean update(Boss boss, double dt)`](../src/main/java/BossStates/Phase2State6.java#L81) | Advances the current state and reports whether it is finished. |
| [`public void exit(Boss boss)`](../src/main/java/BossStates/Phase2State6.java#L103) | Runs cleanup when this state ends. |
| [`public void DisableAllSpawner()`](../src/main/java/BossStates/Phase2State6.java#L110) | Deactivates the emitter objects and stops their volleys. |
| [`public void DAllSpawner()`](../src/main/java/BossStates/Phase2State6.java#L116) | Stops new volleys from every emitter in this state. |
| [`private void initSpawner(BulletPool pool)`](../src/main/java/BossStates/Phase2State6.java#L123) | Builds the emitters from this attack’s projectile, volley shape, and timing settings. |

### Phase2State7

Uses small stars, border stars, and a ring emitter in the same attack. [Source](../src/main/java/BossStates/Phase2State7.java#L21)

#### `Phase2State7` Fields

| Field | Behavior or purpose |
| --- | --- |
| [`private final double DURATION`](../src/main/java/BossStates/Phase2State7.java#L23) | Time limit tested by this state’s update method, 24 seconds. |
| [`private BaseSpawner SmallStar1`](../src/main/java/BossStates/Phase2State7.java#L27) | State-local emitter 1 for the small moving star pattern, controlled by the attack timeline. |
| [`private BaseSpawner SmallStar2`](../src/main/java/BossStates/Phase2State7.java#L28) | State-local emitter 2 for the small moving star pattern, controlled by the attack timeline. |
| [`private BaseSpawner BorderStar1`](../src/main/java/BossStates/Phase2State7.java#L29) | State-local emitter 1 for the border star pattern, controlled by the attack timeline. |
| [`private BaseSpawner BorderStar2`](../src/main/java/BossStates/Phase2State7.java#L30) | State-local emitter 2 for the border star pattern, controlled by the attack timeline. |
| [`private BaseSpawner BorderStar3`](../src/main/java/BossStates/Phase2State7.java#L31) | State-local emitter 3 for the border star pattern, controlled by the attack timeline. |
| [`private BaseSpawner BorderStar4`](../src/main/java/BossStates/Phase2State7.java#L32) | State-local emitter 4 for the border star pattern, controlled by the attack timeline. |
| [`private BaseSpawner RingSpawner1`](../src/main/java/BossStates/Phase2State7.java#L33) | State-local emitter 1 for the radial volley pattern, controlled by the attack timeline. |
| [`private final List<BaseSpawner> spawners`](../src/main/java/BossStates/Phase2State7.java#L35) | Emitter collection held by this state. |
| [`private final List<TimedAction> actions`](../src/main/java/BossStates/Phase2State7.java#L36) | Ordered callbacks for movement, emitter control, and other events in this state. |
| [`private double elapsed`](../src/main/java/BossStates/Phase2State7.java#L38) | Time since this state began, in seconds. |
| [`private int nextAction`](../src/main/java/BossStates/Phase2State7.java#L39) | Index of the next entry in the state's timed action list. |

#### `Phase2State7` Methods

| Method | Behavior or purpose |
| --- | --- |
| [`public Phase2State7(BulletPool pool)`](../src/main/java/BossStates/Phase2State7.java#L41) | Stores the supplied boss projectile pool and prepares this state’s scripted actions and any emitters it uses. |
| [`public void enter(Boss boss)`](../src/main/java/BossStates/Phase2State7.java#L87) | Starts the state and initializes its timing and emitters. |
| [`public void render(GraphicsContext gc)`](../src/main/java/BossStates/Phase2State7.java#L101) | Draws the emitter objects managed by this state. |
| [`public boolean update(Boss boss, double dt)`](../src/main/java/BossStates/Phase2State7.java#L107) | Advances the current state and reports whether it is finished. |
| [`public void exit(Boss boss)`](../src/main/java/BossStates/Phase2State7.java#L130) | Runs cleanup when this state ends. |
| [`public void DisableAllSpawner()`](../src/main/java/BossStates/Phase2State7.java#L137) | Deactivates the emitter objects and stops their volleys. |
| [`public void DAllSpawner()`](../src/main/java/BossStates/Phase2State7.java#L143) | Stops new volleys from every emitter in this state. |
| [`private void initSpawner(BulletPool pool)`](../src/main/java/BossStates/Phase2State7.java#L150) | Builds the emitters from this attack’s projectile, volley shape, and timing settings. |

### Phase2_3Shared

Reuses a ring attack in both later boss phases. [Source](../src/main/java/BossStates/Phase2_3Shared.java#L13)

#### `Phase2_3Shared` Fields

| Field | Behavior or purpose |
| --- | --- |
| [`private final double DURATION`](../src/main/java/BossStates/Phase2_3Shared.java#L15) | Time limit tested by this state’s update method, 2 seconds. |
| [`private BaseSpawner ringspawner3`](../src/main/java/BossStates/Phase2_3Shared.java#L18) | State-local emitter 3 for the radial volley pattern, controlled by the attack timeline. |
| [`private final List<BaseSpawner> spawners`](../src/main/java/BossStates/Phase2_3Shared.java#L20) | Emitter collection held by this state. |
| [`private final List<TimedAction> actions`](../src/main/java/BossStates/Phase2_3Shared.java#L21) | Ordered callbacks for movement, emitter control, and other events in this state. |
| [`private double elapsed`](../src/main/java/BossStates/Phase2_3Shared.java#L23) | Time since this state began, in seconds. |
| [`private int nextAction`](../src/main/java/BossStates/Phase2_3Shared.java#L24) | Index of the next entry in the state's timed action list. |

#### `Phase2_3Shared` Methods

| Method | Behavior or purpose |
| --- | --- |
| [`public Phase2_3Shared(BulletPool pool)`](../src/main/java/BossStates/Phase2_3Shared.java#L26) | Stores the supplied boss projectile pool and prepares this state’s scripted actions and any emitters it uses. |
| [`public void enter(Boss boss)`](../src/main/java/BossStates/Phase2_3Shared.java#L45) | Starts the state and initializes its timing and emitters. |
| [`public void render(GraphicsContext gc)`](../src/main/java/BossStates/Phase2_3Shared.java#L55) | Draws the emitter objects managed by this state. |
| [`public boolean update(Boss boss, double dt)`](../src/main/java/BossStates/Phase2_3Shared.java#L61) | Advances the current state and reports whether it is finished. |
| [`public void exit(Boss boss)`](../src/main/java/BossStates/Phase2_3Shared.java#L83) | Runs cleanup when this state ends. |
| [`private void initSpawner(BulletPool pool)`](../src/main/java/BossStates/Phase2_3Shared.java#L90) | Builds the emitters from this attack’s projectile, volley shape, and timing settings. |

### Phase3State1

Activates edge and star emitters in successive waves. [Source](../src/main/java/BossStates/Phase3State1.java#L24)

#### `Phase3State1` Fields

| Field | Behavior or purpose |
| --- | --- |
| [`private final double DURATION`](../src/main/java/BossStates/Phase3State1.java#L26) | Time limit tested by this state’s update method, 25 seconds. |
| [`private BaseSpawner edge1`](../src/main/java/BossStates/Phase3State1.java#L29) | State-local emitter 1 for the arena-edge pattern, controlled by the attack timeline. |
| [`private BaseSpawner edge2`](../src/main/java/BossStates/Phase3State1.java#L30) | State-local emitter 2 for the arena-edge pattern, controlled by the attack timeline. |
| [`private BaseSpawner edge3`](../src/main/java/BossStates/Phase3State1.java#L31) | State-local emitter 3 for the arena-edge pattern, controlled by the attack timeline. |
| [`private BaseSpawner StarSpawner1`](../src/main/java/BossStates/Phase3State1.java#L33) | State-local emitter 1 for the moving star pattern, controlled by the attack timeline. |
| [`private BaseSpawner StarSpawner2`](../src/main/java/BossStates/Phase3State1.java#L34) | State-local emitter 2 for the moving star pattern, controlled by the attack timeline. |
| [`private BaseSpawner StarSpawner3`](../src/main/java/BossStates/Phase3State1.java#L35) | State-local emitter 3 for the moving star pattern, controlled by the attack timeline. |
| [`private BaseSpawner StarSpawner4`](../src/main/java/BossStates/Phase3State1.java#L36) | State-local emitter 4 for the moving star pattern, controlled by the attack timeline. |
| [`private BaseSpawner StarSpawner5`](../src/main/java/BossStates/Phase3State1.java#L37) | State-local emitter 5 for the moving star pattern, controlled by the attack timeline. |
| [`private BaseSpawner StarSpawner6`](../src/main/java/BossStates/Phase3State1.java#L38) | State-local emitter 6 for the moving star pattern, controlled by the attack timeline. |
| [`private BaseSpawner StarSpawner7`](../src/main/java/BossStates/Phase3State1.java#L39) | State-local emitter 7 for the moving star pattern, controlled by the attack timeline. |
| [`private BaseSpawner StarSpawner8`](../src/main/java/BossStates/Phase3State1.java#L40) | State-local emitter 8 for the moving star pattern, controlled by the attack timeline. |
| [`private BaseSpawner StarSpawner9`](../src/main/java/BossStates/Phase3State1.java#L41) | State-local emitter 9 for the moving star pattern, controlled by the attack timeline. |
| [`private BaseSpawner StarSpawner10`](../src/main/java/BossStates/Phase3State1.java#L42) | State-local emitter 10 for the moving star pattern, controlled by the attack timeline. |
| [`private BaseSpawner StarSpawner11`](../src/main/java/BossStates/Phase3State1.java#L43) | State-local emitter 11 for the moving star pattern, controlled by the attack timeline. |
| [`private BaseSpawner StarSpawner12`](../src/main/java/BossStates/Phase3State1.java#L44) | State-local emitter 12 for the moving star pattern, controlled by the attack timeline. |
| [`private BaseSpawner StarSpawner13`](../src/main/java/BossStates/Phase3State1.java#L45) | State-local emitter 13 for the moving star pattern, controlled by the attack timeline. |
| [`private BaseSpawner StarSpawner14`](../src/main/java/BossStates/Phase3State1.java#L46) | State-local emitter 14 for the moving star pattern, controlled by the attack timeline. |
| [`private BaseSpawner StarSpawner15`](../src/main/java/BossStates/Phase3State1.java#L47) | State-local emitter 15 for the moving star pattern, controlled by the attack timeline. |
| [`private BaseSpawner StarSpawner16`](../src/main/java/BossStates/Phase3State1.java#L48) | State-local emitter 16 for the moving star pattern, controlled by the attack timeline. |
| [`private BaseSpawner StarSpawner17`](../src/main/java/BossStates/Phase3State1.java#L49) | State-local emitter 17 for the moving star pattern, controlled by the attack timeline. |
| [`private BaseSpawner StarSpawner18`](../src/main/java/BossStates/Phase3State1.java#L50) | State-local emitter 18 for the moving star pattern, controlled by the attack timeline. |
| [`private BaseSpawner StarSpawner19`](../src/main/java/BossStates/Phase3State1.java#L51) | State-local emitter 19 for the moving star pattern, controlled by the attack timeline. |
| [`private BaseSpawner StarSpawner20`](../src/main/java/BossStates/Phase3State1.java#L52) | State-local emitter 20 for the moving star pattern, controlled by the attack timeline. |
| [`private BaseSpawner StarSpawner21`](../src/main/java/BossStates/Phase3State1.java#L53) | State-local emitter 21 for the moving star pattern, controlled by the attack timeline. |
| [`private BaseSpawner StarSpawner22`](../src/main/java/BossStates/Phase3State1.java#L54) | State-local emitter 22 for the moving star pattern, controlled by the attack timeline. |
| [`private BaseSpawner StarSpawner23`](../src/main/java/BossStates/Phase3State1.java#L55) | State-local emitter 23 for the moving star pattern, controlled by the attack timeline. |
| [`private BaseSpawner StarSpawner24`](../src/main/java/BossStates/Phase3State1.java#L56) | State-local emitter 24 for the moving star pattern, controlled by the attack timeline. |
| [`private BaseSpawner StarSpawner25`](../src/main/java/BossStates/Phase3State1.java#L57) | State-local emitter 25 for the moving star pattern, controlled by the attack timeline. |
| [`private BaseSpawner StarSpawner26`](../src/main/java/BossStates/Phase3State1.java#L58) | State-local emitter 26 for the moving star pattern, controlled by the attack timeline. |
| [`private BaseSpawner StarSpawner27`](../src/main/java/BossStates/Phase3State1.java#L59) | State-local emitter 27 for the moving star pattern, controlled by the attack timeline. |
| [`private BaseSpawner StarSpawner28`](../src/main/java/BossStates/Phase3State1.java#L60) | State-local emitter 28 for the moving star pattern, controlled by the attack timeline. |
| [`private BaseSpawner StarSpawner29`](../src/main/java/BossStates/Phase3State1.java#L61) | State-local emitter 29 for the moving star pattern, controlled by the attack timeline. |
| [`private BaseSpawner StarSpawner30`](../src/main/java/BossStates/Phase3State1.java#L62) | State-local emitter 30 for the moving star pattern, controlled by the attack timeline. |
| [`private BaseSpawner StarSpawner31`](../src/main/java/BossStates/Phase3State1.java#L63) | State-local emitter 31 for the moving star pattern, controlled by the attack timeline. |
| [`private BaseSpawner StarSpawner32`](../src/main/java/BossStates/Phase3State1.java#L64) | State-local emitter 32 for the moving star pattern, controlled by the attack timeline. |
| [`private BaseSpawner RingSpawner1`](../src/main/java/BossStates/Phase3State1.java#L66) | State-local emitter 1 for the radial volley pattern, controlled by the attack timeline. |
| [`private final List<BaseSpawner> spawners`](../src/main/java/BossStates/Phase3State1.java#L69) | Emitter collection held by this state. |
| [`private final List<TimedAction> actions`](../src/main/java/BossStates/Phase3State1.java#L70) | Ordered callbacks for movement, emitter control, and other events in this state. |
| [`private double elapsed`](../src/main/java/BossStates/Phase3State1.java#L72) | Time since this state began, in seconds. |
| [`private int nextAction`](../src/main/java/BossStates/Phase3State1.java#L73) | Index of the next entry in the state's timed action list. |

#### `Phase3State1` Methods

| Method | Behavior or purpose |
| --- | --- |
| [`public Phase3State1(BulletPool pool)`](../src/main/java/BossStates/Phase3State1.java#L75) | Stores the supplied boss projectile pool and prepares this state’s scripted actions and any emitters it uses. |
| [`public void enter(Boss boss)`](../src/main/java/BossStates/Phase3State1.java#L148) | Starts the state and initializes its timing and emitters. |
| [`public void render(GraphicsContext gc)`](../src/main/java/BossStates/Phase3State1.java#L161) | Draws the emitter objects managed by this state. |
| [`public boolean update(Boss boss, double dt)`](../src/main/java/BossStates/Phase3State1.java#L167) | Advances the current state and reports whether it is finished. |
| [`public void exit(Boss boss)`](../src/main/java/BossStates/Phase3State1.java#L194) | Runs cleanup when this state ends. |
| [`public void DisableAllSpawner()`](../src/main/java/BossStates/Phase3State1.java#L202) | Deactivates the emitter objects and stops their volleys. |
| [`private void initSpawner(BulletPool pool)`](../src/main/java/BossStates/Phase3State1.java#L209) | Builds the emitters from this attack’s projectile, volley shape, and timing settings. |

### Phase3State2

Layers three radial emitters in a timed ring attack. [Source](../src/main/java/BossStates/Phase3State2.java#L20)

#### `Phase3State2` Fields

| Field | Behavior or purpose |
| --- | --- |
| [`private final double DURATION`](../src/main/java/BossStates/Phase3State2.java#L22) | Time limit tested by this state’s update method, 20 seconds. |
| [`private BaseSpawner ringspawner1`](../src/main/java/BossStates/Phase3State2.java#L25) | State-local emitter 1 for the radial volley pattern, controlled by the attack timeline. |
| [`private BaseSpawner ringspawner2`](../src/main/java/BossStates/Phase3State2.java#L26) | State-local emitter 2 for the radial volley pattern, controlled by the attack timeline. |
| [`private BaseSpawner ringspawner3`](../src/main/java/BossStates/Phase3State2.java#L27) | State-local emitter 3 for the radial volley pattern, controlled by the attack timeline. |
| [`private final List<BaseSpawner> spawners`](../src/main/java/BossStates/Phase3State2.java#L29) | Emitter collection held by this state. |
| [`private final List<TimedAction> actions`](../src/main/java/BossStates/Phase3State2.java#L30) | Ordered callbacks for movement, emitter control, and other events in this state. |
| [`private double elapsed`](../src/main/java/BossStates/Phase3State2.java#L32) | Time since this state began, in seconds. |
| [`private int nextAction`](../src/main/java/BossStates/Phase3State2.java#L33) | Index of the next entry in the state's timed action list. |

#### `Phase3State2` Methods

| Method | Behavior or purpose |
| --- | --- |
| [`public Phase3State2(BulletPool pool)`](../src/main/java/BossStates/Phase3State2.java#L35) | Creates this attack’s emitters and schedules the opening clear and Constella portrait before the first volleys. |
| [`public void enter(Boss boss)`](../src/main/java/BossStates/Phase3State2.java#L70) | Starts the state and initializes its timing and emitters. |
| [`public boolean update(Boss boss, double dt)`](../src/main/java/BossStates/Phase3State2.java#L80) | Advances the current state and reports whether it is finished. |
| [`public void exit(Boss boss)`](../src/main/java/BossStates/Phase3State2.java#L99) | Runs cleanup when this state ends. |
| [`public void render(GraphicsContext gc)`](../src/main/java/BossStates/Phase3State2.java#L106) | Runs the drawing hook for the state on the game Canvas. |
| [`private void initSpawner(BulletPool pool)`](../src/main/java/BossStates/Phase3State2.java#L111) | Builds the emitters from this attack’s projectile, volley shape, and timing settings. |

### Phase3State3

Schedules multiple edge and star emitters around the arena. [Source](../src/main/java/BossStates/Phase3State3.java#L23)

#### `Phase3State3` Fields

| Field | Behavior or purpose |
| --- | --- |
| [`private final double DURATION`](../src/main/java/BossStates/Phase3State3.java#L25) | Time limit tested by this state’s update method, 20 seconds. |
| [`private BaseSpawner EdgeSpawner1`](../src/main/java/BossStates/Phase3State3.java#L28) | State-local emitter 1 for the arena-edge pattern, controlled by the attack timeline. |
| [`private BaseSpawner EdgeSpawner2`](../src/main/java/BossStates/Phase3State3.java#L29) | State-local emitter 2 for the arena-edge pattern, controlled by the attack timeline. |
| [`private BaseSpawner EdgeSpawner3`](../src/main/java/BossStates/Phase3State3.java#L30) | State-local emitter 3 for the arena-edge pattern, controlled by the attack timeline. |
| [`private BaseSpawner EdgeSpawner4`](../src/main/java/BossStates/Phase3State3.java#L31) | State-local emitter 4 for the arena-edge pattern, controlled by the attack timeline. |
| [`private BaseSpawner EdgeSpawner5`](../src/main/java/BossStates/Phase3State3.java#L32) | State-local emitter 5 for the arena-edge pattern, controlled by the attack timeline. |
| [`private BaseSpawner EdgeSpawner6`](../src/main/java/BossStates/Phase3State3.java#L33) | State-local emitter 6 for the arena-edge pattern, controlled by the attack timeline. |
| [`private BaseSpawner EdgeSpawner7`](../src/main/java/BossStates/Phase3State3.java#L34) | State-local emitter 7 for the arena-edge pattern, controlled by the attack timeline. |
| [`private BaseSpawner EdgeSpawner8`](../src/main/java/BossStates/Phase3State3.java#L35) | State-local emitter 8 for the arena-edge pattern, controlled by the attack timeline. |
| [`private BaseSpawner StarSpawner1`](../src/main/java/BossStates/Phase3State3.java#L37) | State-local emitter 1 for the moving star pattern, controlled by the attack timeline. |
| [`private BaseSpawner StarSpawner2`](../src/main/java/BossStates/Phase3State3.java#L38) | State-local emitter 2 for the moving star pattern, controlled by the attack timeline. |
| [`private BaseSpawner StarSpawner3`](../src/main/java/BossStates/Phase3State3.java#L39) | State-local emitter 3 for the moving star pattern, controlled by the attack timeline. |
| [`private BaseSpawner StarSpawner4`](../src/main/java/BossStates/Phase3State3.java#L40) | State-local emitter 4 for the moving star pattern, controlled by the attack timeline. |
| [`private final List<BaseSpawner> spawners`](../src/main/java/BossStates/Phase3State3.java#L43) | Emitter collection held by this state. |
| [`private final List<TimedAction> actions`](../src/main/java/BossStates/Phase3State3.java#L44) | Ordered callbacks for movement, emitter control, and other events in this state. |
| [`private double elapsed`](../src/main/java/BossStates/Phase3State3.java#L46) | Time since this state began, in seconds. |
| [`private int nextAction`](../src/main/java/BossStates/Phase3State3.java#L47) | Index of the next entry in the state's timed action list. |

#### `Phase3State3` Methods

| Method | Behavior or purpose |
| --- | --- |
| [`public Phase3State3(BulletPool pool)`](../src/main/java/BossStates/Phase3State3.java#L49) | Stores the supplied boss projectile pool and prepares this state’s scripted actions and any emitters it uses. |
| [`public void DisableAllSpawner()`](../src/main/java/BossStates/Phase3State3.java#L128) | Deactivates the emitter objects and stops their volleys. |
| [`public void enter(Boss boss)`](../src/main/java/BossStates/Phase3State3.java#L134) | Starts the state and initializes its timing and emitters. |
| [`public boolean update(Boss boss, double dt)`](../src/main/java/BossStates/Phase3State3.java#L144) | Advances the current state and reports whether it is finished. |
| [`public void exit(Boss boss)`](../src/main/java/BossStates/Phase3State3.java#L164) | Runs cleanup when this state ends. |
| [`public void render(GraphicsContext gc)`](../src/main/java/BossStates/Phase3State3.java#L171) | Runs the drawing hook for the state on the game Canvas. |
| [`private void initSpawner(BulletPool pool)`](../src/main/java/BossStates/Phase3State3.java#L178) | Builds the emitters from this attack’s projectile, volley shape, and timing settings. |

### Phase3State4

Combines visible ring emitters with additional radial volleys. [Source](../src/main/java/BossStates/Phase3State4.java#L21)

#### `Phase3State4` Fields

| Field | Behavior or purpose |
| --- | --- |
| [`private final double DURATION`](../src/main/java/BossStates/Phase3State4.java#L23) | Time limit tested by this state’s update method, 15 seconds. |
| [`private BaseSpawner RingSpawner1`](../src/main/java/BossStates/Phase3State4.java#L26) | State-local emitter 1 for the radial volley pattern, controlled by the attack timeline. |
| [`private BaseSpawner RingSpawner2`](../src/main/java/BossStates/Phase3State4.java#L27) | State-local emitter 2 for the radial volley pattern, controlled by the attack timeline. |
| [`private BaseSpawner RingSpawner3`](../src/main/java/BossStates/Phase3State4.java#L28) | State-local emitter 3 for the radial volley pattern, controlled by the attack timeline. |
| [`private BaseSpawner RingSpawner4`](../src/main/java/BossStates/Phase3State4.java#L29) | State-local emitter 4 for the radial volley pattern, controlled by the attack timeline. |
| [`private BaseSpawner RingSpawner5`](../src/main/java/BossStates/Phase3State4.java#L30) | State-local emitter 5 for the radial volley pattern, controlled by the attack timeline. |
| [`private BaseSpawner RingSpawner6`](../src/main/java/BossStates/Phase3State4.java#L32) | State-local emitter 6 for the radial volley pattern, controlled by the attack timeline. |
| [`private BaseSpawner RingSpawner7`](../src/main/java/BossStates/Phase3State4.java#L33) | State-local emitter 7 for the radial volley pattern, controlled by the attack timeline. |
| [`private BaseSpawner RingSpawner8`](../src/main/java/BossStates/Phase3State4.java#L34) | State-local emitter 8 for the radial volley pattern, controlled by the attack timeline. |
| [`private final List<BaseSpawner> spawners`](../src/main/java/BossStates/Phase3State4.java#L38) | Emitter collection held by this state. |
| [`private final List<TimedAction> actions`](../src/main/java/BossStates/Phase3State4.java#L39) | Ordered callbacks for movement, emitter control, and other events in this state. |
| [`private double elapsed`](../src/main/java/BossStates/Phase3State4.java#L41) | Time since this state began, in seconds. |
| [`private int nextAction`](../src/main/java/BossStates/Phase3State4.java#L42) | Index of the next entry in the state's timed action list. |

#### `Phase3State4` Methods

| Method | Behavior or purpose |
| --- | --- |
| [`public Phase3State4(BulletPool pool)`](../src/main/java/BossStates/Phase3State4.java#L44) | Stores the supplied boss projectile pool and prepares this state’s scripted actions and any emitters it uses. |
| [`public void DisableAllSpawner()`](../src/main/java/BossStates/Phase3State4.java#L97) | Deactivates the emitter objects and stops their volleys. |
| [`public void enter(Boss boss)`](../src/main/java/BossStates/Phase3State4.java#L103) | Starts the state and initializes its timing and emitters. |
| [`public boolean update(Boss boss, double dt)`](../src/main/java/BossStates/Phase3State4.java#L113) | Advances the current state and reports whether it is finished. |
| [`public void exit(Boss boss)`](../src/main/java/BossStates/Phase3State4.java#L151) | Runs cleanup when this state ends. |
| [`public void render(GraphicsContext gc)`](../src/main/java/BossStates/Phase3State4.java#L158) | Runs the drawing hook for the state on the game Canvas. |
| [`private void initSpawner(BulletPool pool)`](../src/main/java/BossStates/Phase3State4.java#L165) | Builds the emitters from this attack’s projectile, volley shape, and timing settings. |

### Phase3State5

Sends eight moving emitters across the arena from both sides in four timed pairs. [Source](../src/main/java/BossStates/Phase3State5.java#L22)

#### `Phase3State5` Fields

| Field | Behavior or purpose |
| --- | --- |
| [`private final double DURATION`](../src/main/java/BossStates/Phase3State5.java#L24) | Six-second lifetime of this timed attack. |
| [`private BaseSpawner EdgeSpawner1`](../src/main/java/BossStates/Phase3State5.java#L27) | Emitter 1 starts at the left edge in the lower half of the arena and crosses horizontally. |
| [`private BaseSpawner EdgeSpawner2`](../src/main/java/BossStates/Phase3State5.java#L28) | Emitter 2 starts at the left edge in the upper half of the arena and crosses horizontally. |
| [`private BaseSpawner EdgeSpawner3`](../src/main/java/BossStates/Phase3State5.java#L29) | Emitter 3 starts at the right edge in the lower half of the arena and crosses horizontally. |
| [`private BaseSpawner EdgeSpawner4`](../src/main/java/BossStates/Phase3State5.java#L30) | Emitter 4 starts at the right edge in the upper half of the arena and crosses horizontally. |
| [`private BaseSpawner EdgeSpawner5`](../src/main/java/BossStates/Phase3State5.java#L32) | Emitter 5 starts at the left edge in the lower half of the arena and crosses horizontally. |
| [`private BaseSpawner EdgeSpawner6`](../src/main/java/BossStates/Phase3State5.java#L33) | Emitter 6 starts at the left edge in the upper half of the arena and crosses horizontally. |
| [`private BaseSpawner EdgeSpawner7`](../src/main/java/BossStates/Phase3State5.java#L34) | Emitter 7 starts at the right edge in the lower half of the arena and crosses horizontally. |
| [`private BaseSpawner EdgeSpawner8`](../src/main/java/BossStates/Phase3State5.java#L35) | Emitter 8 starts at the right edge in the upper half of the arena and crosses horizontally. |
| [`private final List<BaseSpawner> spawners`](../src/main/java/BossStates/Phase3State5.java#L41) | Emitter objects updated and drawn by the state. |
| [`private final List<TimedAction> actions`](../src/main/java/BossStates/Phase3State5.java#L42) | Ordered callbacks for boss movement and emitter activation. |
| [`private double elapsed`](../src/main/java/BossStates/Phase3State5.java#L44) | Time since state entry, in seconds. |
| [`private int nextAction`](../src/main/java/BossStates/Phase3State5.java#L45) | Index of the next pending callback. |

#### `Phase3State5` Methods

| Method | Behavior or purpose |
| --- | --- |
| [`public Phase3State5(BulletPool pool)`](../src/main/java/BossStates/Phase3State5.java#L47) | Builds the emitters from the supplied projectile pool and defines their activation timeline. |
| [`public void DisableAllSpawner()`](../src/main/java/BossStates/Phase3State5.java#L78) | Deactivates all emitter objects and stops emission. |
| [`public void enter(Boss boss)`](../src/main/java/BossStates/Phase3State5.java#L84) | Resets the attack timer and action index and stops existing emission. |
| [`public boolean update(Boss boss, double dt)`](../src/main/java/BossStates/Phase3State5.java#L94) | Starts emitter pairs at 0.5, 1.5, 2, and 2.5 seconds, checks contact damage, and reports completion at six seconds. |
| [`public void exit(Boss boss)`](../src/main/java/BossStates/Phase3State5.java#L113) | Stops the state's emitters when control leaves this attack. |
| [`public void render(GraphicsContext gc)`](../src/main/java/BossStates/Phase3State5.java#L120) | Draws the emitter objects for this state. |
| [`private void initSpawner(BulletPool pool)`](../src/main/java/BossStates/Phase3State5.java#L127) | Builds the state’s emitters with their projectile types, spread, and timing. |

### Phase3State6

Sends two large star emitters downward from the top of the arena; their volleys begin at 1.5 seconds. [Source](../src/main/java/BossStates/Phase3State6.java#L20)

#### `Phase3State6` Fields

| Field | Behavior or purpose |
| --- | --- |
| [`private final double DURATION`](../src/main/java/BossStates/Phase3State6.java#L22) | Three-second lifetime of this timed attack. |
| [`private BaseSpawner SmallStar1`](../src/main/java/BossStates/Phase3State6.java#L26) | Left star emitter that travels downward from the top of the arena. |
| [`private BaseSpawner SmallStar2`](../src/main/java/BossStates/Phase3State6.java#L27) | Right star emitter that travels downward from the top of the arena. |
| [`private final List<BaseSpawner> spawners`](../src/main/java/BossStates/Phase3State6.java#L29) | Emitter objects updated and drawn by the state. |
| [`private final List<TimedAction> actions`](../src/main/java/BossStates/Phase3State6.java#L30) | Ordered callbacks for boss movement and emitter activation. |
| [`private double elapsed`](../src/main/java/BossStates/Phase3State6.java#L32) | Time since state entry, in seconds. |
| [`private int nextAction`](../src/main/java/BossStates/Phase3State6.java#L33) | Index of the next pending callback. |

#### `Phase3State6` Methods

| Method | Behavior or purpose |
| --- | --- |
| [`public Phase3State6(BulletPool pool)`](../src/main/java/BossStates/Phase3State6.java#L35) | Builds the emitters from the supplied projectile pool and defines their activation timeline. |
| [`public void enter(Boss boss)`](../src/main/java/BossStates/Phase3State6.java#L55) | Resets the attack timer and restores the emitters to their origins, with contact and firing disabled until activation. |
| [`public void render(GraphicsContext gc)`](../src/main/java/BossStates/Phase3State6.java#L68) | Draws the emitter objects for this state. |
| [`public boolean update(Boss boss, double dt)`](../src/main/java/BossStates/Phase3State6.java#L74) | Starts the two star emitters at 1.5 seconds, checks contact damage, and reports completion at three seconds. |
| [`public void exit(Boss boss)`](../src/main/java/BossStates/Phase3State6.java#L96) | Stops the state's emitters when control leaves this attack. |
| [`public void DisableAllSpawner()`](../src/main/java/BossStates/Phase3State6.java#L103) | Deactivates all emitter objects and stops emission. |
| [`public void DAllSpawner()`](../src/main/java/BossStates/Phase3State6.java#L109) | Stops projectile emission from each emitter. |
| [`private void initSpawner(BulletPool pool)`](../src/main/java/BossStates/Phase3State6.java#L116) | Builds the state’s emitters with their projectile types, spread, and timing. |

## Package `ProjectiesLogic`

### Bullet

Stores a reusable projectile's position, movement, lifetime, visual state, and hitbox. [Source](../src/main/java/ProjectiesLogic/Bullet.java#L12)

#### `Bullet` Fields

| Field | Behavior or purpose |
| --- | --- |
| [`private boolean isPlayer`](../src/main/java/ProjectiesLogic/Bullet.java#L13) | Whether the projectile belongs to the player. |
| [`private boolean active`](../src/main/java/ProjectiesLogic/Bullet.java#L14) | Whether the object participates in updates and rendering. |
| [`private double x`](../src/main/java/ProjectiesLogic/Bullet.java#L15) | Horizontal Canvas coordinate of the object's center. |
| [`private double y`](../src/main/java/ProjectiesLogic/Bullet.java#L15) | Vertical Canvas coordinate of the object's center. |
| [`private double vx`](../src/main/java/ProjectiesLogic/Bullet.java#L16) | Horizontal displacement computed and applied in one simulation step. |
| [`private double vy`](../src/main/java/ProjectiesLogic/Bullet.java#L16) | Vertical displacement computed and applied in one simulation step. |
| [`private double currentSpeed`](../src/main/java/ProjectiesLogic/Bullet.java#L17) | Projectile travel speed for the current simulation step. |
| [`private double maxSpeed`](../src/main/java/ProjectiesLogic/Bullet.java#L17) | Declared speed cap. The current update integrates acceleration without reading this field. |
| [`private double acceleration`](../src/main/java/ProjectiesLogic/Bullet.java#L18) | Change in projectile speed per second. |
| [`private double currentDegree`](../src/main/java/ProjectiesLogic/Bullet.java#L19) | Projectile travel heading in degrees. |
| [`private double angularVelocity`](../src/main/java/ProjectiesLogic/Bullet.java#L19) | Change in a projectile's travel heading in degrees per second. |
| [`private BulletType type`](../src/main/java/ProjectiesLogic/Bullet.java#L20) | Projectile kind supplying the sprite and its collision scale. |
| [`private double visualSpinSpeed`](../src/main/java/ProjectiesLogic/Bullet.java#L21) | Additional visual rotation rate in degrees per second. |
| [`private double lifetime`](../src/main/java/ProjectiesLogic/Bullet.java#L22) | Maximum projectile age in seconds before it deactivates. |
| [`private double age`](../src/main/java/ProjectiesLogic/Bullet.java#L22) | Time since activation, in seconds. |
| [`private double Size`](../src/main/java/ProjectiesLogic/Bullet.java#L23) | Displayed size of this sprite or effect, in pixels. |
| [`private double hitboxSize`](../src/main/java/ProjectiesLogic/Bullet.java#L24) | Projectile collision diameter computed from its sprite size and hitbox scale. |

#### `Bullet` Methods

| Method | Behavior or purpose |
| --- | --- |
| [`public Bullet()`](../src/main/java/ProjectiesLogic/Bullet.java#L26) | Creates an inactive projectile with default position, movement, and sprite state. |
| [`public void update(double dt)`](../src/main/java/ProjectiesLogic/Bullet.java#L43) | Advances velocity, heading, position, and lifetime by the time step. |
| [`public void reset(BulletType type, double visualSpinSpeed, double x, double y, double newSpeed, double newAngle, double newAcceleration, double newAngularVelocity, boolean isPlayer, double lifetime)`](../src/main/java/ProjectiesLogic/Bullet.java#L63) | Loads all position, movement, sprite, ownership, and lifetime data into a projectile for reuse. |
| [`public void render(GraphicsContext gc)`](../src/main/java/ProjectiesLogic/Bullet.java#L81) | Rotates and draws the active projectile; draws its debug collision circle when enabled. |
| [`public boolean isActive()`](../src/main/java/ProjectiesLogic/Bullet.java#L106) | Reports whether the object participates in updates and rendering. |
| [`public void setActive(boolean active)`](../src/main/java/ProjectiesLogic/Bullet.java#L110) | Updates whether the object participates in updates and rendering. |
| [`public double getX()`](../src/main/java/ProjectiesLogic/Bullet.java#L114) | Returns the current x coordinate. |
| [`public double getY()`](../src/main/java/ProjectiesLogic/Bullet.java#L118) | Returns the current y coordinate. |
| [`public double getHitboxSize()`](../src/main/java/ProjectiesLogic/Bullet.java#L122) | Returns the projectile collision diameter computed from its sprite size and hitbox scale. |

### BulletConfig

Sets projectile types, speed range, acceleration, angular velocity, lifetime, and aim mode. [Source](../src/main/java/ProjectiesLogic/BulletConfig.java#L8)

#### `BulletConfig` Fields

| Field | Behavior or purpose |
| --- | --- |
| [`private final List<BulletType> types`](../src/main/java/ProjectiesLogic/BulletConfig.java#L10) | List of eligible projectile sprite types for this configuration. |
| [`private final double visualSpinSpeed`](../src/main/java/ProjectiesLogic/BulletConfig.java#L11) | Additional visual rotation rate in degrees per second. |
| [`private final double minSpeed`](../src/main/java/ProjectiesLogic/BulletConfig.java#L13) | Lower bound of the initial speed range. |
| [`private final double maxSpeed`](../src/main/java/ProjectiesLogic/BulletConfig.java#L14) | Upper bound of the initial speed range. |
| [`private final double acceleration`](../src/main/java/ProjectiesLogic/BulletConfig.java#L16) | Change in projectile speed per second. |
| [`private final double angularVelocity`](../src/main/java/ProjectiesLogic/BulletConfig.java#L17) | Change in a projectile's travel heading in degrees per second. |
| [`private final double lifetime`](../src/main/java/ProjectiesLogic/BulletConfig.java#L19) | Maximum projectile age in seconds before it deactivates. |
| [`private final boolean playerBullet`](../src/main/java/ProjectiesLogic/BulletConfig.java#L21) | Ownership flag copied to bullets created with this configuration. |
| [`private final boolean Lockon`](../src/main/java/ProjectiesLogic/BulletConfig.java#L22) | Whether a volley aims at Amy's current position before emission. |
| [`Random random`](../src/main/java/ProjectiesLogic/BulletConfig.java#L25) | Generator used to pick projectile properties within the configured ranges. |

#### `BulletConfig` Methods

| Method | Behavior or purpose |
| --- | --- |
| [`public BulletConfig(List<BulletType> types, double visualSpinSpeed, double minSpeed, double maxSpeed, double acceleration, double angularVelocity, double lifetime, boolean playerBullet, boolean lockON)`](../src/main/java/ProjectiesLogic/BulletConfig.java#L27) | Stores the supplied sprite choices, speed range, movement, visual spin, lifetime, ownership, and aim settings. |
| [`public List<BulletType> getTypes()`](../src/main/java/ProjectiesLogic/BulletConfig.java#L49) | Returns the list of eligible projectile sprite types for this configuration. |
| [`public BulletType getRandomType()`](../src/main/java/ProjectiesLogic/BulletConfig.java#L53) | Samples a type from the configured projectile sprite choices. |
| [`public double getRandomSpeed()`](../src/main/java/ProjectiesLogic/BulletConfig.java#L57) | Samples a speed from the configured range. |
| [`public double getAcceleration()`](../src/main/java/ProjectiesLogic/BulletConfig.java#L61) | Returns the change in projectile speed per second. |
| [`public double getAngularVelocity()`](../src/main/java/ProjectiesLogic/BulletConfig.java#L62) | Returns the change in a projectile's travel heading in degrees per second. |
| [`public double getLifetime()`](../src/main/java/ProjectiesLogic/BulletConfig.java#L63) | Returns the maximum projectile age in seconds before it deactivates. |
| [`public boolean isPlayerBullet()`](../src/main/java/ProjectiesLogic/BulletConfig.java#L64) | Reports the ownership flag copied to bullets created with this configuration. |
| [`public boolean isLockon()`](../src/main/java/ProjectiesLogic/BulletConfig.java#L65) | Reports whether a volley aims at Amy's current position before emission. |
| [`public double getVisualSpinSpeed()`](../src/main/java/ProjectiesLogic/BulletConfig.java#L66) | Returns the additional visual rotation rate in degrees per second. |

### BulletPattern

Specifies bullet count and angular spread for a volley. [Source](../src/main/java/ProjectiesLogic/BulletPattern.java#L3)

#### `BulletPattern` Fields

| Field | Behavior or purpose |
| --- | --- |
| [`private int bulletCount`](../src/main/java/ProjectiesLogic/BulletPattern.java#L5) | Number of projectiles in one volley. |
| [`private double spreadAngle`](../src/main/java/ProjectiesLogic/BulletPattern.java#L6) | Total angular width of one volley in degrees. |

#### `BulletPattern` Methods

| Method | Behavior or purpose |
| --- | --- |
| [`public BulletPattern(int bulletCount, double spreadAngle)`](../src/main/java/ProjectiesLogic/BulletPattern.java#L8) | Stores the requested bullet count and angular spread. |
| [`public double getSpreadAngle()`](../src/main/java/ProjectiesLogic/BulletPattern.java#L15) | Returns the total angular width of one volley in degrees. |
| [`public int getBulletCount()`](../src/main/java/ProjectiesLogic/BulletPattern.java#L19) | Returns the number of projectiles in one volley. |

### BulletPool

Maintains active and free projectile collections so bullet objects can be reused. [Source](../src/main/java/ProjectiesLogic/BulletPool.java#L16)

#### `BulletPool` Fields

| Field | Behavior or purpose |
| --- | --- |
| [`private final ArrayList<Bullet> activeBullets`](../src/main/java/ProjectiesLogic/BulletPool.java#L18) | Projectiles tracked by the update loop, including inactive entries awaiting recycle. |
| [`private final Deque<Bullet> free`](../src/main/java/ProjectiesLogic/BulletPool.java#L19) | Pool entries available for reuse. |

#### `BulletPool` Methods

| Method | Behavior or purpose |
| --- | --- |
| [`public BulletPool(int capacity)`](../src/main/java/ProjectiesLogic/BulletPool.java#L21) | Preallocates the requested number of inactive bullets in the free pool. |
| [`public Bullet obtain()`](../src/main/java/ProjectiesLogic/BulletPool.java#L27) | Takes an available projectile or allocates one and adds it to the active list. |
| [`public void updateAll(double dt)`](../src/main/java/ProjectiesLogic/BulletPool.java#L41) | Updates live projectiles and recycles inactive ones with swap removal. |
| [`public void renderAll(GraphicsContext gc)`](../src/main/java/ProjectiesLogic/BulletPool.java#L73) | Draws projectiles that are still marked active. |
| [`public ArrayList<Bullet> getActiveBullets()`](../src/main/java/ProjectiesLogic/BulletPool.java#L81) | Returns the list of projectiles tracked by the pool, including inactive entries waiting to be recycled. |
| [`public Deque<Bullet> getFreeBullets()`](../src/main/java/ProjectiesLogic/BulletPool.java#L85) | Returns the deque of inactive bullets available for reuse. |
| [`public void clearAll()`](../src/main/java/ProjectiesLogic/BulletPool.java#L89) | Skips already-inactive entries, deactivates the remaining bullets, and creates flashes for eligible positions. |

### BulletSpawner

Schedules bursts, calculates angles, and initializes bullets from a pool. [Source](../src/main/java/ProjectiesLogic/BulletSpawner.java#L14)

#### `BulletSpawner` Fields

| Field | Behavior or purpose |
| --- | --- |
| [`private final BulletPool bulletPool`](../src/main/java/ProjectiesLogic/BulletSpawner.java#L17) | Pool shared by this entity or spawner when it emits projectiles. |
| [`private boolean isActive`](../src/main/java/ProjectiesLogic/BulletSpawner.java#L19) | Whether this emitter is processing its burst timer. |
| [`private double x`](../src/main/java/ProjectiesLogic/BulletSpawner.java#L20) | Horizontal Canvas coordinate of the object's center. |
| [`private double y`](../src/main/java/ProjectiesLogic/BulletSpawner.java#L20) | Vertical Canvas coordinate of the object's center. |
| [`private double baseAngle`](../src/main/java/ProjectiesLogic/BulletSpawner.java#L23) | Center heading of a volley in degrees, measured clockwise from the right. |
| [`private double spinSpeed`](../src/main/java/ProjectiesLogic/BulletSpawner.java#L24) | Rate of change of the emitter's center angle in degrees per second. |
| [`private double spawnRandomAngle`](../src/main/java/ProjectiesLogic/BulletSpawner.java#L26) | Maximum random angle offset added in either direction to a projectile. |
| [`private BulletPattern bPattern`](../src/main/java/ProjectiesLogic/BulletSpawner.java#L29) | Volley shape, including number of bullets and their angular spread. |
| [`private BulletConfig bConfig`](../src/main/java/ProjectiesLogic/BulletSpawner.java#L32) | Projectile settings used to initialize each bullet. |
| [`private double burstInterval`](../src/main/java/ProjectiesLogic/BulletSpawner.java#L35) | Seconds between volleys within a burst. |
| [`private int shotsPerBurst`](../src/main/java/ProjectiesLogic/BulletSpawner.java#L36) | Number of volleys to emit before entering cooldown. |
| [`private double cooldownTime`](../src/main/java/ProjectiesLogic/BulletSpawner.java#L37) | Seconds between bursts after the current burst completes. |
| [`private double elapse`](../src/main/java/ProjectiesLogic/BulletSpawner.java#L38) | Accumulated time used to decide when the next volley or cooldown ends. |
| [`private int shotsFired`](../src/main/java/ProjectiesLogic/BulletSpawner.java#L41) | Number of volleys already emitted in the current burst. |
| [`private boolean inCooldown`](../src/main/java/ProjectiesLogic/BulletSpawner.java#L42) | Whether the spawner is waiting between bursts. |
| [`private SoundId soundId`](../src/main/java/ProjectiesLogic/BulletSpawner.java#L44) | Sound effect requested when the emitter creates a projectile. |

#### `BulletSpawner` Methods

| Method | Behavior or purpose |
| --- | --- |
| [`public BulletSpawner(BulletPool bulletPool, double x, double y, SpawnerConfig spawnerConfig, BulletConfig bConfig, BulletPattern bPattern)`](../src/main/java/ProjectiesLogic/BulletSpawner.java#L48) | Copies emission timing and angle settings, stores the pool and bullet configuration, and starts with the star-shot sound ID. |
| [`public void update(double dt)`](../src/main/java/ProjectiesLogic/BulletSpawner.java#L86) | Advances spin and cooldown or burst timers, then fires when the active emitter is due. |
| [`private void fire()`](../src/main/java/ProjectiesLogic/BulletSpawner.java#L114) | Computes the shot angles and resets bullets obtained from the pool. |
| [`public void start()`](../src/main/java/ProjectiesLogic/BulletSpawner.java#L152) | Enables emission and resets burst counters if the spawner was inactive. |
| [`public void stop()`](../src/main/java/ProjectiesLogic/BulletSpawner.java#L161) | Disables emission. |
| [`public BulletConfig getbConfig()`](../src/main/java/ProjectiesLogic/BulletSpawner.java#L166) | Returns the projectile settings used to initialize each bullet. |
| [`public void setbConfig(BulletConfig bconfig)`](../src/main/java/ProjectiesLogic/BulletSpawner.java#L170) | Updates the projectile settings used to initialize each bullet. |
| [`public BulletPattern getbPattern()`](../src/main/java/ProjectiesLogic/BulletSpawner.java#L175) | Returns the volley shape, including number of bullets and their angular spread. |
| [`public void setbPattern(BulletPattern bulletPattern)`](../src/main/java/ProjectiesLogic/BulletSpawner.java#L179) | Updates the volley shape, including number of bullets and their angular spread. |
| [`public BulletPool getBulletPool()`](../src/main/java/ProjectiesLogic/BulletSpawner.java#L184) | Returns the pool shared by this entity or spawner when it emits projectiles. |
| [`public void setActive(boolean active)`](../src/main/java/ProjectiesLogic/BulletSpawner.java#L188) | Toggles the emitter activity flag without resetting its burst counters. |
| [`public boolean isActive()`](../src/main/java/ProjectiesLogic/BulletSpawner.java#L192) | Reports whether this emitter is processing its burst timer. |
| [`public void setX(double x)`](../src/main/java/ProjectiesLogic/BulletSpawner.java#L196) | Updates the current x coordinate. |
| [`public double getX()`](../src/main/java/ProjectiesLogic/BulletSpawner.java#L200) | Returns the current x coordinate. |
| [`public void setY(double y)`](../src/main/java/ProjectiesLogic/BulletSpawner.java#L204) | Updates the current y coordinate. |
| [`public double getY()`](../src/main/java/ProjectiesLogic/BulletSpawner.java#L208) | Returns the current y coordinate. |
| [`public void setBaseAngle(double baseAngle)`](../src/main/java/ProjectiesLogic/BulletSpawner.java#L212) | Updates the center heading of a volley in degrees, measured clockwise from the right. |
| [`public double getBaseAngle()`](../src/main/java/ProjectiesLogic/BulletSpawner.java#L216) | Returns the center heading of a volley in degrees, measured clockwise from the right. |
| [`public double getSpawnRandomAngle()`](../src/main/java/ProjectiesLogic/BulletSpawner.java#L220) | Returns the maximum random angle offset added in either direction to a projectile. |
| [`public void setSpawnRandomAngle(double spawnRandomAngle)`](../src/main/java/ProjectiesLogic/BulletSpawner.java#L224) | Updates the maximum random angle offset added in either direction to a projectile. |
| [`public void setSpinSpeed(double spinSpeed)`](../src/main/java/ProjectiesLogic/BulletSpawner.java#L228) | Updates the rate of change of the emitter's center angle in degrees per second. |
| [`public double getSpinSpeed()`](../src/main/java/ProjectiesLogic/BulletSpawner.java#L232) | Returns the rate of change of the emitter's center angle in degrees per second. |
| [`public void setBurstInterval(double burstInterval)`](../src/main/java/ProjectiesLogic/BulletSpawner.java#L236) | Updates the seconds between volleys within a burst. |
| [`public double getBurstInterval()`](../src/main/java/ProjectiesLogic/BulletSpawner.java#L240) | Returns the seconds between volleys within a burst. |
| [`public void setShotsPerBurst(int shotsPerBurst)`](../src/main/java/ProjectiesLogic/BulletSpawner.java#L244) | Updates the number of volleys to emit before entering cooldown. |
| [`public int getShotsFired()`](../src/main/java/ProjectiesLogic/BulletSpawner.java#L248) | Returns the number of volleys already emitted in the current burst. |
| [`public void setCooldownTime(double cooldownTime)`](../src/main/java/ProjectiesLogic/BulletSpawner.java#L252) | Updates the seconds between bursts after the current burst completes. |
| [`public double getCooldownTime()`](../src/main/java/ProjectiesLogic/BulletSpawner.java#L256) | Returns the seconds between bursts after the current burst completes. |
| [`public boolean isInCooldown()`](../src/main/java/ProjectiesLogic/BulletSpawner.java#L260) | Reports whether the spawner is waiting between bursts. |
| [`public double getElapse()`](../src/main/java/ProjectiesLogic/BulletSpawner.java#L264) | Returns the accumulated time used to decide when the next volley or cooldown ends. |
| [`public void setSoundId(SoundId soundId)`](../src/main/java/ProjectiesLogic/BulletSpawner.java#L268) | Updates the sound effect requested when the emitter creates a projectile. |

### SpawnerConfig

Provides a spawner's initial angle, angular randomness, spin, and burst timing. [Source](../src/main/java/ProjectiesLogic/SpawnerConfig.java#L3)

#### `SpawnerConfig` Fields

| Field | Behavior or purpose |
| --- | --- |
| [`private double baseAngle`](../src/main/java/ProjectiesLogic/SpawnerConfig.java#L4) | Center heading of a volley in degrees, measured clockwise from the right. |
| [`private double spinSpeed`](../src/main/java/ProjectiesLogic/SpawnerConfig.java#L5) | Rate of change of the emitter's center angle in degrees per second. |
| [`private double spawnRandomAngle`](../src/main/java/ProjectiesLogic/SpawnerConfig.java#L6) | Maximum random angle offset added in either direction to a projectile. |
| [`private double burstInterval`](../src/main/java/ProjectiesLogic/SpawnerConfig.java#L8) | Seconds between volleys within a burst. |
| [`private int shotsPerBurst`](../src/main/java/ProjectiesLogic/SpawnerConfig.java#L9) | Number of volleys to emit before entering cooldown. |
| [`private double cooldownTime`](../src/main/java/ProjectiesLogic/SpawnerConfig.java#L10) | Seconds between bursts after the current burst completes. |

#### `SpawnerConfig` Methods

| Method | Behavior or purpose |
| --- | --- |
| [`public SpawnerConfig(double baseAngle, double spinSpeed, double spawnRandomAngle, double burstInterval, int shotsPerBurst, double cooldownTime)`](../src/main/java/ProjectiesLogic/SpawnerConfig.java#L12) | Stores the supplied angle, spin, randomness, and burst timing settings. |
| [`public double getBaseAngle()`](../src/main/java/ProjectiesLogic/SpawnerConfig.java#L30) | Returns the center heading of a volley in degrees, measured clockwise from the right. |
| [`public double getSpawnRandomAngle()`](../src/main/java/ProjectiesLogic/SpawnerConfig.java#L34) | Returns the maximum random angle offset added in either direction to a projectile. |
| [`public double getCooldownTime()`](../src/main/java/ProjectiesLogic/SpawnerConfig.java#L38) | Returns the seconds between bursts after the current burst completes. |
| [`public double getSpinSpeed()`](../src/main/java/ProjectiesLogic/SpawnerConfig.java#L42) | Returns the rate of change of the emitter's center angle in degrees per second. |
| [`public int getShotsPerBurst()`](../src/main/java/ProjectiesLogic/SpawnerConfig.java#L46) | Returns the number of volleys to emit before entering cooldown. |
| [`public double getBurstInterval()`](../src/main/java/ProjectiesLogic/SpawnerConfig.java#L50) | Returns the seconds between volleys within a burst. |

## Package `PrefabPattern`

### BaseSpawner

Wraps a bullet emitter in an entity that can be positioned, rendered, and enabled independently. [Source](../src/main/java/PrefabPattern/BaseSpawner.java#L15)

#### `BaseSpawner` Fields

| Field | Behavior or purpose |
| --- | --- |
| [`protected Image sprite`](../src/main/java/PrefabPattern/BaseSpawner.java#L17) | Image used to draw the object. |
| [`protected final double visualSpinSpeed`](../src/main/java/PrefabPattern/BaseSpawner.java#L18) | Additional visual rotation rate in degrees per second. |
| [`protected boolean active`](../src/main/java/PrefabPattern/BaseSpawner.java#L20) | Whether the object participates in updates and rendering. |
| [`protected BulletSpawner bulletSpawner`](../src/main/java/PrefabPattern/BaseSpawner.java#L22) | Emitter that manages volley timing and obtains projectiles from a pool. |

#### `BaseSpawner` Methods

| Method | Behavior or purpose |
| --- | --- |
| [`public BaseSpawner(double x, double y, double visualSize, double hitboxPercentage, BulletPool bulletPool, boolean canHit, Image sprite, double visualSpinSpeed, BulletConfig bulletConfig, BulletPattern bulletPattern, SpawnerConfig spawnerConfig)`](../src/main/java/PrefabPattern/BaseSpawner.java#L24) | Initializes the entity and creates its emitter using the supplied projectile, volley, and timing settings. |
| [`public void update(double dt)`](../src/main/java/PrefabPattern/BaseSpawner.java#L46) | Advances the wrapped emitter while this object is active. |
| [`public void render(GraphicsContext gc)`](../src/main/java/PrefabPattern/BaseSpawner.java#L53) | Draws the enabled object's sprite and optional hitbox using its configured rotation. |
| [`private void moveLogic(double dt)`](../src/main/java/PrefabPattern/BaseSpawner.java#L80) | Empty base-class method. Moving spawners implement their own movement. |
| [`public void StopSpawn()`](../src/main/java/PrefabPattern/BaseSpawner.java#L84) | Stops projectile emission through the underlying emitter. |
| [`public void StartSpawn()`](../src/main/java/PrefabPattern/BaseSpawner.java#L89) | Starts emission from the underlying BulletSpawner. |
| [`public void StartObject()`](../src/main/java/PrefabPattern/BaseSpawner.java#L94) | Enables the emitter entity. |
| [`public void StopObject()`](../src/main/java/PrefabPattern/BaseSpawner.java#L101) | Stops emission, deactivates the entity, and flashes it if it was visible. |
| [`public BulletSpawner getBulletSpawner()`](../src/main/java/PrefabPattern/BaseSpawner.java#L109) | Provides access to the wrapped emitter for attack scripting. |
| [`public void setX(double x)`](../src/main/java/PrefabPattern/BaseSpawner.java#L114) | Updates both the entity and wrapped emitter x coordinates. |
| [`public void setY(double y)`](../src/main/java/PrefabPattern/BaseSpawner.java#L119) | Updates both the entity and wrapped emitter y coordinates. |
| [`public boolean isActive()`](../src/main/java/PrefabPattern/BaseSpawner.java#L124) | Reports whether the object participates in updates and rendering. |

### BounceSpawner

Moves an emitter and reverses velocity at an arena boundary. [Source](../src/main/java/PrefabPattern/BounceSpawner.java#L14)

#### `BounceSpawner` Fields

| Field | Behavior or purpose |
| --- | --- |
| [`private double vx`](../src/main/java/PrefabPattern/BounceSpawner.java#L16) | Horizontal velocity component used to move the object. |
| [`private double vy`](../src/main/java/PrefabPattern/BounceSpawner.java#L17) | Vertical velocity component used to move the object. |
| [`private double Startx`](../src/main/java/PrefabPattern/BounceSpawner.java#L19) | Horizontal position saved for a bounce-emitter reset. |
| [`private double Starty`](../src/main/java/PrefabPattern/BounceSpawner.java#L20) | Vertical position saved for a bounce-emitter reset. |
| [`private double Startvy`](../src/main/java/PrefabPattern/BounceSpawner.java#L22) | Vertical velocity captured for a motion reset. |
| [`private double Startvx`](../src/main/java/PrefabPattern/BounceSpawner.java#L23) | Horizontal velocity captured for a motion reset. |

#### `BounceSpawner` Methods

| Method | Behavior or purpose |
| --- | --- |
| [`public BounceSpawner(double x, double y, double visualSize, double hitboxPercentage, BulletPool bulletPool, boolean canHit, Image sprite, double visualSpinSpeed, BulletConfig bulletConfig, BulletPattern bulletPattern, SpawnerConfig spawnerConfig, double vx, double vy)`](../src/main/java/PrefabPattern/BounceSpawner.java#L25) | Creates a bouncing emitter and saves its original position and velocity for resets. |
| [`public BounceSpawner(double x, double y, double visualSize, double hitboxPercentage, BulletPool bulletPool, boolean canHit, Image sprite, double visualSpinSpeed, BulletConfig bulletConfig, BulletPattern bulletPattern, SpawnerConfig spawnerConfig, double Speed)`](../src/main/java/PrefabPattern/BounceSpawner.java#L51) | Creates a bouncing emitter and saves its original position and velocity for resets. |
| [`public void update(double dt)`](../src/main/java/PrefabPattern/BounceSpawner.java#L77) | Updates the enabled emitter, then applies its movement rule to the emitter origin. |
| [`public void render(GraphicsContext gc)`](../src/main/java/PrefabPattern/BounceSpawner.java#L83) | Delegates sprite and collision-overlay drawing to BaseSpawner. |
| [`private void moveLogic(double dt)`](../src/main/java/PrefabPattern/BounceSpawner.java#L87) | Integrates velocity, clamps to the arena, and reverses only an outward velocity component that crossed an edge. Updates the emitter origin and plays a bounce sound when needed. |
| [`public void ResetMove()`](../src/main/java/PrefabPattern/BounceSpawner.java#L112) | Restores the saved position and velocity and synchronizes the emitter origin. |

### BoundSpawner

Moves an emitter continuously and wraps it to the opposite side of the arena. [Source](../src/main/java/PrefabPattern/BoundSpawner.java#L11)

#### `BoundSpawner` Fields

| Field | Behavior or purpose |
| --- | --- |
| [`private double vx`](../src/main/java/PrefabPattern/BoundSpawner.java#L13) | Horizontal velocity component used to move the object. |
| [`private double vy`](../src/main/java/PrefabPattern/BoundSpawner.java#L14) | Vertical velocity component used to move the object. |
| [`private double Startx`](../src/main/java/PrefabPattern/BoundSpawner.java#L16) | Horizontal position saved for a wrapping-emitter reset. |
| [`private double Starty`](../src/main/java/PrefabPattern/BoundSpawner.java#L17) | Vertical position saved for a wrapping-emitter reset. |

#### `BoundSpawner` Methods

| Method | Behavior or purpose |
| --- | --- |
| [`public BoundSpawner(double x, double y, double visualSize, double hitboxPercentage, BulletPool bulletPool, boolean canHit, Image sprite, double visualSpinSpeed, BulletConfig bulletConfig, BulletPattern bulletPattern, SpawnerConfig spawnerConfig, double vx, double vy)`](../src/main/java/PrefabPattern/BoundSpawner.java#L19) | Creates an emitter that wraps at the arena edges and saves its starting position. |
| [`public void update(double dt)`](../src/main/java/PrefabPattern/BoundSpawner.java#L42) | Updates the enabled emitter, then applies its movement rule to the emitter origin. |
| [`public void render(GraphicsContext gc)`](../src/main/java/PrefabPattern/BoundSpawner.java#L48) | Delegates sprite and collision-overlay drawing to BaseSpawner. |
| [`private void moveLogic(double dt)`](../src/main/java/PrefabPattern/BoundSpawner.java#L52) | Moves by velocity and wraps the emitter to the opposite side when it crosses a boundary. |
| [`public void ResetMove()`](../src/main/java/PrefabPattern/BoundSpawner.java#L68) | Restores the saved position and synchronizes the emitter origin. |

### IResetMove

Declares the reset operation for moving spawners. [Source](../src/main/java/PrefabPattern/IResetMove.java#L3)

#### `IResetMove` Methods

| Method | Behavior or purpose |
| --- | --- |
| [`public void ResetMove()`](../src/main/java/PrefabPattern/IResetMove.java#L4) | Declares an operation that restores a moving emitter to its initial motion state. |

### SpeedSpawner

Moves an emitter until it exits the extended arena, then deactivates and resets it. [Source](../src/main/java/PrefabPattern/SpeedSpawner.java#L11)

#### `SpeedSpawner` Fields

| Field | Behavior or purpose |
| --- | --- |
| [`private double vx`](../src/main/java/PrefabPattern/SpeedSpawner.java#L12) | Horizontal velocity component used to move the object. |
| [`private double vy`](../src/main/java/PrefabPattern/SpeedSpawner.java#L13) | Vertical velocity component used to move the object. |
| [`private double Startx`](../src/main/java/PrefabPattern/SpeedSpawner.java#L15) | Horizontal position saved for an exit-and-reset emitter. |
| [`private double Starty`](../src/main/java/PrefabPattern/SpeedSpawner.java#L16) | Vertical position saved for an exit-and-reset emitter. |

#### `SpeedSpawner` Methods

| Method | Behavior or purpose |
| --- | --- |
| [`public SpeedSpawner(double x, double y, double visualSize, double hitboxPercentage, BulletPool bulletPool, boolean canHit, Image sprite, double visualSpinSpeed, BulletConfig bulletConfig, BulletPattern bulletPattern, SpawnerConfig spawnerConfig, double vx, double vy)`](../src/main/java/PrefabPattern/SpeedSpawner.java#L18) | Creates a moving emitter with a saved origin for reactivation after leaving the arena. |
| [`public void update(double dt)`](../src/main/java/PrefabPattern/SpeedSpawner.java#L41) | Updates the enabled emitter, then applies its movement rule to the emitter origin. |
| [`public void render(GraphicsContext gc)`](../src/main/java/PrefabPattern/SpeedSpawner.java#L47) | Delegates sprite and collision-overlay drawing to BaseSpawner. |
| [`private void moveLogic(double dt)`](../src/main/java/PrefabPattern/SpeedSpawner.java#L51) | Moves by velocity and deactivates and resets when the emitter leaves the extended arena. |
| [`public void ResetMove()`](../src/main/java/PrefabPattern/SpeedSpawner.java#L79) | Restores the saved position and synchronizes the emitter origin. |

## Package `System`

### CollisionSystem

Tests circular hitboxes and applies damage, score, invulnerability, and hit feedback. [Source](../src/main/java/System/CollisionSystem.java#L15)

#### `CollisionSystem` Fields

| Field | Behavior or purpose |
| --- | --- |
| [`private static final double INVULNERABILITY_TOLERANCE`](../src/main/java/System/CollisionSystem.java#L16) | Remaining invulnerability time at or below which Amy is eligible to take a hit. |

#### `CollisionSystem` Methods

| Method | Behavior or purpose |
| --- | --- |
| [`public static boolean checkCollisionCircle(double x1, double y1, double radius1, double x2, double y2, double radius2)`](../src/main/java/System/CollisionSystem.java#L18) | Compares squared center distance with the square of the combined radii. |
| [`public static void CheckPlayerHit(BulletPool bulletPool, Player player)`](../src/main/java/System/CollisionSystem.java#L33) | Applies one point of damage from a boss bullet when Amy is vulnerable. |
| [`public static void CheckBossHit(BulletPool bulletPool, Boss boss)`](../src/main/java/System/CollisionSystem.java#L59) | Processes player projectile hits and applies either normal or Ultimate damage and score. |
| [`public static void CheckPlayerHitObject(BaseSpawner baseSpawner, Player player)`](../src/main/java/System/CollisionSystem.java#L79) | Checks contact damage from an active spawner with collision enabled. |

### ParticleSystem

Reuses flash objects for projectile clears and other visual effects. [Source](../src/main/java/System/ParticleSystem.java#L18)

#### `ParticleSystem` Fields

| Field | Behavior or purpose |
| --- | --- |
| [`public static final ParticleSystem INSTANCE`](../src/main/java/System/ParticleSystem.java#L21) | Shared instance used by other game components. |
| [`private final ArrayList<Flash> active`](../src/main/java/System/ParticleSystem.java#L23) | List of flashes currently in use. |
| [`private final ArrayDeque<Flash> free`](../src/main/java/System/ParticleSystem.java#L24) | Pool entries available for reuse. |

#### `ParticleSystem` Methods

| Method | Behavior or purpose |
| --- | --- |
| [`public ParticleSystem(int capacity)`](../src/main/java/System/ParticleSystem.java#L26) | Preallocates the requested number of reusable flash objects. |
| [`public void update(double dt)`](../src/main/java/System/ParticleSystem.java#L32) | Advances existing flashes and recycles those whose lifetime has ended. |
| [`public void render(GraphicsContext gc)`](../src/main/java/System/ParticleSystem.java#L54) | Draws all active flashes using the supplied Canvas context. |
| [`public Flash obtain()`](../src/main/java/System/ParticleSystem.java#L63) | Reuses an available inactive flash or allocates a new one when needed, then tracks it in the active list. |
| [`public void flashCircle(double x, double y, double duration)`](../src/main/java/System/ParticleSystem.java#L77) | Sets up a circular flash at the given position. |
| [`public void flashCircle(double x, double y, double duration, int Size)`](../src/main/java/System/ParticleSystem.java#L83) | Sets up a circular flash at the given position. |
| [`public void resetParticleSystem()`](../src/main/java/System/ParticleSystem.java#L90) | Clears active flashes and returns them to the free pool. |

### ParticleSystem.Flash

[Source](../src/main/java/System/ParticleSystem.java#L98)

#### `ParticleSystem.Flash` Fields

| Field | Behavior or purpose |
| --- | --- |
| [`double x`](../src/main/java/System/ParticleSystem.java#L99) | Horizontal Canvas coordinate of the object's center. |
| [`double y`](../src/main/java/System/ParticleSystem.java#L99) | Vertical Canvas coordinate of the object's center. |
| [`double duration`](../src/main/java/System/ParticleSystem.java#L100) | Lifetime of a flash in seconds. |
| [`double age`](../src/main/java/System/ParticleSystem.java#L101) | Time since activation, in seconds. |
| [`boolean active`](../src/main/java/System/ParticleSystem.java#L102) | Whether the object participates in updates and rendering. |
| [`int Size`](../src/main/java/System/ParticleSystem.java#L103) | Displayed size of this sprite or effect, in pixels. |
| [`private Image sprite`](../src/main/java/System/ParticleSystem.java#L104) | Sprite cropped from HitTestSprite.png and scaled by the flash envelope. |

#### `ParticleSystem.Flash` Methods

| Method | Behavior or purpose |
| --- | --- |
| [`void reset(double x, double y, double duration, int Size)`](../src/main/java/System/ParticleSystem.java#L106) | Sets the flash position, duration, and size, resets its age, and activates it. |
| [`void update(double dt)`](../src/main/java/System/ParticleSystem.java#L115) | Increments the flash age and deactivates it at the end of its lifetime. |
| [`boolean isFinished()`](../src/main/java/System/ParticleSystem.java#L125) | Reports whether the flash has reached its configured lifetime. |
| [`void render(GraphicsContext gc)`](../src/main/java/System/ParticleSystem.java#L129) | Draws the centered flash sprite at the size given by the current envelope. |
| [`private double flashEnvelope(double age, double attack, double duration)`](../src/main/java/System/ParticleSystem.java#L147) | Calculates a short linear rise followed by a quadratic decay. |

### ScreenShake

Tracks a short-lived camera offset for combat feedback. [Source](../src/main/java/System/ScreenShake.java#L3)

#### `ScreenShake` Fields

| Field | Behavior or purpose |
| --- | --- |
| [`private double elapsed`](../src/main/java/System/ScreenShake.java#L4) | Elapsed time for this component, in seconds. |
| [`private double remaining`](../src/main/java/System/ScreenShake.java#L5) | Seconds remaining in the active shake. |
| [`private double duration`](../src/main/java/System/ScreenShake.java#L6) | Original duration used to normalize the shake's decay. |
| [`private double strength`](../src/main/java/System/ScreenShake.java#L7) | Maximum amplitude used to calculate the screen shake offset. |

#### `ScreenShake` Methods

| Method | Behavior or purpose |
| --- | --- |
| [`public void trigger(double duration, double strength)`](../src/main/java/System/ScreenShake.java#L9) | Starts a shake with the requested duration and strength. |
| [`public void update(double dt)`](../src/main/java/System/ScreenShake.java#L16) | Advances elapsed time and counts down the remaining shake time. |
| [`public double getX()`](../src/main/java/System/ScreenShake.java#L23) | Computes the horizontal sine-wave offset scaled by the remaining effect. |
| [`public double getY()`](../src/main/java/System/ScreenShake.java#L29) | Computes a separate vertical sine-wave offset scaled by the remaining effect. |

## Package `UI`

See the [game screenshots and original PNGs](UI/README.md) for the screens and visual assets used by these classes.

### BackGround

Updates and draws the arena background. [Source](../src/main/java/UI/BackGround.java#L9)

#### `BackGround` Fields

| Field | Behavior or purpose |
| --- | --- |
| [`private final double width`](../src/main/java/UI/BackGround.java#L11) | Width used when drawing the background layers. |
| [`private final double height`](../src/main/java/UI/BackGround.java#L12) | Height used to draw and wrap the background layers. |
| [`private final Image Stars1`](../src/main/java/UI/BackGround.java#L14) | First vertical tile for star layer 1. |
| [`private final Image Stars2`](../src/main/java/UI/BackGround.java#L15) | Second vertical tile for star layer 1. |
| [`private final Image Stars3`](../src/main/java/UI/BackGround.java#L17) | First vertical tile for star layer 2. |
| [`private final Image Stars4`](../src/main/java/UI/BackGround.java#L18) | Second vertical tile for star layer 2. |
| [`private final Image Stars5`](../src/main/java/UI/BackGround.java#L20) | First vertical tile for star layer 3. |
| [`private final Image Stars6`](../src/main/java/UI/BackGround.java#L21) | Second vertical tile for star layer 3. |
| [`private final Image Stars7`](../src/main/java/UI/BackGround.java#L23) | First vertical tile for star layer 4. |
| [`private final Image Stars8`](../src/main/java/UI/BackGround.java#L24) | Second vertical tile for star layer 4. |
| [`private final Image bgOverlay`](../src/main/java/UI/BackGround.java#L26) | Galaxy texture blended over the scrolling star layers. |
| [`private double offsetY1`](../src/main/java/UI/BackGround.java#L27) | Current vertical scroll offset of star layer 1. |
| [`private double offsetY2`](../src/main/java/UI/BackGround.java#L28) | Current vertical scroll offset of star layer 2. |
| [`private double offsetY3`](../src/main/java/UI/BackGround.java#L29) | Current vertical scroll offset of star layer 3. |
| [`private double offsetY4`](../src/main/java/UI/BackGround.java#L30) | Current vertical scroll offset of star layer 4. |

#### `BackGround` Methods

| Method | Behavior or purpose |
| --- | --- |
| [`public void update(double dt)`](../src/main/java/UI/BackGround.java#L32) | Advances the four star-layer offsets and wraps each offset by the background height. |
| [`public void render(GraphicsContext gc)`](../src/main/java/UI/BackGround.java#L47) | Draws two tiled copies of each star layer and blends the galaxy texture over them. |

### Border

Draws black strips outside the central play area. [Source](../src/main/java/UI/Border.java#L6)

#### `Border` Methods

| Method | Behavior or purpose |
| --- | --- |
| [`public void render(GraphicsContext gc)`](../src/main/java/UI/Border.java#L7) | Draws the left and right black strips outside the center arena. |

### CharacterScroller

Animates a portrait overlay for Amy's Ultimate and Constella's last attack. [Source](../src/main/java/UI/CharacterScroller.java#L6)

#### `CharacterScroller` Fields

| Field | Behavior or purpose |
| --- | --- |
| [`public static CharacterScroller INSTANCE`](../src/main/java/UI/CharacterScroller.java#L8) | Shared scroller used by the Ultimate and the boss's last attack. |
| [`private boolean Active`](../src/main/java/UI/CharacterScroller.java#L10) | Whether the portrait should advance and draw. |
| [`private double elapsed`](../src/main/java/UI/CharacterScroller.java#L11) | Seconds since the current portrait animation began. |
| [`private double duration`](../src/main/java/UI/CharacterScroller.java#L12) | Total portrait animation time, two seconds. |
| [`private final Image AmyImage`](../src/main/java/UI/CharacterScroller.java#L14) | Portrait selected for Amy's Ultimate. |
| [`private final Image ConstellaImage`](../src/main/java/UI/CharacterScroller.java#L15) | Portrait selected for Constella's last attack. |
| [`private Image currentImage`](../src/main/java/UI/CharacterScroller.java#L16) | Portrait chosen for the current playback. |
| [`private double xPos`](../src/main/java/UI/CharacterScroller.java#L17) | Fixed horizontal draw position for the current portrait. |
| [`private double yPos`](../src/main/java/UI/CharacterScroller.java#L18) | Vertical draw position, advanced as the portrait scrolls. |

#### `CharacterScroller` Methods

| Method | Behavior or purpose |
| --- | --- |
| [`public CharacterScroller()`](../src/main/java/UI/CharacterScroller.java#L20) | Initializes playback as inactive and registers the shared instance. |
| [`public void play(ScrollerType scrollerType)`](../src/main/java/UI/CharacterScroller.java#L27) | Selects the requested portrait, resets its coordinates and elapsed time, and enables playback. |
| [`public void render(GraphicsContext gc)`](../src/main/java/UI/CharacterScroller.java#L34) | Draws the active portrait with opacity derived from the shared fade curve. |
| [`public void update(double dt)`](../src/main/java/UI/CharacterScroller.java#L43) | Moves the active portrait downward at 150 pixels per second and stops after its duration. |

### GameFinishScreen

Draws the common result panel with score, time, and controls. [Source](../src/main/java/UI/GameFinishScreen.java#L16)

#### `GameFinishScreen` Fields

| Field | Behavior or purpose |
| --- | --- |
| [`public static GameFinishScreen INSTANCE`](../src/main/java/UI/GameFinishScreen.java#L17) | Shared instance used by other game components. |
| [`private double elapsed`](../src/main/java/UI/GameFinishScreen.java#L18) | Elapsed time for this component, in seconds. |
| [`private boolean start`](../src/main/java/UI/GameFinishScreen.java#L19) | Whether the result panel animation has been triggered. |
| [`private Font Bigfont`](../src/main/java/UI/GameFinishScreen.java#L20) | Font for the largest text in this screen or HUD element. |
| [`private Font Smallfont`](../src/main/java/UI/GameFinishScreen.java#L21) | Font for secondary HUD or result panel text. |
| [`private Font Tinyfont`](../src/main/java/UI/GameFinishScreen.java#L22) | Font for the smallest result-screen instructions. |
| [`private Image GameWin`](../src/main/java/UI/GameFinishScreen.java#L24) | Image used in the victory result panel. |

#### `GameFinishScreen` Methods

| Method | Behavior or purpose |
| --- | --- |
| [`public void reset()`](../src/main/java/UI/GameFinishScreen.java#L26) | Resets result panel progress and clears its start flag. |
| [`public void update(double dt)`](../src/main/java/UI/GameFinishScreen.java#L31) | Advances the result panel animation after it has been started. |
| [`public void start()`](../src/main/java/UI/GameFinishScreen.java#L36) | Enables the result panel animation. |
| [`public void render(GraphicsContext gc)`](../src/main/java/UI/GameFinishScreen.java#L40) | Draws the animated result panel with the current score, time, and state-specific key prompts. |

### GameOverScreen

Runs the game over presentation and starts the shared result panel. [Source](../src/main/java/UI/GameOverScreen.java#L12)

#### `GameOverScreen` Fields

| Field | Behavior or purpose |
| --- | --- |
| [`private double elapsed`](../src/main/java/UI/GameOverScreen.java#L13) | Elapsed time for this component, in seconds. |
| [`private boolean Songplayed`](../src/main/java/UI/GameOverScreen.java#L14) | Whether the result track and result panel have already been started. |
| [`private Image sprite`](../src/main/java/UI/GameOverScreen.java#L15) | Amy's defeat sprite drawn at her final combat position. |

#### `GameOverScreen` Methods

| Method | Behavior or purpose |
| --- | --- |
| [`public GameOverScreen()`](../src/main/java/UI/GameOverScreen.java#L17) | Initializes the defeat sequence timer. |
| [`public void render(GraphicsContext gc)`](../src/main/java/UI/GameOverScreen.java#L20) | Clears the Canvas to black and draws Amy's defeat sprite at her final position. |
| [`public void update(double dt)`](../src/main/java/UI/GameOverScreen.java#L30) | Advances the defeat timer and checks whether to start the result sequence. |
| [`public void updateLogic(double dt)`](../src/main/java/UI/GameOverScreen.java#L36) | After three seconds, starts the defeat music and result panel and enables the result keys. |
| [`public void reset()`](../src/main/java/UI/GameOverScreen.java#L45) | Clears the timer and music flag before the next defeat. |

### GameStatUI

Draws score and time beside the arena and a short controls guide on the opposite side. [Source](../src/main/java/UI/GameStatUI.java#L12)

#### `GameStatUI` Fields

| Field | Behavior or purpose |
| --- | --- |
| [`private Font Bigfont`](../src/main/java/UI/GameStatUI.java#L15) | Font for the largest text in this screen or HUD element. |
| [`private Font Smallfont`](../src/main/java/UI/GameStatUI.java#L16) | Font for secondary HUD or result panel text. |

#### `GameStatUI` Methods

| Method | Behavior or purpose |
| --- | --- |
| [`public void render(GraphicsContext gc)`](../src/main/java/UI/GameStatUI.java#L18) | Draws score and elapsed time at right and the movement, shoot, Focus, and Ultimate key guide at left. |

### GameWinScreen

Runs the victory presentation and enables exit from the result screen. [Source](../src/main/java/UI/GameWinScreen.java#L10)

#### `GameWinScreen` Fields

| Field | Behavior or purpose |
| --- | --- |
| [`public static GameWinScreen INSTANCE`](../src/main/java/UI/GameWinScreen.java#L11) | Shared instance used by other game components. |
| [`private double elapsed`](../src/main/java/UI/GameWinScreen.java#L12) | Elapsed time for this component, in seconds. |
| [`private boolean Songplayed`](../src/main/java/UI/GameWinScreen.java#L13) | Whether the result track and result panel have already been started. |

#### `GameWinScreen` Methods

| Method | Behavior or purpose |
| --- | --- |
| [`public GameWinScreen()`](../src/main/java/UI/GameWinScreen.java#L15) | Initializes the victory sequence timer. |
| [`public void render(GraphicsContext gc)`](../src/main/java/UI/GameWinScreen.java#L18) | Provides an empty victory drawing hook. GameFinishScreen draws the shared result panel. |
| [`public void update(double dt)`](../src/main/java/UI/GameWinScreen.java#L21) | Advances the victory timer and checks whether to start the result sequence. |
| [`public void updateLogic(double dt)`](../src/main/java/UI/GameWinScreen.java#L27) | After three seconds, starts victory music and the result panel and enables return to title. |
| [`public void reset()`](../src/main/java/UI/GameWinScreen.java#L36) | Clears the timer and music flag before the next victory. |

### Healthbar

Renders Constella's health above the arena and Amy's health in the HUD. [Source](../src/main/java/UI/Healthbar.java#L11)

#### `Healthbar` Fields

| Field | Behavior or purpose |
| --- | --- |
| [`private Image hpBar`](../src/main/java/UI/Healthbar.java#L13) | Health-fill image cropped to Amy's current HP fraction. |
| [`private Image hpBarBorder`](../src/main/java/UI/Healthbar.java#L14) | Frame image drawn over Amy's health bar. |

#### `Healthbar` Methods

| Method | Behavior or purpose |
| --- | --- |
| [`public void render(GraphicsContext gc)`](../src/main/java/UI/Healthbar.java#L15) | Draws the boss HP line and crops Amy's health-fill image to her remaining HP. |

### MainMenu

Draws the title and pulsing start prompt, plays the menu theme, and resets for a fresh visit. [Source](../src/main/java/UI/MainMenu.java#L16)

#### `MainMenu` Fields

| Field | Behavior or purpose |
| --- | --- |
| [`private boolean SongPlayed`](../src/main/java/UI/MainMenu.java#L19) | Tracks whether the menu theme was started on this visit. |
| [`private Font Bigfont`](../src/main/java/UI/MainMenu.java#L20) | Font used by the title. |
| [`private Font Midfont`](../src/main/java/UI/MainMenu.java#L21) | Font used by the animated start prompt. |
| [`private Image EdgeGradient`](../src/main/java/UI/MainMenu.java#L22) | Gradient sprite blended over the title screen. |
| [`private double elapsed`](../src/main/java/UI/MainMenu.java#L24) | Time that drives the prompt motion and gradient opacity. |

#### `MainMenu` Methods

| Method | Behavior or purpose |
| --- | --- |
| [`public void update(double dt)`](../src/main/java/UI/MainMenu.java#L26) | Starts menu music on the first tick and advances the title animation clock. |
| [`public MainMenu()`](../src/main/java/UI/MainMenu.java#L34) | Starts with a zero timer and the menu theme ready to play. |
| [`public void render(GraphicsContext gc)`](../src/main/java/UI/MainMenu.java#L39) | Draws the title, moving Z prompt, and pulsing edge gradient on the black background. |
| [`public void reset()`](../src/main/java/UI/MainMenu.java#L57) | Clears the theme flag and animation clock for a fresh title visit. |

### ScreenFade

Renders the overlay that follows the game transition timer. [Source](../src/main/java/UI/ScreenFade.java#L10)

#### `ScreenFade` Methods

| Method | Behavior or purpose |
| --- | --- |
| [`public void render(GraphicsContext gc)`](../src/main/java/UI/ScreenFade.java#L11) | Draws a black overlay with opacity driven by the current transition time. |

### ScrollerType

Selects which character portrait appears in the scroller. [Source](../src/main/java/UI/ScrollerType.java#L3)

#### `ScrollerType` Fields

| Field | Behavior or purpose |
| --- | --- |
| [`public static final ScrollerType AMY`](../src/main/java/UI/ScrollerType.java#L4) | Selects Amy's portrait for the Ultimate activation. |
| [`public static final ScrollerType CONSTELLA`](../src/main/java/UI/ScrollerType.java#L5) | Selects Constella's portrait for the final attack. |

### UltimateBar

Charges and drains Amy's Ultimate, renders its concert effects, and triggers Amy's portrait. [Source](../src/main/java/UI/UltimateBar.java#L20)

#### `UltimateBar` Fields

| Field | Behavior or purpose |
| --- | --- |
| [`public static UltimateBar Instance`](../src/main/java/UI/UltimateBar.java#L21) | Shared instance used by other game components. |
| [`private static final double MAX_ENERGY`](../src/main/java/UI/UltimateBar.java#L23) | Charge required to activate Ultimate, 60 energy. |
| [`private static final double DURATION`](../src/main/java/UI/UltimateBar.java#L24) | Duration in seconds before Ultimate ends. |
| [`private static final double CHARGE_PER_SECOND`](../src/main/java/UI/UltimateBar.java#L25) | Charge gained each second while inactive, from Settings.PLAYERULTGAIN. |
| [`private double energy`](../src/main/java/UI/UltimateBar.java#L27) | Current Ultimate charge, filled while inactive and drained by active elapsed time. |
| [`private double elapsed`](../src/main/java/UI/UltimateBar.java#L28) | Seconds since Ultimate was activated. |
| [`private boolean active`](../src/main/java/UI/UltimateBar.java#L29) | Whether Amy's Ultimate effects and combat modifiers are active. |
| [`private Image[] UltAnimation`](../src/main/java/UI/UltimateBar.java#L32) | The sixty glow-stick frames drawn during Ultimate. |
| [`private Image UltBar`](../src/main/java/UI/UltimateBar.java#L33) | Fill image cropped to the current Ultimate energy fraction. |
| [`private Image UltBarBorder`](../src/main/java/UI/UltimateBar.java#L34) | Frame drawn around the Ultimate gauge fill. |
| [`private Image UltBarDetail`](../src/main/java/UI/UltimateBar.java#L35) | Decorative layer drawn over the Ultimate gauge. |
| [`private Image UltBarText`](../src/main/java/UI/UltimateBar.java#L36) | Prompt rendered while Ultimate charge is full. |
| [`private Image UltDetail1`](../src/main/java/UI/UltimateBar.java#L37) | Concert artwork drawn above the arena while Ultimate is active. |
| [`private Image EdgeGradient`](../src/main/java/UI/UltimateBar.java#L41) | Image drawn at the edges of the screen during Ultimate. |
| [`private int spriteIndex`](../src/main/java/UI/UltimateBar.java#L50) | Index of the active animation frame. |
| [`private int spriteCounter`](../src/main/java/UI/UltimateBar.java#L51) | Counts rendered frames until the next animation frame. |
| [`private int animationSpeed`](../src/main/java/UI/UltimateBar.java#L52) | Number of render calls between sprite frame changes. |

#### `UltimateBar` Methods

| Method | Behavior or purpose |
| --- | --- |
| [`public UltimateBar()`](../src/main/java/UI/UltimateBar.java#L56) | Registers the shared gauge and loads the sixty glow-stick animation frames. |
| [`public void update(double dt)`](../src/main/java/UI/UltimateBar.java#L66) | Recharges Ultimate while inactive. During activation it drains charge over 30 seconds, then restores the boss theme if play continues. |
| [`public void render(GraphicsContext gc)`](../src/main/java/UI/UltimateBar.java#L85) | Draws the gauge and, while Ultimate is active, draws the concert art and glow-stick effects. |
| [`public void playULTIMATE()`](../src/main/java/UI/UltimateBar.java#L118) | Activates only during play when charge is full, switches music, clears boss bullets, plays Amy's portrait, and triggers an activation effect. |
| [`public void resetUltBar()`](../src/main/java/UI/UltimateBar.java#L132) | Clears energy, activation time, and active state for a new run. |
| [`public boolean isInUltimate()`](../src/main/java/UI/UltimateBar.java#L139) | Reports whether the Ultimate effect and combat modifiers are active. |
| [`private void barRender(GraphicsContext gc)`](../src/main/java/UI/UltimateBar.java#L143) | Draws the gauge fill, border, detail overlay, and full-charge prompt. |

## Package `SpriteLoader`

### BulletType

Associates projectile types with their sprite and hitbox settings. [Source](../src/main/java/SpriteLoader/BulletType.java#L7)

#### `BulletType` Fields

| Field | Behavior or purpose |
| --- | --- |
| [`public static final BulletType ENEMY_ORB1`](../src/main/java/SpriteLoader/BulletType.java#L9) | Enemy orb variant 1. Uses the 16 px cell at column 0, row 0, with a 0.3 hitbox scale. |
| [`public static final BulletType ENEMY_ORB2`](../src/main/java/SpriteLoader/BulletType.java#L10) | Enemy orb variant 2. Uses the 16 px cell at column 1, row 0, with a 0.3 hitbox scale. |
| [`public static final BulletType ENEMY_ORB3`](../src/main/java/SpriteLoader/BulletType.java#L11) | Enemy orb variant 3. Uses the 16 px cell at column 2, row 0, with a 0.3 hitbox scale. |
| [`public static final BulletType ENEMY_ORB4`](../src/main/java/SpriteLoader/BulletType.java#L12) | Enemy orb variant 4. Uses the 16 px cell at column 3, row 0, with a 0.3 hitbox scale. |
| [`public static final BulletType ENEMY_ORB5`](../src/main/java/SpriteLoader/BulletType.java#L13) | Enemy orb variant 5. Uses the 16 px cell at column 4, row 0, with a 0.3 hitbox scale. |
| [`public static final BulletType ENEMY_ORB6`](../src/main/java/SpriteLoader/BulletType.java#L14) | Enemy orb variant 6. Uses the 16 px cell at column 5, row 0, with a 0.3 hitbox scale. |
| [`public static final BulletType ENEMY_ORB7`](../src/main/java/SpriteLoader/BulletType.java#L15) | Enemy orb variant 7. Uses the 16 px cell at column 6, row 0, with a 0.3 hitbox scale. |
| [`public static final BulletType ENEMY_ORB8`](../src/main/java/SpriteLoader/BulletType.java#L16) | Enemy orb variant 8. Uses the 16 px cell at column 7, row 0, with a 0.3 hitbox scale. |
| [`public static final BulletType ENEMY_ORB9`](../src/main/java/SpriteLoader/BulletType.java#L17) | Enemy orb variant 9. Uses the 16 px cell at column 8, row 0, with a 0.3 hitbox scale. |
| [`public static final BulletType ENEMY_ORB10`](../src/main/java/SpriteLoader/BulletType.java#L18) | Enemy orb variant 10. Uses the 16 px cell at column 9, row 0, with a 0.3 hitbox scale. |
| [`public static final BulletType ENEMY_ORB11`](../src/main/java/SpriteLoader/BulletType.java#L19) | Enemy orb variant 11. Uses the 16 px cell at column 10, row 0, with a 0.3 hitbox scale. |
| [`public static final BulletType ENEMY_ORB12`](../src/main/java/SpriteLoader/BulletType.java#L20) | Enemy orb variant 12. Uses the 16 px cell at column 11, row 0, with a 0.3 hitbox scale. |
| [`public static final BulletType ENEMY_ORB13`](../src/main/java/SpriteLoader/BulletType.java#L21) | Enemy orb variant 13. Uses the 16 px cell at column 12, row 0, with a 0.3 hitbox scale. |
| [`public static final BulletType ENEMY_ORB14`](../src/main/java/SpriteLoader/BulletType.java#L22) | Enemy orb variant 14. Uses the 16 px cell at column 13, row 0, with a 0.3 hitbox scale. |
| [`public static final BulletType ENEMY_ORB15`](../src/main/java/SpriteLoader/BulletType.java#L23) | Enemy orb variant 15. Uses the 16 px cell at column 14, row 0, with a 0.3 hitbox scale. |
| [`public static final BulletType ENEMY_HORB1`](../src/main/java/SpriteLoader/BulletType.java#L24) | Enemy hollow orb variant 1. Uses the 16 px cell at column 0, row 1, with a 0.3 hitbox scale. |
| [`public static final BulletType ENEMY_HORB2`](../src/main/java/SpriteLoader/BulletType.java#L25) | Enemy hollow orb variant 2. Uses the 16 px cell at column 1, row 1, with a 0.3 hitbox scale. |
| [`public static final BulletType ENEMY_HORB3`](../src/main/java/SpriteLoader/BulletType.java#L26) | Enemy hollow orb variant 3. Uses the 16 px cell at column 2, row 1, with a 0.3 hitbox scale. |
| [`public static final BulletType ENEMY_HORB4`](../src/main/java/SpriteLoader/BulletType.java#L27) | Enemy hollow orb variant 4. Uses the 16 px cell at column 3, row 1, with a 0.3 hitbox scale. |
| [`public static final BulletType ENEMY_HORB5`](../src/main/java/SpriteLoader/BulletType.java#L28) | Enemy hollow orb variant 5. Uses the 16 px cell at column 4, row 1, with a 0.3 hitbox scale. |
| [`public static final BulletType ENEMY_HORB6`](../src/main/java/SpriteLoader/BulletType.java#L29) | Enemy hollow orb variant 6. Uses the 16 px cell at column 5, row 1, with a 0.3 hitbox scale. |
| [`public static final BulletType ENEMY_HORB7`](../src/main/java/SpriteLoader/BulletType.java#L30) | Enemy hollow orb variant 7. Uses the 16 px cell at column 6, row 1, with a 0.3 hitbox scale. |
| [`public static final BulletType ENEMY_HORB8`](../src/main/java/SpriteLoader/BulletType.java#L31) | Enemy hollow orb variant 8. Uses the 16 px cell at column 7, row 1, with a 0.3 hitbox scale. |
| [`public static final BulletType ENEMY_HORB9`](../src/main/java/SpriteLoader/BulletType.java#L32) | Enemy hollow orb variant 9. Uses the 16 px cell at column 8, row 1, with a 0.3 hitbox scale. |
| [`public static final BulletType ENEMY_HORB10`](../src/main/java/SpriteLoader/BulletType.java#L33) | Enemy hollow orb variant 10. Uses the 16 px cell at column 9, row 1, with a 0.3 hitbox scale. |
| [`public static final BulletType ENEMY_HORB11`](../src/main/java/SpriteLoader/BulletType.java#L34) | Enemy hollow orb variant 11. Uses the 16 px cell at column 10, row 1, with a 0.3 hitbox scale. |
| [`public static final BulletType ENEMY_HORB12`](../src/main/java/SpriteLoader/BulletType.java#L35) | Enemy hollow orb variant 12. Uses the 16 px cell at column 11, row 1, with a 0.3 hitbox scale. |
| [`public static final BulletType ENEMY_HORB13`](../src/main/java/SpriteLoader/BulletType.java#L36) | Enemy hollow orb variant 13. Uses the 16 px cell at column 12, row 1, with a 0.3 hitbox scale. |
| [`public static final BulletType ENEMY_HORB14`](../src/main/java/SpriteLoader/BulletType.java#L37) | Enemy hollow orb variant 14. Uses the 16 px cell at column 13, row 1, with a 0.3 hitbox scale. |
| [`public static final BulletType ENEMY_HORB15`](../src/main/java/SpriteLoader/BulletType.java#L38) | Enemy hollow orb variant 15. Uses the 16 px cell at column 14, row 1, with a 0.3 hitbox scale. |
| [`public static final BulletType ENEMY_Bullet1`](../src/main/java/SpriteLoader/BulletType.java#L39) | Enemy bullet variant 1. Uses the 16 px cell at column 0, row 2, with a 0.3 hitbox scale. |
| [`public static final BulletType ENEMY_Bullet2`](../src/main/java/SpriteLoader/BulletType.java#L40) | Enemy bullet variant 2. Uses the 16 px cell at column 1, row 2, with a 0.3 hitbox scale. |
| [`public static final BulletType ENEMY_Bullet3`](../src/main/java/SpriteLoader/BulletType.java#L41) | Enemy bullet variant 3. Uses the 16 px cell at column 2, row 2, with a 0.3 hitbox scale. |
| [`public static final BulletType ENEMY_Bullet4`](../src/main/java/SpriteLoader/BulletType.java#L42) | Enemy bullet variant 4. Uses the 16 px cell at column 3, row 2, with a 0.3 hitbox scale. |
| [`public static final BulletType ENEMY_Bullet5`](../src/main/java/SpriteLoader/BulletType.java#L43) | Enemy bullet variant 5. Uses the 16 px cell at column 4, row 2, with a 0.3 hitbox scale. |
| [`public static final BulletType ENEMY_Bullet6`](../src/main/java/SpriteLoader/BulletType.java#L44) | Enemy bullet variant 6. Uses the 16 px cell at column 5, row 2, with a 0.3 hitbox scale. |
| [`public static final BulletType ENEMY_Bullet7`](../src/main/java/SpriteLoader/BulletType.java#L45) | Enemy bullet variant 7. Uses the 16 px cell at column 6, row 2, with a 0.3 hitbox scale. |
| [`public static final BulletType ENEMY_Bullet8`](../src/main/java/SpriteLoader/BulletType.java#L46) | Enemy bullet variant 8. Uses the 16 px cell at column 7, row 2, with a 0.3 hitbox scale. |
| [`public static final BulletType ENEMY_Bullet9`](../src/main/java/SpriteLoader/BulletType.java#L47) | Enemy bullet variant 9. Uses the 16 px cell at column 8, row 2, with a 0.3 hitbox scale. |
| [`public static final BulletType ENEMY_Bullet10`](../src/main/java/SpriteLoader/BulletType.java#L48) | Enemy bullet variant 10. Uses the 16 px cell at column 9, row 2, with a 0.3 hitbox scale. |
| [`public static final BulletType ENEMY_Bullet11`](../src/main/java/SpriteLoader/BulletType.java#L49) | Enemy bullet variant 11. Uses the 16 px cell at column 10, row 2, with a 0.3 hitbox scale. |
| [`public static final BulletType ENEMY_Bullet12`](../src/main/java/SpriteLoader/BulletType.java#L50) | Enemy bullet variant 12. Uses the 16 px cell at column 11, row 2, with a 0.3 hitbox scale. |
| [`public static final BulletType ENEMY_Bullet13`](../src/main/java/SpriteLoader/BulletType.java#L51) | Enemy bullet variant 13. Uses the 16 px cell at column 12, row 2, with a 0.3 hitbox scale. |
| [`public static final BulletType ENEMY_Bullet14`](../src/main/java/SpriteLoader/BulletType.java#L52) | Enemy bullet variant 14. Uses the 16 px cell at column 13, row 2, with a 0.3 hitbox scale. |
| [`public static final BulletType ENEMY_Bullet15`](../src/main/java/SpriteLoader/BulletType.java#L53) | Enemy bullet variant 15. Uses the 16 px cell at column 14, row 2, with a 0.3 hitbox scale. |
| [`public static final BulletType ENEMY_Star1`](../src/main/java/SpriteLoader/BulletType.java#L54) | Enemy star variant 1. Uses the 16 px cell at column 0, row 3, with a 0.3 hitbox scale. |
| [`public static final BulletType ENEMY_Star2`](../src/main/java/SpriteLoader/BulletType.java#L55) | Enemy star variant 2. Uses the 16 px cell at column 1, row 3, with a 0.3 hitbox scale. |
| [`public static final BulletType ENEMY_Star3`](../src/main/java/SpriteLoader/BulletType.java#L56) | Enemy star variant 3. Uses the 16 px cell at column 2, row 3, with a 0.3 hitbox scale. |
| [`public static final BulletType ENEMY_Star4`](../src/main/java/SpriteLoader/BulletType.java#L57) | Enemy star variant 4. Uses the 16 px cell at column 3, row 3, with a 0.3 hitbox scale. |
| [`public static final BulletType ENEMY_Star5`](../src/main/java/SpriteLoader/BulletType.java#L58) | Enemy star variant 5. Uses the 16 px cell at column 4, row 3, with a 0.3 hitbox scale. |
| [`public static final BulletType ENEMY_Star6`](../src/main/java/SpriteLoader/BulletType.java#L59) | Enemy star variant 6. Uses the 16 px cell at column 5, row 3, with a 0.3 hitbox scale. |
| [`public static final BulletType ENEMY_Star7`](../src/main/java/SpriteLoader/BulletType.java#L60) | Enemy star variant 7. Uses the 16 px cell at column 6, row 3, with a 0.3 hitbox scale. |
| [`public static final BulletType ENEMY_Star8`](../src/main/java/SpriteLoader/BulletType.java#L61) | Enemy star variant 8. Uses the 16 px cell at column 7, row 3, with a 0.3 hitbox scale. |
| [`public static final BulletType ENEMY_Star9`](../src/main/java/SpriteLoader/BulletType.java#L62) | Enemy star variant 9. Uses the 16 px cell at column 8, row 3, with a 0.3 hitbox scale. |
| [`public static final BulletType ENEMY_Star10`](../src/main/java/SpriteLoader/BulletType.java#L63) | Enemy star variant 10. Uses the 16 px cell at column 9, row 3, with a 0.3 hitbox scale. |
| [`public static final BulletType ENEMY_Star11`](../src/main/java/SpriteLoader/BulletType.java#L64) | Enemy star variant 11. Uses the 16 px cell at column 10, row 3, with a 0.3 hitbox scale. |
| [`public static final BulletType ENEMY_Star12`](../src/main/java/SpriteLoader/BulletType.java#L65) | Enemy star variant 12. Uses the 16 px cell at column 11, row 3, with a 0.3 hitbox scale. |
| [`public static final BulletType ENEMY_Star13`](../src/main/java/SpriteLoader/BulletType.java#L66) | Enemy star variant 13. Uses the 16 px cell at column 12, row 3, with a 0.3 hitbox scale. |
| [`public static final BulletType ENEMY_Star14`](../src/main/java/SpriteLoader/BulletType.java#L67) | Enemy star variant 14. Uses the 16 px cell at column 13, row 3, with a 0.3 hitbox scale. |
| [`public static final BulletType ENEMY_Star15`](../src/main/java/SpriteLoader/BulletType.java#L68) | Enemy star variant 15. Uses the 16 px cell at column 14, row 3, with a 0.3 hitbox scale. |
| [`public static final BulletType ENEMY_HStar1`](../src/main/java/SpriteLoader/BulletType.java#L69) | Enemy hollow star variant 1. Uses the 16 px cell at column 0, row 4, with a 0.3 hitbox scale. |
| [`public static final BulletType ENEMY_HStar2`](../src/main/java/SpriteLoader/BulletType.java#L70) | Enemy hollow star variant 2. Uses the 16 px cell at column 1, row 4, with a 0.3 hitbox scale. |
| [`public static final BulletType ENEMY_HStar3`](../src/main/java/SpriteLoader/BulletType.java#L71) | Enemy hollow star variant 3. Uses the 16 px cell at column 2, row 4, with a 0.3 hitbox scale. |
| [`public static final BulletType ENEMY_HStar4`](../src/main/java/SpriteLoader/BulletType.java#L72) | Enemy hollow star variant 4. Uses the 16 px cell at column 3, row 4, with a 0.3 hitbox scale. |
| [`public static final BulletType ENEMY_HStar5`](../src/main/java/SpriteLoader/BulletType.java#L73) | Enemy hollow star variant 5. Uses the 16 px cell at column 4, row 4, with a 0.3 hitbox scale. |
| [`public static final BulletType ENEMY_HStar6`](../src/main/java/SpriteLoader/BulletType.java#L74) | Enemy hollow star variant 6. Uses the 16 px cell at column 5, row 4, with a 0.3 hitbox scale. |
| [`public static final BulletType ENEMY_HStar7`](../src/main/java/SpriteLoader/BulletType.java#L75) | Enemy hollow star variant 7. Uses the 16 px cell at column 6, row 4, with a 0.3 hitbox scale. |
| [`public static final BulletType ENEMY_HStar8`](../src/main/java/SpriteLoader/BulletType.java#L76) | Enemy hollow star variant 8. Uses the 16 px cell at column 7, row 4, with a 0.3 hitbox scale. |
| [`public static final BulletType ENEMY_HStar9`](../src/main/java/SpriteLoader/BulletType.java#L77) | Enemy hollow star variant 9. Uses the 16 px cell at column 8, row 4, with a 0.3 hitbox scale. |
| [`public static final BulletType ENEMY_HStar10`](../src/main/java/SpriteLoader/BulletType.java#L78) | Enemy hollow star variant 10. Uses the 16 px cell at column 9, row 4, with a 0.3 hitbox scale. |
| [`public static final BulletType ENEMY_HStar11`](../src/main/java/SpriteLoader/BulletType.java#L79) | Enemy hollow star variant 11. Uses the 16 px cell at column 10, row 4, with a 0.3 hitbox scale. |
| [`public static final BulletType ENEMY_HStar12`](../src/main/java/SpriteLoader/BulletType.java#L80) | Enemy hollow star variant 12. Uses the 16 px cell at column 11, row 4, with a 0.3 hitbox scale. |
| [`public static final BulletType ENEMY_HStar13`](../src/main/java/SpriteLoader/BulletType.java#L81) | Enemy hollow star variant 13. Uses the 16 px cell at column 12, row 4, with a 0.3 hitbox scale. |
| [`public static final BulletType ENEMY_HStar14`](../src/main/java/SpriteLoader/BulletType.java#L82) | Enemy hollow star variant 14. Uses the 16 px cell at column 13, row 4, with a 0.3 hitbox scale. |
| [`public static final BulletType ENEMY_HStar15`](../src/main/java/SpriteLoader/BulletType.java#L83) | Enemy hollow star variant 15. Uses the 16 px cell at column 14, row 4, with a 0.3 hitbox scale. |
| [`public static final BulletType Player_Bullet1`](../src/main/java/SpriteLoader/BulletType.java#L84) | Player shot variant 1. Uses the 16 px cell at column 0, row 5, with a 0.75 hitbox scale. |
| [`public static final BulletType Player_Bullet2`](../src/main/java/SpriteLoader/BulletType.java#L85) | Player shot variant 2. Uses the 16 px cell at column 1, row 5, with a 0.75 hitbox scale. |
| [`public static final BulletType Player_Bullet3`](../src/main/java/SpriteLoader/BulletType.java#L86) | Player shot variant 3. Uses the 16 px cell at column 2, row 5, with a 0.75 hitbox scale. |
| [`public static final BulletType Player_Bullet4`](../src/main/java/SpriteLoader/BulletType.java#L87) | Player shot variant 4. Uses the 16 px cell at column 3, row 5, with a 0.75 hitbox scale. |
| [`public static final BulletType ENEMY_BSTAR1`](../src/main/java/SpriteLoader/BulletType.java#L88) | Large enemy star variant 1. Uses the 32 px cell at column 8, row 0, with a 0.3 hitbox scale. |
| [`public static final BulletType ENEMY_BSTAR2`](../src/main/java/SpriteLoader/BulletType.java#L89) | Large enemy star variant 2. Uses the 32 px cell at column 9, row 0, with a 0.3 hitbox scale. |
| [`public static final BulletType ENEMY_BSTAR3`](../src/main/java/SpriteLoader/BulletType.java#L90) | Large enemy star variant 3. Uses the 32 px cell at column 10, row 0, with a 0.3 hitbox scale. |
| [`public static final BulletType ENEMY_BSTAR4`](../src/main/java/SpriteLoader/BulletType.java#L91) | Large enemy star variant 4. Uses the 32 px cell at column 11, row 0, with a 0.3 hitbox scale. |
| [`public static final BulletType ENEMY_BSTAR5`](../src/main/java/SpriteLoader/BulletType.java#L92) | Large enemy star variant 5. Uses the 32 px cell at column 12, row 0, with a 0.3 hitbox scale. |
| [`public static final BulletType ENEMY_BSTAR6`](../src/main/java/SpriteLoader/BulletType.java#L93) | Large enemy star variant 6. Uses the 32 px cell at column 13, row 0, with a 0.3 hitbox scale. |
| [`public static final BulletType ENEMY_BSTAR7`](../src/main/java/SpriteLoader/BulletType.java#L94) | Large enemy star variant 7. Uses the 32 px cell at column 14, row 0, with a 0.3 hitbox scale. |
| [`public static final BulletType ENEMY_BSTAR8`](../src/main/java/SpriteLoader/BulletType.java#L95) | Large enemy star variant 8. Uses the 32 px cell at column 15, row 0, with a 0.3 hitbox scale. |
| [`public static final BulletType ENEMY_BSTAR9`](../src/main/java/SpriteLoader/BulletType.java#L96) | Large enemy star variant 9. Uses the 32 px cell at column 16, row 0, with a 0.3 hitbox scale. |
| [`public static final BulletType ENEMY_BSTAR10`](../src/main/java/SpriteLoader/BulletType.java#L97) | Large enemy star variant 10. Uses the 32 px cell at column 17, row 0, with a 0.3 hitbox scale. |
| [`public static final BulletType ENEMY_BSTAR11`](../src/main/java/SpriteLoader/BulletType.java#L98) | Large enemy star variant 11. Uses the 32 px cell at column 18, row 0, with a 0.3 hitbox scale. |
| [`public static final BulletType ENEMY_BSTAR12`](../src/main/java/SpriteLoader/BulletType.java#L99) | Large enemy star variant 12. Uses the 32 px cell at column 19, row 0, with a 0.3 hitbox scale. |
| [`public static final BulletType ENEMY_BSTAR13`](../src/main/java/SpriteLoader/BulletType.java#L100) | Large enemy star variant 13. Uses the 32 px cell at column 20, row 0, with a 0.3 hitbox scale. |
| [`public static final BulletType ENEMY_BSTAR14`](../src/main/java/SpriteLoader/BulletType.java#L101) | Large enemy star variant 14. Uses the 32 px cell at column 21, row 0, with a 0.3 hitbox scale. |
| [`public static final BulletType ENEMY_BSTAR15`](../src/main/java/SpriteLoader/BulletType.java#L102) | Large enemy star variant 15. Uses the 32 px cell at column 22, row 0, with a 0.3 hitbox scale. |
| [`public double visualSize`](../src/main/java/SpriteLoader/BulletType.java#L105) | Size used to draw the sprite and scale its collision geometry. |
| [`public double hitRadiusPecentage`](../src/main/java/SpriteLoader/BulletType.java#L106) | Sprite scale used when calculating a projectile's collision size. |
| [`public final Image sprite`](../src/main/java/SpriteLoader/BulletType.java#L107) | Image used to draw the object. |

#### `BulletType` Methods

| Method | Behavior or purpose |
| --- | --- |
| [`BulletType(int visualSize, double hitRadiusPercentage, int col, int row)`](../src/main/java/SpriteLoader/BulletType.java#L109) | Stores sprite and hitbox dimensions and loads the specified cell from the bullet sprite sheet. |

### SpriteLoader

Caches source sheets and crops sprite images from them. [Source](../src/main/java/SpriteLoader/SpriteLoader.java#L10)

#### `SpriteLoader` Fields

| Field | Behavior or purpose |
| --- | --- |
| [`private static final Map<String, Image> SHEETS`](../src/main/java/SpriteLoader/SpriteLoader.java#L11) | Cache of source images indexed by sprite-sheet resource path. |

#### `SpriteLoader` Methods

| Method | Behavior or purpose |
| --- | --- |
| [`public static Image loadSprite(String sourcepath, int frameWidth, int frameHeight, int column, int row)`](../src/main/java/SpriteLoader/SpriteLoader.java#L13) | Crops one frame from a sprite sheet using its column, row, and frame dimensions. |
| [`public static Image loadSpriteSheet(String sourcepath)`](../src/main/java/SpriteLoader/SpriteLoader.java#L35) | Loads and caches an image from the supplied sprite-sheet resource path. |

## Package `Sound`

### SoundBus

Enumerates the playback categories controlled by the mixer. [Source](../src/main/java/Sound/SoundBus.java#L3)

#### `SoundBus` Fields

| Field | Behavior or purpose |
| --- | --- |
| [`public static final SoundBus SFX`](../src/main/java/Sound/SoundBus.java#L4) | Volume bus for combat and other sound effects. |
| [`public static final SoundBus MUSIC`](../src/main/java/Sound/SoundBus.java#L4) | Volume bus for looping tracks. |
| [`public static final SoundBus AMBIENCE`](../src/main/java/Sound/SoundBus.java#L4) | Declared volume bus for ambient audio. |
| [`public static final SoundBus UI`](../src/main/java/Sound/SoundBus.java#L4) | Declared volume bus for interface audio. |

### SoundId

Maps effect IDs to audio paths, bus settings, and playback limits. [Source](../src/main/java/Sound/SoundId.java#L3)

#### `SoundId` Fields

| Field | Behavior or purpose |
| --- | --- |
| [`public static final SoundId STAR_SHOT`](../src/main/java/Sound/SoundId.java#L4) | Star-fire clip used by emitters with the default projectile sound. |
| [`public static final SoundId PLAYER_SHOT`](../src/main/java/Sound/SoundId.java#L5) | Firing clip used by Amy's projectile emitter. |
| [`public static final SoundId BOSSCLEARSCREEN`](../src/main/java/Sound/SoundId.java#L6) | Effect used for boss projectile clears and Ultimate activation. |
| [`public static final SoundId SPAWNSFX1`](../src/main/java/Sound/SoundId.java#L7) | Cue used when certain emitters appear or bounce. |
| [`public static final SoundId PLAYER_HIT`](../src/main/java/Sound/SoundId.java#L8) | Damage sound played when Amy loses health. |
| [`public static final SoundId PLAYERDEAD`](../src/main/java/Sound/SoundId.java#L9) | Defeat sound played when Amy reaches zero HP. |
| [`public final String path`](../src/main/java/Sound/SoundId.java#L11) | Classpath resource path for the sound clip. |
| [`public final SoundBus bus`](../src/main/java/Sound/SoundId.java#L12) | Playback category used to apply the matching volume multiplier. |
| [`public final long minimumIntervalMs`](../src/main/java/Sound/SoundId.java#L13) | Minimum delay in milliseconds between plays of the same effect. |
| [`public final double volume`](../src/main/java/Sound/SoundId.java#L14) | Sound effect's own volume multiplier before the bus volume is applied. |

#### `SoundId` Methods

| Method | Behavior or purpose |
| --- | --- |
| [`SoundId(String path, SoundBus bus, long minimumIntervalMs, double volume)`](../src/main/java/Sound/SoundId.java#L16) | Stores the effect resource path, bus, cooldown, and volume. |

## Package `Utils`

### Settings

Holds window and arena dimensions, timing targets, combat defaults, and debug flags. [Source](../src/main/java/Utils/Settings.java#L3)

#### `Settings` Fields

| Field | Behavior or purpose |
| --- | --- |
| [`public static final int HORIZONTAL_RESOLUTION`](../src/main/java/Utils/Settings.java#L5) | Width of the application Canvas in pixels. |
| [`public static final int VERTICAL_RESOLUTION`](../src/main/java/Utils/Settings.java#L6) | Height of the application Canvas in pixels. |
| [`public static final int FPS`](../src/main/java/Utils/Settings.java#L7) | Target draw rate, 60 frames per second. |
| [`public static final int UPS`](../src/main/java/Utils/Settings.java#L8) | Target fixed simulation rate, 60 updates per second. |
| [`public static final int PIXELSCALE`](../src/main/java/Utils/Settings.java#L9) | Declared pixel scale setting. It is currently unused by the render path. |
| [`public static final int PlayAreaX`](../src/main/java/Utils/Settings.java#L13) | Width of the central arena in pixels. |
| [`public static final int PlayAreaY`](../src/main/java/Utils/Settings.java#L14) | Height of the central arena in pixels. |
| [`public static final int BOSSHP`](../src/main/java/Utils/Settings.java#L18) | Maximum boss health at the start of a run, 150,000 HP. |
| [`public static final int PLAYERHITPOINT`](../src/main/java/Utils/Settings.java#L19) | Maximum health restored to Amy at the start of each run, 30 HP. |
| [`public static final int PLAYERULTGAIN`](../src/main/java/Utils/Settings.java#L20) | Ultimate energy gained per second while the gauge is charging. |
| [`public static final int BonustimeScoreStart`](../src/main/java/Utils/Settings.java#L21) | Maximum victory time bonus, 100,000 points. It falls to zero over 600 seconds. |
| [`public static final boolean DEBUG_DRAW_HITBOXES`](../src/main/java/Utils/Settings.java#L26) | Enables debug drawing of projectile hitboxes. |
| [`public static final boolean DEBUG_PLAYER_HIT`](../src/main/java/Utils/Settings.java#L27) | Enables console output when Amy takes damage. |
| [`public static final boolean DEBUG_BULLET_POOLCOUNT`](../src/main/java/Utils/Settings.java#L28) | Enables console output of active and free projectile counts. |
| [`public static final boolean DEBUG_FPS_UPS`](../src/main/java/Utils/Settings.java#L29) | Enables console output of the measured draw and simulation rates. |

### TimedAction

Pairs a time offset with a callback that acts on the boss. [Source](../src/main/java/Utils/TimedAction.java#L7)

#### `TimedAction` Fields

| Field | Behavior or purpose |
| --- | --- |
| [`private final double time`](../src/main/java/Utils/TimedAction.java#L8) | Offset in seconds at which the timed callback is due. |
| [`private final Consumer<Boss> action`](../src/main/java/Utils/TimedAction.java#L9) | Callback to invoke with the boss when this timed action runs. |

#### `TimedAction` Methods

| Method | Behavior or purpose |
| --- | --- |
| [`public TimedAction(double time, Consumer<Boss> action)`](../src/main/java/Utils/TimedAction.java#L11) | Stores a callback and its time offset for use by a boss state. |
| [`public double getTime()`](../src/main/java/Utils/TimedAction.java#L16) | Returns the offset in seconds at which the timed callback is due. |
| [`public void run(Boss boss)`](../src/main/java/Utils/TimedAction.java#L20) | Invokes the scheduled callback with the active boss. |

### Utility

Provides normalization, random sampling, easing, resource loading, and coordinate conversion. [Source](../src/main/java/Utils/Utility.java#L9)

#### `Utility` Fields

| Field | Behavior or purpose |
| --- | --- |
| [`private static final Random rand`](../src/main/java/Utils/Utility.java#L11) | Random generator used by inclusive integer sampling. |

#### `Utility` Methods

| Method | Behavior or purpose |
| --- | --- |
| [`public static double Normalize(int x, int y)`](../src/main/java/Utils/Utility.java#L15) | Supplies the factor used to keep diagonal movement at the intended speed. |
| [`public static double Distance(double x, double y)`](../src/main/java/Utils/Utility.java#L21) | Returns the Euclidean length of the supplied two-dimensional vector. |
| [`public static double RandomDouble(double x, double y)`](../src/main/java/Utils/Utility.java#L25) | Samples a floating-point value between the supplied bounds. |
| [`public static int RandomInt(int x, int y)`](../src/main/java/Utils/Utility.java#L29) | Samples an integer from the inclusive lower and upper bounds. |
| [`public static Image loadSprite(String resourcePath)`](../src/main/java/Utils/Utility.java#L33) | Loads a JavaFX image synchronously from its classpath resource. |
| [`public static double shiftCordX(double x)`](../src/main/java/Utils/Utility.java#L38) | Converts an arena-centered x coordinate into a Canvas x coordinate. |
| [`public static double shiftCordY(double y)`](../src/main/java/Utils/Utility.java#L42) | Converts an upward-positive arena y coordinate into a Canvas y coordinate. |
| [`public static double smoothStep(double t)`](../src/main/java/Utils/Utility.java#L46) | Clamps progress to the unit interval and applies smoothstep interpolation. |
| [`public static double easeOutCubic(double t)`](../src/main/java/Utils/Utility.java#L51) | Clamps progress to the unit interval and applies cubic ease-out. |
| [`public static Font loadFont(String resourcePath, int Size)`](../src/main/java/Utils/Utility.java#L56) | Loads a JavaFX font of the requested size from a classpath resource stream. |
| [`public static double fadeCurve(double t)`](../src/main/java/Utils/Utility.java#L62) | Returns a two-second envelope with a smooth rise through 0.75 seconds, a hold through 1.25 seconds, and a fade to zero. |

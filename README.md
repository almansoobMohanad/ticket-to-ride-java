# Ticket to Ride: London

A two-player desktop implementation of **Ticket to Ride: London** built in Java with Swing. Players collect train cards, claim routes between London landmarks, and complete destination tickets to score points.

Built by Mohanad Almansoob, Adji, and Kai Sky Yin.

## What I Learned

This project was built as part of an advanced unit in software engineering and architecture. Through it I learned about different software architectures and how to apply design patterns such as MVC, Observer, Strategy, Factory, and Template Method in a real, testable codebase.

---

## Prerequisites

**To run the JAR (no build tools needed):**

| Requirement | Version     |
|-------------|-------------|
| Java JDK    | 23 or later |

Verify with:
```bash
java -version
```

**To build from source (optional):**

| Requirement  | Version      |
|--------------|--------------|
| Java JDK     | 23 or later  |
| Apache Maven | 3.8 or later |

---

## Run

**From the JAR (recommended):**

```bash
java -jar "Sprint2_Meow2 Production (MA_Friday04PM_09)_executable (1).jar"
```

**From source via Maven:**

```bash
mvn compile
mvn exec:java -Dexec.mainClass="Application"
```

---

## Tests

Requires Maven:

```bash
mvn test
```

The test suite covers map initialisation, deck behaviour, route claiming, card selection strategies, and scoring. Test sources are under `tests/java/`.

---

## Architecture

The project follows **Model-View-Controller (MVC)**:

- **Model** (`GameModel`) - passive data container; holds the map, players, decks, and turn index. Contains no logic.
- **View** (`view/`) - Swing panels that render state and forward user input to the controller. Panels implement `GameListener` and refresh automatically when the engine notifies them.
- **Controller** (`GameController`) - receives UI events, delegates to `GameEngine`, and implements `GameListener` to react to state changes.
- **Engine** (`GameEngine`) - owns all game rules: turn lifecycle, action execution, end-game detection, and final scoring.

### Design Patterns

| Pattern             | Where |
|---------------------|-------|
| **Observer**        | `GameListener` / `GameEventBus` - view panels subscribe to engine events (`onMoveMade`, `onTurnChanged`, `onTimerTick`, `onActionLogged`, etc.) |
| **Strategy**        | `CardSelectionStrategy` - `ColourRouteStrategy`, `GreyRouteStrategy`, and `FerryRouteStrategy` inject different card-selection logic into `ClaimRoute` |
| **Factory**         | `PanelFactory` - constructs all view panels and registers them as listeners in one place |
| **Template Method** | `GameMap` enforces city -> repository -> route initialisation order; `Action` enforces validate -> execute order; `Deck<T>` provides shared draw/reshuffle logic |

---

## How to Play

### Setup
Each player starts with **17 train car pieces** and is dealt an initial hand of train cards and destination tickets. Players choose which destination tickets to keep (tickets score positively if completed, negatively if not).

### Turn Timer
Each player has **15 minutes** on their personal countdown clock. The timer runs while it is your turn and pauses otherwise. If a player's time expires, the game ends immediately and final scores are calculated.

### On your turn, do one of:
1. **Draw train cards** - take two cards from the face-up display or the deck. Drawing a locomotive (wild) from the face-up display counts as both draws.
2. **Claim a route** - spend matching train cards to claim a route between two cities. Grey (wild) routes accept any single colour. Score points immediately based on route length.
   - **Ferry routes** (visually distinct on the board) require a set number of locomotive cards plus matching colour cards. If short on locomotives, three any-colour cards may substitute for each missing locomotive.
3. **Draw destination tickets** - draw new destination ticket cards.

### Scoring
| Route length | Points |
|--------------|--------|
| 1            | 1      |
| 2            | 2      |
| 3            | 4      |
| 4            | 7      |

- Completed destination tickets add their printed point value.
- Incomplete destination tickets subtract their printed point value.
- The player with the longest continuous route scores a **10-point bonus**.

### End Game
The final round is triggered when any player has **2 or fewer train car pieces** remaining, or when a player's **turn timer expires**. All players finish the current round, then final scores are calculated.

---

## Dependencies

| Library        | Version | Purpose      |
|----------------|---------|--------------|
| JUnit Jupiter  | 5.10.2  | Unit testing |

Dependencies are bundled in the executable JAR. When building from source, they are managed by Maven (`pom.xml`).

# 🐍 Snake & Ladder

A highly extensible, event-driven implementation of the classic Snake & Ladder game. This project demonstrates advanced **Low-Level Design (LLD)** principles, including:

- Strategy Pattern
- Factory Pattern
- Fully decoupled Rule Engine

---

## ⚙️ How It Works

The system follows a **State–Event–Rule architecture**, ensuring that:

- The game loop remains minimal (“dumb”)
- Business logic is handled by modular, interchangeable components

---

## 🧠 Core Logic

### **1. State Management**
- `GameState` acts as a passive data container for:
    - `Board`
    - Player queue
    - `finishedPlayers` list
- Tracks:
    - Turn history
    - `reRollRequested` flag

---

### **2. Decoupled Winning**
- Winning is treated as a **state transition**
- Rules evaluate the condition and call:
  ```java
  state.setWon(true);
  ```
- `nextTurn()`:
    - Removes the player from the active queue
    - Adds them to the leaderboard

---

### **3. Event-Driven Architecture**
- Actions (e.g., dice roll) trigger a `GameEvent`
- Events are processed by a chain of rules via `RuleEngine`

---

## 🎮 Difficulty Modes

| Feature | Easy Difficulty | Hard Difficulty |
|--------|----------------|----------------|
| **Movement** | Any roll ≥ end square wins | Must land **exactly** on the end square |
| **Extra Turns** | Every roll of **6** grants an extra turn (unlimited) | Roll of **6** grants extra turn, max **3 times** |

---

## 🎲 Procedural Generation

The `CellEffectFactory` dynamically generates the board:

- Places:
    - **n Snakes**
    - **n Ladders**
- Ensures:
    - No infinite loops
    - No overlapping entry/exit points

---

## 📐 Low-Level Design (UML)

![Snake and Ladder LLD Diagram](https://lh3.googleusercontent.com/d/14ymuWWGhSxhPHVaQtL7pj7qrHD4xmY6n)

---

## 📂 Project Structure

```
src/main/java/com/snakeladder
  ├── Main.java                  # Entry point & Game Loop orchestrator
  ├── dice
  │   ├── Dice.java              # Interface for dice behavior
  │   └── DiceImpl.java          # Standard 6-sided dice implementation
  ├── effect
  │   ├── CellEffect.java        # Interface for Snake/Ladder logic
  │   ├── LadderEffect.java      # Logic for Ladder
  │   └── SnakeEffect.java       # Logic for Snake
  ├── engine
  │   ├── Game.java              # Turn-based execution management
  │   ├── GameState.java         # Snapshot of current positions & winner list
  │   └── RuleEngine.java        # Event dispatcher for game rules
  ├── event
  │   ├── EventType.java         # Enum for ROLL_DICE, LANDED_ON_CELL, etc.
  │   └── GameEvent.java         # DTO carrying event context (player, roll, etc.)
  ├── factory
  │   ├── CellEffectFactory.java # Randomized snake/ladder placement
  │   ├── GameFactory.java       # High-level assembly of all components
  │   └── RuleFactory.java       # Difficulty-based rule injector
  ├── model
  │   ├── Board.java             # Grid container for n*n cells
  │   ├── Cell.java              # Representation of a single square
  │   ├── Player.java            # Player interface
  │   └── PlayerImpl.java        # Concrete player implementation
  └── rules
      ├── Rule.java              # Base interface for all game rules
      ├── CellEffectRule.java    # Rule to trigger snakes/ladders
      ├── EasyMovementRule.java  # Relaxed win conditions (>= size)
      ├── HardMovementRule.java  # Strict win conditions (exact roll)
      ├── InfiniteSixRule.java   # Re-roll logic for Easy mode
      └── LimitedSixRule.java    # 3-roll cap logic for Hard mode
```

---

## 🛠️ Compilation & Execution

### **1. Compile**
```bash
javac -d out --source-path src/main/java src/main/java/com/snakeladder/Main.java
```

### **2. Run**
```bash
java -cp out com.snakeladder.Main
```

> **Note:**  
> The `-d out` flag keeps compiled `.class` files separate from source code.

---

## 🔧 Extensibility

To add a new rule (e.g., *“Roll a 1 three times → go back to start”*):

1. Create a class implementing `Rule`
2. Use:
   ```java
   state.getCurrentTurnRolls()
   ```
   to check history and add the logic accordingly.
3. Register the rule in `RuleFactory`
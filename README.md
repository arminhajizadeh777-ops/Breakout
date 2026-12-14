# Breakout — Phase 01 (University of Tehran)

## Technical Stack
- **Language:** Java 17 (Compatible with Java 11+)
- **GUI Framework:** Pure Java Swing (`JFrame`, `JPanel`, `javax.swing.Timer`, `KeyListener`) with Double Buffering.
- **External Libraries:** None (`acm.jar` is not required).
- **Architecture:** Strict MVC (`config`, `model`, `view`, `controller`, `storage`).

## Implemented Bonus Features
- **Multi-Hit Bricks (+5):** The top two rows are `StrongBrick` instances (2 HP). They show visual damage (darker shade + crack line) after the first hit and award `+100` points only when fully destroyed.
- **Live Storage Strategy Switching (+10):** Press `M` at any time during gameplay to switch high-score persistence between in-memory (`RAM`) and text file (`FILE` via `highscore.txt`) while syncing the highest score.

## Controls

| Key | Action |
| :--- | :--- |
| `←` / `→` or `A` / `D` | Move paddle |
| `Space` | Launch ball (in `READY` state) |
| `P` | Pause / Resume |
| `R` | Reset game (preserves high score) |
| `M` | Toggle high-score storage mode (`RAM` / `FILE`) |

## How to Run
1. Open the project in IntelliJ IDEA with **JDK 17** (or JDK 11–21) and `src/` set as Sources Root.
2. Run `ir.ut.breakout.Main`.
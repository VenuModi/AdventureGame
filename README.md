# The Forgotten Castle

## About the Game

The Forgotten Castle is a text-based adventure game developed in Java as part of Project 2 – The Game.

You are trapped inside a mysterious castle. Your mission is to explore four rooms, complete their challenges, collect four keys and unlock the exit door to escape.

## Game Features

- Create and name your own character.
- Start at level 1 with 100 HP.
- Explore four rooms in any order.
- Solve multiple-choice puzzles and fight a goblin.
- Earn 100 XP for each completed room and level up.
- Upgrade character attributes, including Body, Mind and Spirit. Body improves maximum health and strength; Mind and Spirit currently have no gameplay effects.
- View character statistics, collected keys and room completion status.
- Read game instructions directly in the terminal.

## Rooms and Challenges

| Room | Challenge | Reward |
| --- | --- | --- |
| The Ancient Library | Solve a riddle | Bronze Key |
| The Experiment Chamber | Solve a scientific riddle | Silver Key |
| The Treasure Vault | Find a four-digit secret code | Golden Key |
| The Dungeon | Defeat the goblin | Emerald Key |

## How to Play

Use the numbered options in the terminal to navigate the game.

```text
===== THE CASTLE HALL =====
1. Explore a room
2. View character statistics
3. View game instructions
4. Approach exit door
0. Quit
```

Wrong puzzle answers deal 20 damage. During combat, the player can attack or block, with up to three actions per turn. Completed rooms cannot award rewards twice.

Collect all four keys and approach the exit door to win. If your health reaches zero, the game ends.

## How to Run

Make sure you have JDK 17 or newer installed.

1. Clone or download the repository.
2. Open the project in VS Code, IntelliJ IDEA or a terminal.
3. Navigate to the folder containing the Java source files.
4. Compile and run the game:

```bash
javac *.java
java Main
```

Run the game in an interactive terminal because some input is handled using `System.console()`.

## Project Structure

| File | Responsibility |
| --- | --- |
| `Main.java` | Entry point of the program |
| `Game.java` | Main game flow and menu choices |
| `Menu.java` | Displays the main menu |
| `RoomManager.java` | Creates and manages the four rooms |
| `GameInstructions.java` | Displays the game rules |
| `Player.java` | Character statistics, health, XP and keys |
| `Room.java` | Room challenges, completion and rewards |
| `Challenge.java` | Common interface for challenges |
| `PuzzleChallenge.java` | Multiple-choice puzzles |
| `Combat.java` | Goblin combat system |
| `ConsoleInput.java` | Numerical console input validation |
| `KeyType.java` | Enum representing the four keys |
| `ExitDoor.java` | Checks whether the player can escape |

## Java Concepts Used

- Object-oriented programming (OOP)
- Classes, objects and constructors
- Interfaces, polymorphism and enums
- Collections: ArrayList and HashSet
- Loops, conditional statements and switch statements
- Exception handling and input validation
- Separation of responsibilities and Clean Code

## Development Team

- Venu Modi – Game flow, menus, room management and game instructions
- Rekha – Rooms and puzzle challenges
- Sixten – Player, combat and console input
- Babra – Main, key types and exit door

The project was developed collaboratively using Git and GitHub, with AI-assisted learning, code review and debugging.

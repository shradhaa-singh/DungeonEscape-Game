# Dungeon Escape

Dungeon Escape is a beginner Java console game. The player chooses a character, enters dungeon rooms, fights random enemies, collects item rewards, and tries to defeat the final Dragon Boss.

This project was created to learn Java better by building a small game step by step and practicing object-oriented programming concepts in a real project.

## Game Flow

1. The player enters a name.
2. The player chooses a character class:
   - Warrior
   - Mage
   - Archer
3. The game creates four rooms.
4. Rooms 1-3 contain random enemies.
5. Room 4 contains the Dragon Boss.
6. The Dragon Boss room is locked until the first three rooms are cleared.
7. After winning a room, the player may receive an item reward.
8. The player wins after defeating the Dragon Boss.

## Project Structure

```text
src/
  main/
    Main.java

  game/
    GameEngine.java
    Battle.java
    Room.java

  characters/
    Character.java
    Warrior.java
    Mage.java
    Archer.java

  enemies/
    Enemy.java
    Goblin.java
    Skeleton.java
    Orc.java
    DragonBoss.java

  items/
    Item.java
    Potion.java
    Weapon.java
    Inventory.java

  interfaces/
    Attackable.java
    Healable.java
```

## Main Classes

### `Main`

Starts the program.

```java
GameEngine gameEngine = new GameEngine();
gameEngine.start();
```

### `GameEngine`

Controls the full game:

- creates rooms
- asks the player to choose a character
- lets the player choose rooms
- locks the Dragon Boss room until the first three rooms are cleared
- starts battles
- gives rewards
- checks win/loss conditions

### `Battle`

Runs combat between the player and an enemy until one side loses all health.

### `Room`

Stores:

- room description
- enemy inside the room
- reward item
- whether the room is cleared

### `Character`

Parent class for:

- `Warrior`
- `Mage`
- `Archer`

It stores shared player data like name, health, attack power, and level.

### `Enemy`

Parent class for:

- `Goblin`
- `Skeleton`
- `Orc`
- `DragonBoss`

It stores enemy health, attack power, and attack behavior.

### `Item`

Parent class for item types.

Current item types:

- `Potion`: heals the player
- `Weapon`: increases player attack power

### `Inventory`

Stores collected items and prints the inventory.

## Java Concepts Practiced

- classes and objects
- constructors
- inheritance
- interfaces
- encapsulation
- arrays
- loops
- conditionals
- methods
- packages and imports
- `Scanner` for user input
- `Random` for random enemies
- `ArrayList` for inventory
- `instanceof` for checking item type

## How To Run

From the project root:

```bash
javac $(find src -name '*.java')
java -cp src main.Main
```

## Current Features

- choose player name
- choose player class
- random enemies in first three rooms
- locked final Dragon Boss room
- automatic turn-based battle
- level up after clearing rooms
- item rewards
- inventory display
- win/loss condition

## Possible Next Improvements

- let the player choose actions during battle
- allow using potions manually instead of automatically
- make enemies different in every room
- add more weapons and potions
- add gold or score
- add difficulty levels
- save and load game progress

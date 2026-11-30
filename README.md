# Ocean Explorer

Ocean Explorer is a Java-based grid adventure game where the player navigates an ocean, avoids pirates and sea monsters, and searches for hidden treasure. The game includes multiple pirate movement strategies, configurable game settings, and gameplay features such as undo and replay.

## Features

- Configurable grid sizes (10x10, 15x15, 20x20, and 25x25)
- Islands, pirates, sea monsters, and hidden treasure
- Player movement in four directions
- Three pirate movement strategies:
  - Chase
  - Random
  - Smart
- Collision detection with pirates and sea monsters
- Win condition for finding treasure
- Undo previous moves
- Replay gameplay
- Reset game and replay with the same settings or change settings
- Browser-based graphical interface

## Technologies

- Java
- Maven
- NanoHTTPD
- Gson
- HTML
- CSS
- JavaScript
- JUnit 5

## Design Patterns

The project uses the following design patterns:

- **Singleton:** Provides a shared instance of the ocean map.
- **Strategy:** Allows pirates to use different movement behaviors.
- **Command:** Encapsulates player actions such as movement.
- **State:** Manages game phases including Ready, Playing, Won, and Lost.
- **Observer:** Allows game events such as collisions and treasure discovery to notify observers.

## How to Run

### Requirements

- Java 17 or later
- Maven

### Start the Game

1. Clone the repository:

   ```bash
   git clone https://github.com/snickle22/ColumbusGameFinal.git
   ```

2. Navigate to the project directory:

   ```bash
   cd ColumbusGameFinal
   ```

3. Start the application:

   ```bash
   mvn exec:java
   ```

4. Open your browser and navigate to:

   ```text
   http://localhost:8080
   ```

## Running Tests

The project includes automated unit tests using JUnit 5.

Run the tests with:

```bash
mvn test
```

The test suite covers game initialization, player movement, pirate movement strategies, undo, replay history, treasure detection, collisions, game snapshots, and reset functionality.

## Gameplay

The objective is to navigate your ship through the ocean and reach the hidden treasure before colliding with pirates or sea monsters.

- Use the movement controls to navigate the ocean.
- Avoid islands and enemies.
- Find the treasure to win.
- Colliding with a pirate or sea monster results in a loss.
- Use undo to return to a previous move.
- Replay your gameplay to review your moves.

## About

Ocean Explorer was developed as a software engineering course project to demonstrate object-oriented design, implementation of design patterns, automated testing, and integration between a Java backend and a browser-based frontend.

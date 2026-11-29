package com.oceanexplorer.game;

import java.awt.Point;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

/**
 * Tests game initialization, movement, undo, replay, and end conditions.
 */
class GameTest {

    private final Game game = createEmptyGame();

    // Create a predictable game with no islands or enemies
    private Game createEmptyGame() {
        GameConfig config = new GameConfig(
                10,      // grid size
                0,       // islands
                0,       // pirates
                0,       // sea monsters
                "chase"  // pirate strategy
        );

        return new Game(config);
    }

    // --------------------------------------------------
    // INITIALIZATION TESTS
    // --------------------------------------------------

    // Tests that the game starts in the Ready phase.
    @Test
    void gameStartsInReadyPhase() {
        assertEquals("Ready", game.getPhaseName());
    }

    // Tests that the game initializes the player ship and its position.
    @Test
    void gameInitializesShip() {
        assertNotNull(game.getShip());
        assertNotNull(game.getShip().getPosition());
    }

    // Tests that the game initializes the treasure and its location.
    @Test
    void gameInitializesTreasure() {
        assertNotNull(game.getTreasure());
        assertNotNull(game.getTreasure().getLocation());
    }

    // Tests that the game initializes empty pirate and sea monster lists when no enemies are configured.
    @Test
    void gameInitializesEmptyEnemyLists() {
        assertTrue(game.getPirates().isEmpty());
        assertTrue(game.getSeaMonsters().isEmpty());
    }

    // Tests that the game starts without any undo history.
    @Test
    void gameStartsWithNoUndoHistory() {
        assertFalse(game.canUndo());
    }

    // --------------------------------------------------
    // MOVEMENT TESTS
    // --------------------------------------------------

    // Tests that the player ship moves one space east.
    @Test
    void playerMovesEast() {
        game.getShip().setPosition(new Point(5, 5));

        game.move("east");

        assertEquals(
                new Point(6, 5),
                game.getShip().getPosition()
        );
    }

    // Tests that the player ship moves one space west.
    @Test
    void playerMovesWest() {
        game.getShip().setPosition(new Point(5, 5));

        game.move("west");

        assertEquals(
                new Point(4, 5),
                game.getShip().getPosition()
        );
    }

    // Tests that the player ship moves one space north.
    @Test
    void playerMovesNorth() {
        game.getShip().setPosition(new Point(5, 5));

        game.move("north");

        assertEquals(
                new Point(5, 4),
                game.getShip().getPosition()
        );
    }

    // Tests that the player ship moves one space south.
    @Test
    void playerMovesSouth() {
        game.getShip().setPosition(new Point(5, 5));

        game.move("south");

        assertEquals(
                new Point(5, 6),
                game.getShip().getPosition()
        );
    }

    // Tests that the first player movement changes the game phase from Ready to Playing.
    @Test
    void firstMoveChangesPhaseFromReadyToPlaying() {
        game.getShip().setPosition(new Point(5, 5));

        game.move("east");

        assertEquals("Playing", game.getPhaseName());
    }

    // Tests that an invalid movement direction throws an exception with the expected message.
    @Test
    void invalidMovementDirectionThrowsException() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> game.movePlayer("invalid")
        );

        assertEquals("Invalid movement direction.", exception.getMessage());
    }

    // --------------------------------------------------
    // UNDO TESTS
    // --------------------------------------------------

    // Tests that performing a movement creates undo history.
    @Test
    void movementCreatesUndoHistory() {
        game.getShip().setPosition(new Point(5, 5));

        game.move("east");

        assertTrue(game.canUndo());
    }

    // Tests that undo restores the player ship to its previous position.
    @Test
    void undoRestoresPreviousPlayerPosition() {
        game.getShip().setPosition(new Point(5, 5));

        game.move("east");

        game.undo();

        assertEquals(
                new Point(5, 5),
                game.getShip().getPosition()
        );
    }

    // Tests that undo restores the game to its previous phase.
    @Test
    void undoRestoresPreviousPhase() {
        game.getShip().setPosition(new Point(5, 5));

        game.move("east");

        game.undo();

        assertEquals("Ready", game.getPhaseName());
    }

    // Tests that undo removes the history entry for the move that was undone.
    @Test
    void undoRemovesHistoryEntry() {
        game.getShip().setPosition(new Point(5, 5));

        game.move("east");

        game.undo();

        assertFalse(game.canUndo());
    }

    // Tests that undoing multiple moves restores the player position in reverse order.
    @Test
    void undoMultipleMovesRestoresPositionsInOrder() {
        game.getShip().setPosition(new Point(5, 5));

        game.move("east");
        game.move("south");

        assertEquals(
                new Point(6, 6),
                game.getShip().getPosition()
        );

        game.undo();

        assertEquals(
                new Point(6, 5),
                game.getShip().getPosition()
        );

        game.undo();

        assertEquals(
                new Point(5, 5),
                game.getShip().getPosition()
        );

        assertEquals("Ready", game.getPhaseName());
    }

    // Tests that undo does not change the game when no undo history exists.
    @Test
    void undoWithoutHistoryDoesNotChangeGame() {
        game.getShip().setPosition(new Point(5, 5));

        game.undo();

        assertEquals(
                new Point(5, 5),
                game.getShip().getPosition()
        );

        assertEquals("Ready", game.getPhaseName());
    }

    // --------------------------------------------------
    // REPLAY HISTORY TESTS
    // --------------------------------------------------

    // Tests that replay history contains the initial game snapshot.
    @Test
    void replayHistoryContainsInitialSnapshot() {
        List<GameSnapshot> replayHistory =
                game.getReplayHistory();

        assertEquals(1, replayHistory.size());
        assertEquals(
                "Ready",
                replayHistory.get(0).getPhase()
        );
    }

    // Tests that replay history contains a new snapshot after a player movement.
    @Test
    void replayHistoryContainsSnapshotsAfterMoves() {
        game.getShip().setPosition(new Point(5, 5));

        game.move("east");

        List<GameSnapshot> replayHistory =
                game.getReplayHistory();

        assertEquals(2, replayHistory.size());
    }

    // Tests that replay snapshots are stored in chronological order with the correct ship positions.
    @Test
    void replayHistoryIsInChronologicalOrder() {
        game.getShip().setPosition(new Point(5, 5));

        game.move("east");

        List<GameSnapshot> replayHistory =
                game.getReplayHistory();

        assertEquals(
                new Point(5, 5),
                replayHistory.get(0).getShipPosition()
        );

        assertEquals(
                new Point(6, 5),
                replayHistory.get(1).getShipPosition()
        );
    }

    // --------------------------------------------------
    // TREASURE TESTS
    // --------------------------------------------------

    // Tests that treasure detection returns false when the player is not at the treasure.
    @Test
    void checkTreasureReturnsFalseWhenPlayerIsNotAtTreasure() {
        Point treasurePosition = game.getTreasure().getLocation();
        Point playerPosition = new Point(0, 0);

        for (int y = 0; y < 10 && playerPosition.equals(treasurePosition); y++) {
            for (int x = 0; x < 10 && playerPosition.equals(treasurePosition); x++) {
                playerPosition = new Point(x, y);
            }
        }

        game.getShip().setPosition(playerPosition);

        assertFalse(game.checkTreasure());
    }

    // Tests that treasure detection returns true when the player reaches the treasure.
    @Test
    void checkTreasureReturnsTrueWhenPlayerReachesTreasure() {
        Point treasureLocation =
                game.getTreasure().getLocation();

        game.getShip().setPosition(treasureLocation);

        assertTrue(game.checkTreasure());
    }

    // --------------------------------------------------
    // COLLISION TESTS
    // --------------------------------------------------

    // Tests that collision detection returns false when no enemies are present.
    @Test
    void checkCollisionsReturnsFalseWhenThereAreNoEnemies() {
        assertFalse(game.checkCollisions());
    }

    // Tests that collision detection identifies the player colliding with a pirate.
    @Test
    void checkCollisionsDetectsPirateCollision() {
        GameConfig config = new GameConfig(
                10,
                0,
                1,
                0,
                "chase"
        );

        Game gameWithPirate = new Game(config);

        Point playerPosition = new Point(5, 5);

        gameWithPirate.getShip()
                .setPosition(playerPosition);

        gameWithPirate.getPirates()
                .get(0)
                .setPosition(playerPosition);

        assertTrue(gameWithPirate.checkCollisions());
    }

    // Tests that collision detection identifies the player colliding with a sea monster.
    @Test
    void checkCollisionsDetectsSeaMonsterCollision() {
        GameConfig config = new GameConfig(
                10,
                0,
                0,
                1,
                "chase"
        );

        Game gameWithMonster = new Game(config);

        Point playerPosition = new Point(5, 5);

        gameWithMonster.getShip()
                .setPosition(playerPosition);

        gameWithMonster.getSeaMonsters()
                .get(0)
                .setPosition(playerPosition);

        assertTrue(gameWithMonster.checkCollisions());
    }

    // --------------------------------------------------
    // RESET TESTS
    // --------------------------------------------------

    // Tests that resetting the game returns it to the Ready phase.
    @Test
    void resetReturnsGameToReadyPhase() {
        game.getShip().setPosition(new Point(5, 5));

        game.move("east");

        game.reset();

        assertEquals("Ready", game.getPhaseName());
    }

    // Tests that resetting the game clears the undo history.
    @Test
    void resetClearsUndoHistory() {
        game.getShip().setPosition(new Point(5, 5));

        game.move("east");

        assertTrue(game.canUndo());

        game.reset();

        assertFalse(game.canUndo());
    }

    // Tests that resetting the game recreates the pirate and sea monster lists according to the configuration.
    @Test
    void resetReinitializesEnemyLists() {
        GameConfig config = new GameConfig(
                10,
                0,
                1,
                1,
                "chase"
        );

        Game gameWithEnemies = new Game(config);

        gameWithEnemies.reset();

        assertEquals(1, gameWithEnemies.getPirates().size());
        assertEquals(1, gameWithEnemies.getSeaMonsters().size());
    }
}
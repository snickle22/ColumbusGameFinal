package com.oceanexplorer.game;

/**
 * Terminal state after the player reaches the treasure.
 */
public class WonPhase implements GamePhase {

    @Override
    public void handleMove(Game game, GameCommand command) {
        // Ignore movement commands after winning
    }

    @Override
    public String getName() {
        return "Won";
    }
}
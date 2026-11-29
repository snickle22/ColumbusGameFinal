package com.oceanexplorer.game;

/**
 * Terminal state after the player collides with an enemy.
 */
public class LostPhase implements GamePhase {

    @Override
    public void handleMove(Game game, GameCommand command) {
        // Ignore movement commands after losing
    }

    @Override
    public String getName() {
        return "Lost";
    }
}
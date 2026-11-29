package com.oceanexplorer.game;

/**
 * State contract for the phases of the game.
 */
public interface GamePhase {

    /**
     * Handles a move while the game is in this phase.
     */
    void handleMove(Game game, GameCommand command);

    /**
     * @return display name of this phase
     */
    String getName();
}
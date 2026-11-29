package com.oceanexplorer.game;

/**
 * Command contract for actions that can be executed within a game.
 */
public interface GameCommand {

    /**
     * Executes this command against the supplied game.
     *
     * @param game game receiving the command
     */
    void execute(Game game);
    
}

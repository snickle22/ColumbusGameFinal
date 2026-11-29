package com.oceanexplorer.game;

/**
 * Command that moves the player's ship in a requested direction.
 */
public class MoveCommand implements GameCommand {

    private final String direction;

    public MoveCommand(String direction) {
        this.direction = direction;
    }

    @Override
    public void execute(Game game) {
        game.movePlayer(direction);
    }
}

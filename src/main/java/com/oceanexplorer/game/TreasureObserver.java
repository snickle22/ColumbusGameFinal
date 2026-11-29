package com.oceanexplorer.game;

/**
 * Observer that changes the game to the won phase when treasure is found.
 */
public class TreasureObserver implements GameObserver {

    private final Game game;

    public TreasureObserver(Game game) {
        this.game = game;
    }

    @Override
    public void onGameEvent(String event) {

        if (event.equals("TREASURE_FOUND")) {
            game.setPhase(new WonPhase());
        }
    }
}

package com.oceanexplorer.game;

/**
 * Observer contract for game events.
 */
public interface GameObserver {

    /**
     * Handles a named game event.
     *
     * @param event event name
     */
    void onGameEvent(String event);
}
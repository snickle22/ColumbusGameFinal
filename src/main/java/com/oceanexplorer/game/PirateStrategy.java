package com.oceanexplorer.game;

import java.awt.Point;

/**
 * Movement strategy for pirate ships.
 */
public interface PirateStrategy {
    /**
     * Moves a pirate during an enemy turn.
     */
    void move(PirateShip pirate, Point playerLocation);
}

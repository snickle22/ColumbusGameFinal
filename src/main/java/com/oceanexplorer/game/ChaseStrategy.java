
package com.oceanexplorer.game;

import java.awt.Point;

/**
 * Pirate movement strategy that moves toward the player's position.
 */
public class ChaseStrategy implements PirateStrategy {

    /**
     * Moves one cell toward the player horizontally and vertically.
     */
    @Override
    public void move(PirateShip pirate, Point playerLocation) {
        Point pirateLocation = pirate.getShipLocation();

        if (pirateLocation.x < playerLocation.x) {
            pirate.goEast();
        } else if (pirateLocation.x > playerLocation.x) {
            pirate.goWest();
        }

        if (pirateLocation.y < playerLocation.y) {
            pirate.goSouth();
        } else if (pirateLocation.y > playerLocation.y) {
            pirate.goNorth();
        }
    }
}

package game.utility;

import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;

/**
 * Represents a destination in the game world with a specific location and a custom message.
 * This class is used for teleporting or linking locations, such as gates, to different parts of the map.
 *
 * @author: Rawad El Nemr
 * Modified by: Tan Yan Yi, Gurgobind Singh
 */
public class Destination {

    /**
     * The spawn location representing where the destination is in the game map.
     */
    private final Location SPAWN_LOCATION;

    /**
     * A custom message describing or labeling the destination.
     */
    private final String FANCY_MESSAGE;

    /**
     * Constructs a Destination object with a specific spawn location and a fancy message.
     *
     * @param spawnLocation The  Location representing where the destination is in the game map.
     * @param fancyMessage  A custom message that describes or labels the destination.
     */
    public Destination(Location spawnLocation, String fancyMessage) {
        this.SPAWN_LOCATION = spawnLocation;
        this.FANCY_MESSAGE = fancyMessage;
    }

    /**
     * Retrieves the GameMap associated with this destination.
     *
     * @return The GameMap where the spawn location resides.
     */
    public GameMap getMap() {
        return SPAWN_LOCATION.map();
    }

    /**
     * Retrieves the spawn location for this destination.
     *
     * @return The Location where the player or entity will be spawned.
     */
    public Location getSPAWN_LOCATION() {
        return SPAWN_LOCATION;
    }

    /**
     * Retrieves the custom fancy message associated with this destination.
     *
     * @return A string containing the fancy message or description for the destination.
     */
    public String getFANCY_MESSAGE() {
        return FANCY_MESSAGE;
    }
}

package game.utility;

import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;

public class Destination {
    private final Location spawnLocation;
    private final String fancyMessage;

    public Destination(Location spawnLocation, String fancyMessage) {
        this.spawnLocation = spawnLocation;
        this.fancyMessage = fancyMessage;
    }

    public GameMap getMap() {
        return spawnLocation.map();
    }

    public Location getSpawnLocation() {
        return spawnLocation;
    }

    public String getFancyMessage() {
        return fancyMessage;
    }
}

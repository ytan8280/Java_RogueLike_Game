package game.spawner;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Location;
import game.entities.enemies.Spirit;

/**
 * A spawner responsible for creating and placing Spirits at a given location on the map.
 * This class implements the EntitySpawner interface and provides the logic to spawn
 * a Spirit actor at a specific location. The newly spawned Spirit will be added to the map at
 * the specified location.
 *
 * @author: Gurgobind Singh
 */
public class SpiritSpawner implements EntitySpawner<Actor> {

    /**
     * Spawns a new Spirit at the given location.
     * This method creates a new instance of the Spirit actor and places it at the
     * provided location on the map.
     *
     * @param location The location where the new Spirit should be placed.
     * @return The newly spawned Spirit actor.
     */
    @Override
    public Actor spawnEntity(Location location)
    {
        Actor spirit = new Spirit();
        location.addActor(spirit);
        return spirit;
    }

}

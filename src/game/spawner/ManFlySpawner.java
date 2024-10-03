package game.spawner;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Location;
import game.entities.enemies.ManFly;

/**
 * A spawner responsible for creating and placing ManFly actors at a given location on the map.
 * This class implements the EntitySpawner interface and provides the logic to spawn
 * a ManFly actor at a specific location. The newly spawned ManFly will be added to the map at
 * the specified location.
 *
 * @author: Gurgobind Singh
 */
public class ManFlySpawner implements EntitySpawner<Actor>
{

    /**
     * Spawns a new ManFly at the given location.
     * This method creates a new instance of the ManFly actor and places it at the
     * provided location on the map.
     *
     * @param location The location where the new ManFly should be placed.
     * @return The newly spawned ManFly actor.
     */
    @Override
    public Actor spawnEntity(Location location)
    {
        Actor manFly = new ManFly();
        location.addActor(manFly);
        return manFly;
    }
}

package game.spawner;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Location;

/**
 * An interface for classes that handle the spawning of actors in the game.
 * This interface provides a contract for creating and spawning actors of a specified type
 * at a given location.
 *
 * @author: Gurgobind Singh
 *
 * @param <A> the type of actor that this spawner will create, extending from Actor
 */
public interface ActorSpawner<A extends Actor> {
    /**
     * Create and spawn a new actor of type A at the specified location.
     *
     * @param location the location where the new actor should spawn
     * @return the spawned actor of type A
     */
    A spawnActor(Location location);
}

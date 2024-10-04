package game.spawner;

import edu.monash.fit2099.engine.GameEntity;
import edu.monash.fit2099.engine.positions.Location;

/**
 * An interface for handling the spawning of entities in the game.
 * This interface defines a contract for creating and spawning entities of a specified type
 * at a given location.
 *
 * @param <E> the type of entity that this spawner will create, extending from GameEntity
 * @author Gurgobind Singh
 */
public interface EntitySpawner<E extends GameEntity> {
    /**
     * Creates and spawns a new entity of type E at the specified location.
     *
     * @param location the location where the new entity should spawn
     * @return the spawned entity of type E
     */
    E spawnEntity(Location location);
}

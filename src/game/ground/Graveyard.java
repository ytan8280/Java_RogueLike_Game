package game.ground;

import edu.monash.fit2099.engine.positions.Location;
import edu.monash.fit2099.engine.actors.Actor;
import game.entities.enemies.Spirit;
import game.entities.enemies.ManFly;
import game.spawner.SpawningGround;

/**
 * Represents a Graveyard spawning ground where specific actors can spawn.
 * This class extends the SpawningGround and defines spawn chances for the
 * Spirit and ManFly actor types. It specifies the map names associated with
 * each actor class for proper spawning.
 *
 * @author: Gurgobind Singh
 */
public class Graveyard extends SpawningGround <Actor> {

    /**
     * Creates a new Graveyard instance with predefined spawn chances for
     * Spirit and ManFly actors.
     */
    public Graveyard() {
        super('n', "Graveyard");
        addSpawnChance(Spirit.class, 20);  // 20% chance for Spirit
        addSpawnChance(ManFly.class, 15);   // 15% chance for ManFly
    }

    /**
     * Retrieves the name of the map associated with the given actor class.
     * This method returns the specific map name for the Spirit and ManFly
     * classes.
     *
     * @param actorClass the actor class for which to retrieve the map name
     * @return the name of the map associated with the actor class
     */
    @Override
    protected String getMapName(Class<? extends Actor> actorClass) {
        if (actorClass.equals(Spirit.class)) {
            return "Belurat, Tower Settlement";
        }
        else if (actorClass.equals(ManFly.class)) {
            return "Belurat Sewers";
        }
        return "";
    }

    /**
     * Spawns an actor at the specified location based on defined conditions.
     * This method can be implemented as needed to spawn a generic actor
     * or to handle specific spawning conditions.
     *
     * @param location the location where the actor should be spawned
     * @return the spawned actor, or null if not implemented
     */
    @Override
    public Actor spawnActor(Location location)
    {
        if (location.map().toString().equals("Belurat, Tower Settlement")) {
            return new Spirit();
        }
        else if (location.map().toString().equals("Belurat Sewers")) {
            return new ManFly();
        }
        return null;
    }

}

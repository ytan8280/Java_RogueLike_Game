package game.spawner;

import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.actors.Actor;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

/**
 * An abstract class representing a type of ground that can spawn actors.
 * This class maintains a mapping of actor classes to their spawn chances and
 * handles the spawning logic during each tick of the game. Subclasses should
 * define specific types of spawning grounds and the actors they can spawn.
 *
 * @author: Gurgobind Singh
 * @param <A> the type of actor that this ground will spawn
 */
public abstract class SpawningGround<A extends Actor> extends Ground implements ActorSpawner<A> {

    private static final Random random = new Random();
    protected Map<Class<? extends A>, Integer> spawnChances;

    /**
     * Constructs a SpawningGround instance.
     *
     * @param displayChar the character used to display this ground type on the map
     * @param name the name of this ground type
     */
    protected SpawningGround(char displayChar, String name) {
        super(displayChar, name);
        spawnChances = new HashMap<>();
    }

    /**
     * Adds a spawn chance for a specific actor class.
     *
     * @param actorClass the class of the actor to spawn
     * @param chance the spawn chance for this actor (0 to 100)
     */
    protected void addSpawnChance(Class<? extends A> actorClass, int chance) {
        spawnChances.put(actorClass, chance);
    }

    /**
     * Called on each tick of the game. Invokes the spawning logic for this ground.
     *
     * @param location the location of this ground in the game map
     */
    @Override
    public void tick(Location location) {
        super.tick(location);
        spawn(location);
    }

    /**
     * Spawns actors based on their defined spawn chances if the conditions are met.
     *
     * @param location the location where actors may be spawned
     */
    protected void spawn(Location location) {
        GameMap map = location.map();
        for (Map.Entry<Class<? extends A>, Integer> entry : spawnChances.entrySet()) {
            Class<? extends A> actorClass = entry.getKey();
            int chance = entry.getValue();
            if (map.toString().equals(getMapName(actorClass)) && random.nextInt(100) < chance) {
                if (!location.containsAnActor()) {
                    A actor = spawnActor(location);  // Uses the ActorSpawner interface method
                    if (actor != null) {
                        map.addActor(actor, location);
                    }
                }
            }
        }
    }

    /**
     * Retrieves the name of the map associated with the given actor class.
     * Subclasses must implement this method to specify their map name logic.
     *
     * @param actorClass the actor class for which to retrieve the map name
     * @return the name of the map associated with the actor class
     */
    protected abstract String getMapName(Class<? extends A> actorClass);
}

package game.ground;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.spawner.EntitySpawner;

import java.util.Random;

/**
 * A ground type representing a graveyard, where entities may spawn over time.
 * The Graveyard class extends the Ground class and provides functionality for spawning
 * actors based on a random chance. It utilizes an EntitySpawner to handle the spawning of
 * specific actors at the graveyard's location.
 * On each game tick, the graveyard will check if it should spawn an entity depending on the
 * configured spawn chance and whether the location is currently empty.
 *
 * @author Gurgobind Singh
 */
public class Graveyard extends Ground {

    /** A random number generator used to determine if an entity should spawn */
    private static final Random random = new Random();

    /** The spawner responsible for creating entities at the graveyard */
    private final EntitySpawner<Actor> ENTITY_SPAWNER;

    /** The chance of spawning an entity, represented as a percentage (0-100) */
    private final int SPAWN_CHANCE;

    /**
     * The boundary for random number generation (used for calculating chances).
     */
    private static final int BOUNDARY = 100;

    /**
     * Constructs a Graveyard object with a specified entity spawner and spawn chance.
     *
     * @param entitySpawner The spawner responsible for creating and placing entities in the graveyard.
     * @param spawnChance The chance of spawning an entity, represented as a percentage between 0 and 100.
     */
    public Graveyard(EntitySpawner<Actor> entitySpawner, int spawnChance) {
        super('n', "Graveyard");
        this.ENTITY_SPAWNER = entitySpawner;
        this.SPAWN_CHANCE = spawnChance;
    }

    /**
     * Ticks the graveyard and triggers the spawning process.
     * This method is called on each game tick, and it checks whether an entity should be spawned.
     * The spawn process is based on the configured spawn chance and whether the location is unoccupied.
     *
     * @param location The location of the graveyard on the map. This determines where the entity should be spawned.
     */
    @Override
    public void tick(Location location) {
        super.tick(location);
        spawn(location);
    }

    /**
     * Handles the spawning of an entity in the graveyard.
     * This method checks whether the spawn conditions are met (based on the spawn chance and absence
     * of an actor at the location). If so, it uses the provided entity spawner to spawn a new entity.
     *
     * @param location The location where the entity may be spawned.
     */
    private void spawn(Location location) {
        if (ENTITY_SPAWNER != null && random.nextInt(BOUNDARY) < SPAWN_CHANCE && !location.containsAnActor()) {
            ENTITY_SPAWNER.spawnEntity(location);
        }
    }
}

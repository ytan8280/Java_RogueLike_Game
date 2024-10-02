package game.utility;

import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.consumerables.FlaskOfHealing;
import game.consumerables.FlaskOfRejuvenation;
import game.consumerables.ShadowtreeFragment;
import game.entities.enemies.FurnaceGolem;
import game.ground.Gate;
import game.ground.Graveyard;
import game.weapons.GreatKnife;
import game.weapons.ShortSword;
import game.weapons.weaponArt.Lifesteal;
import game.weapons.weaponArt.Quickstep;

import java.util.Random;
import java.util.Map;
import java.util.HashMap;

/**
 * A utility class responsible for populating game maps with actors, items, and gates.
 * This class initializes the game world with predefined elements such as enemies, weapons, consumables,
 * and gates that connect different maps.
 * Created by:
 * @author Bryan Ong
 * modified by: Tan Yan Yi, Gurgobind Singh
 */
public class MapPopulator
{
    /**
     * A random number generator used for randomizing map content.
     */
    private static final Random random = new Random();

    /**
     * Populates the Gravesite map with actors, items, and gates.
     *
     * @param gravesiteMap The "Gravesite Plain" map to populate
     * @param towerMap The "Belurat, Tower Settlement" map
     * @param sewersMap The "Belurat Sewers" map
     */
    public void populateGameMap(GameMap gravesiteMap, GameMap towerMap, GameMap sewersMap) {
        // Add actors and items to Gravesite map
        gravesiteMap.at(42, 4).addActor(new FurnaceGolem());
        gravesiteMap.at(5, 8).addItem(new GreatKnife(new Lifesteal()));
        gravesiteMap.at(7, 8).addItem(new ShortSword(null));
        gravesiteMap.at(5, 9).addItem(new GreatKnife(new Quickstep()));
        gravesiteMap.at(6, 5).addItem(new FlaskOfHealing());
        gravesiteMap.at(8, 5).addItem(new FlaskOfRejuvenation());
        gravesiteMap.at(8, 4).addItem(new ShadowtreeFragment());
        gravesiteMap.at(27, 4).addItem(new ShadowtreeFragment());
        gravesiteMap.at(6, 4).addItem(new ShadowtreeFragment());
        gravesiteMap.at(40, 9).addItem(new ShadowtreeFragment());
        gravesiteMap.at(40, 0).addItem(new ShadowtreeFragment());

        // Setup gates
        setupGates(gravesiteMap, towerMap, sewersMap);
    }

    /**
     * Sets up gates between the Gravesite map and other maps (Tower and Sewers).
     * <p>
     * This method creates a mapping of destinations from the Gravesite map to the specified Tower
     * and Sewers maps. It also initializes return gates allowing travel back to the Gravesite
     * from the Tower and Sewers.
     *
     * @param gravesiteMap The map representing the Gravesite area
     * @param towerMap The map representing the Belurat, Tower Settlement area
     * @param sewersMap The map representing the Belurat Sewers area
     */
    private void setupGates(GameMap gravesiteMap, GameMap towerMap, GameMap sewersMap) {
        Map<GameMap, Location> gravesiteDestinations = new HashMap<>();
        // Set up gates for Gravesite to Tower and Sewers
        createDestinations(gravesiteDestinations, towerMap, 2, 6);
        createDestinations(gravesiteDestinations, sewersMap, 0, 6);
        gravesiteMap.at(44, 4).setGround(new Gate(gravesiteDestinations));

        // Set up return gates from Tower and Sewers to Gravesite
        Map<GameMap, Location> returnDestinations = createReturnDestinations(gravesiteMap, 44, 4);
        towerMap.at(2, 6).setGround(new Gate(returnDestinations));
        sewersMap.at(0, 6).setGround(new Gate(returnDestinations));
    }

    /**
     * Adds a destination to the given map of destinations.
     * <p>
     * This method updates the provided map by adding a new destination, consisting of the specified map
     * and its corresponding location defined by the x and y coordinates.
     *
     * @param destinations The map to which the new destination will be added
     * @param map The game map representing the destination
     * @param x The x-coordinate of the destination location in the map
     * @param y The y-coordinate of the destination location in the map
     */
    private void createDestinations(Map<GameMap, Location> destinations, GameMap map, int x, int y) {
        destinations.put(map, map.at(x, y));
    }

    /**
     * Creates return destinations for the gates.
     *
     * @param gravesiteMap The Gravesite map
     * @param x The x-coordinate for the Gravesite map
     * @param y The y-coordinate for the Gravesite map
     * @return A map of return destinations
     */
    private Map<GameMap, Location> createReturnDestinations(GameMap gravesiteMap, int x, int y) {
        Map<GameMap, Location> returnDestinations = new HashMap<>();
        returnDestinations.put(gravesiteMap, gravesiteMap.at(x, y));
        return returnDestinations;
    }

    /**
     * Places a specified number of Graveyards randomly on the given map.
     *
     * @param map The map where the graveyards will be placed
     * @param count The number of graveyards to place
     */
    public void placeRandomGraveyards(GameMap map, int count) {
        int width = map.getXRange().max();
        int height = map.getYRange().max();

        for (int i = 0; i < count; i++) {
            int x = random.nextInt(width + 1); // Random x-coordinate within map bounds
            int y = random.nextInt(height + 1); // Random y-coordinate within map bounds
            map.at(x, y).setGround(new Graveyard());
        }
    }

}

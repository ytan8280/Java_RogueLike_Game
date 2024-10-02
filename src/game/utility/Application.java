package game.utility;

import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.World;
import game.entities.Player;

/**
 * The main class to start the game.
 * This class creates the world, sets up the game map, and initializes various game entities.
 * It also defines the game's starting state and runs the main game loop.
 * Created by:
 * @author Adrian Kristanto
 * Modified by: Gurgobind Singh, Bryan Ong, Tan Yan Yi
 */
public class Application {

    public static void main(String[] args) {
        // Initialize the game world
        World world = new World(new Display());

        // Create map factory and populator
        GameMapFactory mapFactory = new GameMapFactory();
        MapPopulator mapPopulator = new MapPopulator();

        // Create game maps
        GameMap gravesiteMap = mapFactory.createGravesitePlain();
        GameMap beluratTowerMap = mapFactory.createBeluratTower();
        GameMap beluratSewersMap = mapFactory.createBeluratSewers();

        // Add maps to the world
        world.addGameMap(gravesiteMap);
        world.addGameMap(beluratTowerMap);
        world.addGameMap(beluratSewersMap);

        // BEHOLD, ELDEN THING!
        for (String line : FancyMessage.TITLE.split("\n")) {
            new Display().println(line);
            try {
                Thread.sleep(200); // Delay for visual effect
            } catch (Exception exception) {
                exception.printStackTrace();
            }
        }

        // Initialize player and add to the world
        Player player = new Player("Tarnished", '@', 150, 100, 5);
        world.addPlayer(player, gravesiteMap.at(7, 4)); // Start player in the Gravesite map

        // Populate the Gravesite map with items and actors
        mapPopulator.populateGameMap(gravesiteMap, beluratTowerMap, beluratSewersMap);

        // Place graveyards on Tower and Sewers maps
        mapPopulator.placeRandomGraveyards(beluratTowerMap, 5);
        mapPopulator.placeRandomGraveyards(beluratSewersMap, 5);

        // Start the game loop
        world.run();
    }
}

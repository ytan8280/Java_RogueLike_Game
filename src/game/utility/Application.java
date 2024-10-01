package game.utility;

import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.World;
import game.entities.Player;
/**
 * The main class to start the game.
 * This class creates the world, sets up the game map, and initializes various game entities, items, and player.
 * It also defines the game's starting state and runs the main game loop.
 * Created by:
 * @author Adrian Kristanto
 * Modified by: Gurgobind Singh, Bryan Ong
 *
 */
public class Application {

    /**
     * The main method that initializes and runs the game.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {

        World world = new World(new Display());

        GameMapFactory mapFactory = new GameMapFactory();
        MapPopulator mapPopulator = new MapPopulator();

        GameMap gravesiteMap = mapFactory.createGravesitePlain();
        world.addGameMap(gravesiteMap);

        // BEHOLD, ELDEN THING!
        for (String line : FancyMessage.TITLE.split("\n"))
        {
            new Display().println(line);
            try {
                Thread.sleep(200);
            } catch (Exception exception) {
                exception.printStackTrace();
            }
        }

        Player player = new Player("Tarnished", '@', 150, 100,5 );
        world.addPlayer(player, gravesiteMap.at(7, 4));

        mapPopulator.populateGameMap(gravesiteMap);

        world.run();
    }

}

package game.utility;

import java.util.Arrays;
import java.util.List;

import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.FancyGroundFactory;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.World;
import game.consumerables.FlaskOfHealing;
import game.consumerables.FlaskOfRejuvenation;
import game.consumerables.ShadowtreeFragment;
import game.entities.FurnaceGolem;
import game.entities.Player;
import game.ground.Dirt;
import game.ground.Floor;
import game.ground.Puddle;
import game.ground.Wall;
import game.weapons.GreatKnife;
import game.weapons.ShortSword;

/**
 * The main class to start the game.
 * This class creates the world, sets up the game map, and initializes various game entities, items, and player.
 * It also defines the game's starting state and runs the main game loop.
 * Created by:
 * @author Adrian Kristanto
 * Modified by: Gurgobind Singh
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

        FancyGroundFactory groundFactory = new FancyGroundFactory(new Dirt(),
                new Wall(), new Floor(), new Puddle());

        List<String> map = Arrays.asList(
                "..........~~~~~~~...~~~~~~~......~...........",
                "~..........~~~~~....~~~~~~...................",
                "~~.........~~~~.....~~~~~~...................",
                "~~~..#####..~~.....~~~~~~~...................",
                "~~~..#___#........~~~~~~~~~..................",
                "~~~..#___#.......~~~~~~.~~~..................",
                "~~~..##_##......~~~~~~.......................",
                "~~~~...........~~~~~~~...........~~..........",
                "~~~~~.........~~~~~~~~.......~~~~~~~.........",
                "~~~~~~.......~~~~~~~~~~.....~~~~~~~~.........");

        GameMap gameMap = new GameMap("Gravesite Plain", groundFactory, map);
        world.addGameMap(gameMap);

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
        world.addPlayer(player, gameMap.at(7, 4));

        gameMap.at(42, 4).addActor(new FurnaceGolem());
        gameMap.at(5, 8).addItem(new GreatKnife());
        gameMap.at(7, 8).addItem(new ShortSword());
        gameMap.at(5, 9).addItem(new GreatKnife());
        gameMap.at(6, 5).addItem(new FlaskOfHealing());
        gameMap.at(8, 5).addItem(new FlaskOfRejuvenation());
        gameMap.at(8, 4).addItem(new ShadowtreeFragment());
        gameMap.at(27, 4).addItem(new ShadowtreeFragment());
        gameMap.at(6, 4).addItem(new ShadowtreeFragment());
        gameMap.at(40, 9).addItem(new ShadowtreeFragment());
        gameMap.at(40, 0).addItem(new ShadowtreeFragment());

        world.run();
    }

}

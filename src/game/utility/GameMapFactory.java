package game.utility;

import edu.monash.fit2099.engine.positions.FancyGroundFactory;
import edu.monash.fit2099.engine.positions.GameMap;
import game.ground.Dirt;
import game.ground.Floor;
import game.ground.Puddle;
import game.ground.Wall;

import java.util.Arrays;
import java.util.List;

/**
 * This class sets up the game map of the game
 *
 * @author Bryan Ong
 *
 */
public class GameMapFactory {

    /**
     * Creates the "Gravesite Plain" map.
     *
     * @return GameMap representing the "Gravesite Plain"
     */
    public GameMap createGravesitePlain() {
        FancyGroundFactory groundFactory = new FancyGroundFactory(new Dirt(), new Wall(), new Floor(), new Puddle());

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

        return new GameMap("Gravesite Plain", groundFactory, map);
    }
}
package game.utility;

import edu.monash.fit2099.engine.positions.FancyGroundFactory;
import edu.monash.fit2099.engine.positions.GameMap;
import game.ground.Dirt;
import game.ground.Floor;
import game.ground.Puddle;
import game.ground.PoisonSwamp;
import game.ground.Wall;

import java.util.Arrays;
import java.util.List;

/**
 * A factory class for creating various game maps with predefined layouts.
 * Provides methods to generate different maps used in the game world.
 * Created by:
 * @author Bryan Ong
 * Modified by: Tan Yan Yi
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

    /**
     * Creates the "Belurat, Tower Settlement" map.
     *
     * @return GameMap representing the "Belurat, Tower Settlement"
     */
    public GameMap createBeluratTower() {
        FancyGroundFactory groundFactory = new FancyGroundFactory(new Dirt(), new Wall(), new Floor(), new Puddle());

        List<String> map = Arrays.asList(
                "###########........................##########",
                "#____#____#......................._____#____#",
                "#____#_.._#.#...~~~.......~~~....#____#____##",
                "###_~~____###...~~~..~~~..~~~...####______###",
                "###...____###..~~~~..~~~~..~~~...######_____#",
                "##~~###..####..~~~...~~~.....~~~..####..#####",
                "##__.....####..~~~.~~~~~..~~~....#####____###",
                "###..##..##.#..~~..~~~~~..~~~~....####~..####",
                "#....__..__.#..~~..~~~~~~..~~....__~~~~######",
                "###########....................##############");

        return new GameMap("Belurat, Tower Settlement", groundFactory, map);
    }

    /**
     * Creates the "Belurat Sewers" map.
     *
     * @return GameMap representing the "Belurat Sewers"
     */
    public GameMap createBeluratSewers() {
        FancyGroundFactory sewerFactory = new FancyGroundFactory(new Dirt(), new Wall(), new PoisonSwamp(), new Puddle());

        List<String> map = Arrays.asList(
                "##++++++#####++++++++~~~~~++++",
                "##+++++++###+++++++++~~~~~++++",
                "##++++++++++++++++++~~~~~~~++~",
                "###+++++++++++++++.~~~~~~~~.~~",
                "~~~~~.+++++~~~++++~~~~~~~~~..~",
                "~~~~~~~~~~~~~~~++++~~~~+++~...",
                "~~~~+~~~~~~~~~~+++++~~~~~~~###",
                "+~~~~++####~~~~~++++##.~++~###",
                "++~~+++#####~~~~~++###++~~~###",
                "+~~++++######~~~~++###++~~~###");

        return new GameMap("Belurat Sewers", sewerFactory, map);
    }
}

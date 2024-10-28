package game.utility;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.FancyGroundFactory;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.World;
import game.consumables.FlaskOfHealing;
import game.consumables.FlaskOfRejuvenation;
import game.consumables.ShadowtreeFragment;
import game.entities.Merchant;
import game.entities.Player;
import game.entities.SuspiciousTrader;
import game.entities.enemies.DancingLion;
import game.entities.enemies.FurnaceGolem;
import game.equipment.*;
import game.ground.Gate;
import game.ground.Graveyard;
import game.ground.Dirt;
import game.ground.Floor;
import game.ground.Puddle;
import game.ground.PoisonSwamp;
import game.ground.Wall;
import game.spawner.EntitySpawner;
import game.spawner.ManFlySpawner;
import game.spawner.SpiritSpawner;
import game.states.PlayerSnapshot;
import game.weapons.GreatKnife;
import game.weapons.ShortSword;
import game.weapons.weaponArt.Lifesteal;
import game.weapons.weaponArt.Memento;
import game.weapons.weaponArt.Quickstep;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

/**
 * The main class to start the game.
 * This class creates the world, sets up the game map, and initializes various game entities.
 * It also defines the game's starting state and runs the main game loop.
 * Created by:
 * @author Adrian Kristanto
 * Modified by: Gurgobind Singh, Bryan Ong, Tan Yan Yi
 */
public class Application {

    private static final Random random = new Random();

    public static void main(String[] args) {
        // Initialize the game world
        World world = new World(new Display());

        // Create game maps
        GameMap gravesiteMap = createGravesitePlain();
        GameMap beluratTowerMap = createBeluratTower();
        GameMap beluratSewersMap = createBeluratSewers();
        GameMap stagefrontMap = createStageFront();

        // Add game maps to the world
        world.addGameMap(gravesiteMap);
        world.addGameMap(beluratTowerMap);
        world.addGameMap(beluratSewersMap);
        world.addGameMap(stagefrontMap);

        // Display game title with delay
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

        // Populate the game maps with items and actors
        populateGameMap(gravesiteMap, beluratTowerMap, beluratSewersMap, stagefrontMap);

        // Place graveyards on Tower and Sewers maps
        placeRandomGraveyards(beluratTowerMap, 5, new SpiritSpawner(), 20);
        placeRandomGraveyards(beluratSewersMap, 5, new ManFlySpawner(), 15);


        // Start the game loop
        world.run();
    }

    /**
     * Creates the "Gravesite Plain" map.
     *
     * @return GameMap representing the "Gravesite Plain"
     */
    private static GameMap createGravesitePlain() {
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
    private static GameMap createBeluratTower() {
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
    private static GameMap createBeluratSewers() {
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

    /**
     * Creates the "Stagefront" map.
     *
     * @return GameMap representing the "Stagefront"
     */
    private static GameMap createStageFront(){
        FancyGroundFactory stagefrontFactory = new FancyGroundFactory(new Dirt(), new Wall(), new Puddle());

        List<String> map = Arrays.asList(
                "#################",
                "#~~~..........~~#",
                "#~~~...........~#",
                "#~~.............#",
                "#............~~~#",
                "#..........~~~~~#",
                "#######...#######");

        return new GameMap("StageFront", stagefrontFactory, map);
    }

    /**
     * Populates the game maps with actors, items, and gates.
     *
     * @param gravesiteMap    The "Gravesite Plain" map to populate
     * @param towerMap        The "Belurat, Tower Settlement" map
     * @param sewersMap       The "Belurat Sewers" map
     * @param stagefrontMap   The "Belurat Sewers" map
     */
    private static void populateGameMap(GameMap gravesiteMap, GameMap towerMap, GameMap sewersMap, GameMap stagefrontMap) {
        addItems(gravesiteMap);
        addActors(gravesiteMap, towerMap, stagefrontMap);
        setupGates(gravesiteMap, towerMap, sewersMap, stagefrontMap);
    }

    /**
     * Adds items to the specified map.
     *
     * @param gravesiteMap The map to which items will be added.
     */
    private static void addItems(GameMap gravesiteMap) {
        gravesiteMap.at(5, 8).addItem(new GreatKnife(new Memento(new PlayerSnapshot())));
        gravesiteMap.at(7, 8).addItem(new ShortSword(new Lifesteal()));
        gravesiteMap.at(5, 9).addItem(new GreatKnife(new Quickstep()));
        gravesiteMap.at(6, 5).addItem(new FlaskOfHealing());
        gravesiteMap.at(8, 5).addItem(new FlaskOfRejuvenation());
        gravesiteMap.at(8, 4).addItem(new ShadowtreeFragment());
        gravesiteMap.at(27, 4).addItem(new ShadowtreeFragment());
        gravesiteMap.at(4, 4).addItem(new ShadowtreeFragment());
        gravesiteMap.at(40, 9).addItem(new ShadowtreeFragment());
        gravesiteMap.at(40, 0).addItem(new ShadowtreeFragment());
    }

    /**
     * Adds actors to the specified map.
     *
     * @param gravesiteMap  The map to which actors will be added.
     * @param towerMap      The map to which actors will be added.
     * @param stagefrontMap The map to which actors will be added.
     */
    private static void addActors(GameMap gravesiteMap, GameMap towerMap ,GameMap stagefrontMap)
    {
        gravesiteMap.at(42, 4).addActor(new FurnaceGolem());
        Merchant merchant = new Merchant();
        merchant.addToShop(new FlaskOfHealing());
        merchant.addToShop(new IronHelmet());
        merchant.addToShop(new IronChestplate());
        merchant.addToShop(new IronLeggings());
        merchant.addToShop(new IronBoots());
        merchant.addToShop(new BandOfRegeneration());
        merchant.addToShop(new FireAmulet());
        merchant.addToShop(new RingOfValor());
        gravesiteMap.at(1, 6).addActor(merchant);
        gravesiteMap.at(6, 4).addActor(new SuspiciousTrader());
        stagefrontMap.at(10, 1).addActor(new DancingLion(towerMap));
    }

    /**
     * Sets up gates between the Gravesite map and other maps (Tower and Sewers).
     *
     * @param gravesiteMap    The map representing the Gravesite area
     * @param towerMap        The map representing the Belurat, Tower Settlement area
     * @param sewersMap       The map representing the Belurat Sewers area
     * @param stagefrontMap   The map representing the Stagefront area
     */
    private static void setupGates(GameMap gravesiteMap, GameMap towerMap, GameMap sewersMap, GameMap stagefrontMap) {
        // Set up gates for Gravesite to Tower and Sewers
        List<Destination> gravesiteDestinations = new ArrayList<>();
        createDestinations(gravesiteDestinations, towerMap, FancyMessage.BELURAT_TOWER_SETTLEMENT, 22, 9);
        createDestinations(gravesiteDestinations, sewersMap, FancyMessage.BELURAT_SEWERS, 0, 6);
        gravesiteMap.at(44, 4).setGround(new Gate(gravesiteDestinations));

        // Set up gates for Belurat Tower to Stage Front
        List<Destination> beluratTowerDestinations = new ArrayList<>();
        createDestinations(beluratTowerDestinations, stagefrontMap, FancyMessage.STAGEFRONT, 5,4 );
        towerMap.at(22, 0).setGround(new Gate(beluratTowerDestinations));

        List<Destination> returnDestinationsGravesite = new ArrayList<>();
        // Set up return gates from Tower and Sewers to Gravesite
        createDestinations(returnDestinationsGravesite, gravesiteMap, FancyMessage.GRAVESITE_PLAIN, 44, 4);
        towerMap.at(22, 9).setGround(new Gate(returnDestinationsGravesite));
        sewersMap.at(0, 6).setGround(new Gate(returnDestinationsGravesite));

    }

    /**
     * Adds a destination to the given list of destinations.
     *
     * @param destinations The list to which the new destination will be added
     * @param map          The game map representing the destination
     * @param x            The x-coordinate of the destination location in the map
     * @param y            The y-coordinate of the destination location in the map
     */
    private static void createDestinations(List<Destination> destinations, GameMap map, String fancyMessage, int x, int y) {
        destinations.add(new Destination(map.at(x, y), fancyMessage));
    }

    /**
     * Places a specified number of Graveyards randomly on the given map.
     * Each Graveyard has a chance to spawn entities over time, based on the provided entity spawner
     * and spawn chance. The graveyards will be placed at random x and y coordinates within the map's bounds.
     *
     * @param map          The map where the graveyards will be placed.
     * @param count        The number of graveyards to place on the map.
     * @param entitySpawner The entity spawner responsible for spawning entities in the graveyard.
     * @param spawnChance  The percentage chance (0-100) that a new entity will spawn on each tick in the graveyard.
     */
    private static void placeRandomGraveyards(GameMap map, int count, EntitySpawner<Actor> entitySpawner, int spawnChance) {
        int width = map.getXRange().max();
        int height = map.getYRange().max();

        for (int i = 0; i < count; i++) {
            int x = random.nextInt(width + 1);
            int y = random.nextInt(height + 1);
            map.at(x, y).setGround(new Graveyard(entitySpawner, spawnChance));
        }
    }

}

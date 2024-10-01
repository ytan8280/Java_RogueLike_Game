package game.utility;

import edu.monash.fit2099.engine.positions.GameMap;
import game.consumerables.FlaskOfHealing;
import game.consumerables.FlaskOfRejuvenation;
import game.consumerables.ShadowtreeFragment;
import game.entities.enemies.FurnaceGolem;
import game.weapons.GreatKnife;
import game.weapons.ShortSword;
import game.weapons.weaponArt.Lifesteal;
import game.weapons.weaponArt.Quickstep;

/**
 * This class initializes various game entities, items, and actors
 *
 * @author Bryan Ong
 *
 */
public class MapPopulator {

    /**
     * Populates the Gravesite map with actors and items.
     *
     * @param gravesiteMap The "Gravesite Plain" map to populate
     */
    public void populateGameMap(GameMap gravesiteMap) {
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

    }
}

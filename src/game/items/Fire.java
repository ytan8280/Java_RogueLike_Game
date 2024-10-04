package game.items;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.attributes.Ability;

/**
 * Class representing a Fire item that can exist in the game world.
 * Fire causes damage over time to actors that are not fire-resistant and
 * will extinguish after a set duration.
 * Created by:
 * @author Rawad El Nemr
 * @version 1.0.0
 */
public class Fire extends Item {
    private final Actor perpetrator;
    private int age;
    private final int fireDamage;
    private final GameMap map;

    /**
     * Constructor for the Fire item. Sets the display character and initializes the age.
     */
    public Fire(int age, int fireDamage, Actor perpetrator, GameMap map) {
        super("fire", 'w', false);
        this.perpetrator = perpetrator;
        this.age = age;
        this.fireDamage = fireDamage;
        this.map = map;
    }

    /**
     * Applies fire damage to an actor standing on fire. The actor takes damage unless they are fire-resistant,
     * and if the actor becomes unconscious due to the damage, the unconscious method is called with the perpetrator and map.
     *
     * @param actor the actor to apply damage to
     * @return a message describing the fire damage dealt and whether the actor becomes unconscious
     */
    public String applyFireDamage(Actor actor)
    {
        String result = "";

        actor.hurt(this.fireDamage);
        result += actor + " takes fire damage.";

        if (!actor.isConscious())
        {
            result += "\n"+ actor.unconscious(perpetrator, map);
        }

        return result;
    }


    /**
     * Called once per game turn to update the Fire's status.
     * Reduces the Fire's age and removes it from the map once its age reaches zero.
     * Damages any actor present in the Fire's location unless they are fire-resistant.
     *
     * @param currentLocation The location where the Fire exists in the game.
     */
    @Override
    public void tick(Location currentLocation) {
        super.tick(currentLocation);
        if (this.age <= 0) {
            currentLocation.removeItem(this);
            return;
        }
        Display display = new Display();
        if (currentLocation.containsAnActor() && !currentLocation.getActor().hasCapability(Ability.FIRE_RESISTANT)) {
            display.println(this.applyFireDamage(currentLocation.getActor()));
        }
        this.age--;
    }
}

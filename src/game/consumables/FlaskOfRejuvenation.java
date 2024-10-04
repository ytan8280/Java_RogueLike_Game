package game.consumables;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.GameMap;

/**
 * Class representing a Flask of Rejuvenation that restores mana when consumed.
 *
 * This class extends the Consumable class, providing a specific implementation for a consumable item that restores
 * the mana of the actor using it. The Flask of Rejuvenation has a limited number of charges and can be used to restore mana
 * multiple times until the charges are depleted. Once all charges are used up, attempting to consume the flask will result
 * in a message indicating that the flask is empty.
 *
 * @author Gurgobind Singh
 * Modified by: Rawad El Nemr
 */
public class FlaskOfRejuvenation extends ConsumableItem implements Consumable
{

    /**
     * The number of remaining charges of the flask.
     */
    private int charges;

    /**
     * The amount of mana to restore when the flask is consumed.
     * This value is constant and cannot be changed after initialization.
     */
    private final int RESTORE_MANA = 100; // Restore the actor's mana by 100

    /**
     * Constructor.
     *
     * Initializes a new Flask of Rejuvenation with a specified display character and sets the initial number of charges to 3.
     * The flask is portable and can be picked up and used by actors in the game.
     *
     */
    public FlaskOfRejuvenation()
    {
        super("Flask of Rejuvenation", 'o', true);
        this.charges = 3;  // Initialize with 3 charges
    }

    /**
     * Consumes the flask, restoring 100 mana to the actor if there are charges remaining.
     * If the flask has charges left, the method restores 100 mana to the actor and decrements the charge count.
     * If there are no charges remaining, it prints a message indicating that the flask is empty.
     *
     * @param actor the actor consuming the flask
     * @param map the game map where the consumption takes place
     * @return a message describing the result of consuming the flask
     */
    @Override
    public String consume(Actor actor, GameMap map)
    {
        if (charges > 0)
        {
            actor.modifyAttribute(BaseActorAttributes.MANA, ActorAttributeOperations.INCREASE, RESTORE_MANA);
            charges--;
            return  "Flask Of Rejuvenation consumed by " + actor + ". " + actor + " feels rejuvenated. ";
        } else {
            return "Flask Of Rejuvenation is empty. ";
        }
    }

}

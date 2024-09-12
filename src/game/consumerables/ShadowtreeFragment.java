package game.consumerables;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.items.Item;
import game.attributes.ExtendedBaseActorAttributes;

/**
 * Class representing a Shadowtree Fragment that blesses the actor when consumed.
 *
 * This class extends the Consumable class, providing a specific implementation for a consumable item
 * that increases the actor's maximum hit points, maximum mana, and maximum strength points upon consumption.
 * Once consumed, the Shadowtree Fragment will disappear from the actor's inventory.
 *
 * @author Gurgobind Singh
 */
public class ShadowtreeFragment extends ConsumableItem
{

    /**
     * The amount by which to increase the actor's maximum hit points.
     */
    private final int MAX_HIT_POINTS_INCREASES = 50;

    /**
     * The amount by which to increase the actor's maximum mana.
     */
    private final int MAX_MANA_INCREASES = 25;

    /**
     * The amount by which to increase the actor's maximum strength.
     */
    private final int MAX_STRENGTH_INCREASES = 5;

    /**
     * Constructor.
     *
     * Initializes a new Shadowtree Fragment with a specified display character
     * The fragment is portable and can be picked up and used by actors in the game.
     *
     */
    public ShadowtreeFragment()
    {
        super("Shadowtree Fragment", 'e', true);
    }

    /**
     * Consumes the fragment, increasing the actor's maximum hit points, maximum mana, and maximum strength.
     * The fragment is removed from the actor's inventory once consumed.
     *
     * @param actor the actor consuming the fragment
     * @param item the item being consumed (e.g., this fragment)
     * @return a message describing the result of consuming the fragment, including the changes to the actor's attributes
     */
    @Override
    public String consume(Actor actor, Item item)
    {
        actor.modifyAttributeMaximum(BaseActorAttributes.HEALTH, ActorAttributeOperations.INCREASE, MAX_HIT_POINTS_INCREASES);
        actor.modifyAttributeMaximum(BaseActorAttributes.MANA, ActorAttributeOperations.INCREASE, MAX_MANA_INCREASES);
        actor.modifyAttributeMaximum(ExtendedBaseActorAttributes.STRENGTH, ActorAttributeOperations.INCREASE, MAX_STRENGTH_INCREASES);
        actor.removeItemFromInventory(item); // Remove the fragment from the actor's inventory

        return item + " consumed by " + actor + ". " + actor + " feels stronger. ";
    }

}

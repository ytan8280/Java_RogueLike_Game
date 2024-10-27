package game.consumables;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.SellAction;
import game.attributes.Ability;
import game.attributes.ExtendedBaseActorAttributes;
import game.merchant.Sellable;

/**
 * Class representing a Shadowtree Fragment that blesses the actor when consumed.
 *
 * This class extends the Consumable class, providing a specific implementation for a consumable item
 * that increases the actor's maximum hit points, maximum mana, and maximum strength points upon consumption.
 * Once consumed, the Shadowtree Fragment will disappear from the actor's inventory.
 *
 * @author Gurgobind Singh
 * Modified by: Rawad El Nemr
 */
public class ShadowtreeFragment extends ConsumableItem implements Sellable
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
     * @param map the game map where the consumption takes place
     * @return a message describing the result of consuming the fragment, including the changes to the actor's attributes
     */
    @Override
    public String consume(Actor actor, GameMap map)
    {
        actor.modifyAttributeMaximum(BaseActorAttributes.HEALTH, ActorAttributeOperations.INCREASE, MAX_HIT_POINTS_INCREASES);
        actor.modifyAttributeMaximum(BaseActorAttributes.MANA, ActorAttributeOperations.INCREASE, MAX_MANA_INCREASES);
        actor.modifyAttributeMaximum(ExtendedBaseActorAttributes.STRENGTH, ActorAttributeOperations.INCREASE, MAX_STRENGTH_INCREASES);
        actor.removeItemFromInventory(this); // Remove the fragment from the actor's inventory

        return "Shadowtree Fragment consumed by " + actor + ". " + actor + " feels stronger. ";
    }

    /**
     * Returns the sell price of the Shadowtree Fragment.
     *
     * @return the price at which the fragment can be sold
     */
    @Override
    public int getSellPrice() {
        return 15;
    }

    /**
     * Executes the sell action for the Shadowtree Fragment.
     * Transfers the fragment from the seller to the buyer and adds the price to the seller's balance.
     *
     * @param buyer  the actor buying the fragment
     * @param seller the actor selling the fragment
     * @param map    the game map where the transaction takes place
     * @return a message indicating the transaction result
     */
    @Override
    public String sell(Actor buyer, Actor seller, GameMap map) {
        seller.removeItemFromInventory(this);
        buyer.addItemToInventory(this);
        seller.addBalance(getSellPrice());
        return seller + " sold " + this + " to " + buyer;
    }

    /**
     * Determines the allowable actions for this consumable item, including selling.
     *
     * @param otherActor the actor whose actions are being evaluated
     * @param location   the location where the actions are evaluated
     * @return an ActionList containing the allowable actions for the actor
     */
    @Override
    public ActionList allowableActions(Actor otherActor, Location location) {
        ActionList actions = super.allowableActions(otherActor, location);
        if (otherActor.hasCapability(Ability.CAN_BE_SOLD_TO)) {
            actions.add(new SellAction(otherActor, this));
        }
        return actions;
    }
}

package game.consumables;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.BuyAction;
import game.actions.SellAction;
import game.attributes.Ability;
import game.merchant.Buyable;
import game.merchant.Sellable;
import game.merchant.Trader;

/**
 * Class representing a Flask of Healing that can heal the actor when consumed.
 *
 * This class extends the Consumable class, providing a specific implementation for a consumable item that restores
 * the health of the actor using it. The Flask of Healing has a limited number of charges and can be used to heal the actor
 * multiple times until the charges are depleted. Once all charges are used up, attempting to consume the flask will result
 * in a message indicating that the flask is empty.
 *
 * @author Gurgobind Singh
 * Modified by: Rawad El Nemr
 */
public class FlaskOfHealing extends ConsumableItem implements Buyable, Sellable
{

    /**
     * The number of remaining charges of the flask.
     */
    private int charges;

    /**
     * The amount of hit points to heal when the flask is consumed.
     * This value is constant and cannot be changed after initialization.
     */
    private final int HEALING_HIT_POINTS = 150; // Heal the actor by 150 hit points

    /**
     * Constructor.
     *
     * Initializes a new Flask of Healing with a specified display character and sets the initial number of charges to 5.
     * The flask is portable and can be picked up and used by actors in the game.
     */
    public FlaskOfHealing()
    {
        super("Flask of Healing", 'u', true);
        this.charges = 5;  // Initialize with 5 charges
    }

    /**
     * Consumes the flask, healing the actor by 150 hit points if there are charges remaining.
     * If the flask has charges left, the method heals the actor by 150 hit points and decrements the charge count.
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
            actor.heal(HEALING_HIT_POINTS);
            charges--;
            return "Flask Of Healing consumed by " + actor + ". " + actor + " is healed. ";
        } else {
            return "Flask Of Healing is empty. ";
        }
    }

    /**
     * Returns the buy price of the Flask of Healing.
     *
     * @return the price at which the flask can be bought
     */
    @Override
    public int getBuyPrice() {
        return 10;
    }

    /**
     * Executes the buy action for the Flask of Healing.
     * Transfers the flask from the seller to the buyer and deducts the price from the buyer's balance.
     *
     * @param buyer  the actor buying the flask
     * @param seller the actor selling the flask
     * @param map    the game map where the transaction takes place
     * @return a message indicating the transaction result
     */
    @Override
    public String buy(Actor buyer, Trader seller, GameMap map) {
        seller.removeFromShop(this);
        buyer.addItemToInventory(this);
        buyer.deductBalance(getBuyPrice());
        return buyer + " bought " + this + " from " + seller;
    }

    /**
     * Returns the sell price of the Flask of Healing.
     *
     * @return the price at which the flask can be sold
     */
    @Override
    public int getSellPrice() {
        return 7;
    }

    /**
     * Executes the sell action for the Flask of Healing.
     * Transfers the flask from the seller to the buyer and adds the price to the seller's balance.
     *
     * @param buyer  the actor buying the flask
     * @param seller the actor selling the flask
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

package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.merchant.Sellable;

/**
 * Represents an action for an Actor to sell an item to another Actor.
 */
public class SellAction extends Action {
    private final Actor buyer;
    private final Sellable sellable;

    /**
     * Constructor.
     *
     * @param buyer the Actor buying the item
     * @param sellable the item to be sold
     */
    public SellAction(Actor buyer, Sellable sellable) {
        this.buyer = buyer;
        this.sellable = sellable;
    }

    /**
     * Executes the sell action, allowing the seller to sell an item to the buyer.
     *
     * @param seller the Actor selling the item
     * @param map the GameMap where the action occurs
     * @return a description of the action outcome
     */
    @Override
    public String execute(Actor seller, GameMap map) {
        return seller + " sold " + this + " to " + buyer + sellable.sell(buyer, seller, map);
    }

    /**
     * Returns a string description for the menu, describing the sell action.
     *
     * @param seller the Actor performing the action
     * @return a string description of the sell action
     */
    @Override
    public String menuDescription(Actor seller) {
        return seller + " sells " + sellable + " to " + buyer + " for " + sellable.getSellPrice();
    }
}

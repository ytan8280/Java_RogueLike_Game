package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.merchant.Buyable;
import game.merchant.Trader;

/**
 * Represents an action for an Actor to buy an item from a Trader.
 */
public class BuyAction extends Action {
    private final Trader seller;
    private final Buyable buyable;

    /**
     * Constructor.
     *
     * @param seller the Trader selling the item
     * @param buyable the item to be bought
     */
    public BuyAction(Trader seller, Buyable buyable) {
        this.seller = seller;
        this.buyable = buyable;
    }

    /**
     * Executes the buy action, allowing the buyer to purchase an item from the seller.
     *
     * @param buyer the Actor buying the item
     * @param map the GameMap where the action occurs
     * @return a description of the action outcome
     */
    @Override
    public String execute(Actor buyer, GameMap map) {
        return buyer + " bought " + this + " from " + seller + buyable.buy(buyer, seller, map);
    }

    /**
     * Returns a string description for the menu, describing the buy action.
     *
     * @param buyer the Actor performing the action
     * @return a string description of the buy action
     */
    @Override
    public String menuDescription(Actor buyer) {
        return buyer + " buys " + buyable + " from " + seller + " for " + buyable.getBuyPrice();
    }
}

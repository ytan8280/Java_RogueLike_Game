package game.merchant;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

/**
 * Represents an item that can be bought by an Actor from a Trader.
 */
public interface Buyable {

    /**
     * Gets the buy price of the item.
     *
     * @return the buy price of the item
     */
    int getBuyPrice();

    /**
     * Performs the buying action, allowing an Actor to buy the item from a Trader.
     *
     * @param buyer the Actor buying the item
     * @param seller the Trader selling the item
     * @param map the GameMap where the action occurs
     * @return a description of the buy action outcome
     */
    String buy(Actor buyer, Trader seller, GameMap map);
}

package game.merchant;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

/**
 * Represents an item that can be sold by an Actor to another Actor.
 */
public interface Sellable {

    /**
     * Gets the sell price of the item.
     *
     * @return the sell price of the item
     */
    int getSellPrice();

    /**
     * Performs the selling action, allowing an Actor to sell the item to another Actor.
     *
     * @param buyer the Actor buying the item
     * @param seller the Actor selling the item
     * @param map the GameMap where the action occurs
     * @return a description of the sell action outcome
     */
    String sell(Actor buyer, Actor seller, GameMap map);
}

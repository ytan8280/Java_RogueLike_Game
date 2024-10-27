package game.items;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

/**
 * Represents a tradeable item within the game that can be exchanged or traded by an {@link Actor}.
 * Classes implementing this interface should define specific trade behavior, allowing interactions
 * with actors who initiate trade actions on compatible game maps.
 *
 * This interface provides a standardized `trade` method, facilitating flexibility and future
 * extensions for tradeable items within the game environment.
 *
 * @author: Tan Yan Yi
 */
public interface Tradeable {

    /**
     * Executes the trade action for the specified actor on the given map.
     * Implementing classes should define the specific trading behavior,
     * including any conditions, effects, or items exchanged as part of the trade.
     *
     * @param actor the {@link Actor} initiating the trade
     * @param map the {@link GameMap} where the trade is taking place
     * @return a string message detailing the result of the trade action, including any items received,
     *         effects triggered, or relevant status updates
     */
    String trade(Actor actor, GameMap map);
}

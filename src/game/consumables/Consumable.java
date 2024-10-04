package game.consumables;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

/**
 * Interface representing a consumable item in the game world.
 * The Consumable interface defines the contract for any entity that can be consumed by actors.
 * Classes implementing this interface must provide their own implementation of the consume method,
 * which defines the behavior and effects when the consumable is used by an actor within the game.
 *
 * @author Gurgobind Singh
 * Modified by: Rawad El Nemr
 */
public interface Consumable
{
    /**
     * This method is called when an actor consumes the consumable.
     * Implementations of this method should define the effects of the consumable on the actor
     * and may optionally affect the game map.
     *
     * @param actor the actor consuming the item
     * @param map the game map where the consumption takes place
     * @return a string describing the result of the consumption
     */
    String consume(Actor actor, GameMap map);
}

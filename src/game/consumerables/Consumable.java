package game.consumerables;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

/**
 * Interface representing a consumable item in the game world.
 * The Consumable interface defines the contract for any item and non-item that can be consumed by actors.
 * Classes implementing this interface must provide their own implementation of the consume(Actor) method,
 * which specifies the behavior that occurs when the item is consumed.
 *
 * @author Gurgobind Singh
 */
public interface Consumable
{
    String consume(Actor actor, GameMap map);
}

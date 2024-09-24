package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.consumerables.Consumable;

/**
 * Class representing an action where an actor consumes a consumable item or other consumable object.
 * This action triggers the specific consume behavior defined by the consumable.
 * This class handles the mechanics of allowing an actor to consume an item or object that implements
 * the Consumable interface, and returns the result of the consumption.
 * The menuDescription method provides a string representation for the action menu.
 *
 * @author Gurgobind
 */
public class ConsumeAction extends Action
{

    /**
     * The consumable object to be consumed.
     */
    private final Consumable consumable;

    /**
     * The actor performing the action.
     */
    private final Actor actor;

    /**
     * Constructor to create a new ConsumeAction.
     *
     * @param actor the actor performing the action
     * @param consumable the consumable item or object to be consumed
     */
    public ConsumeAction(Actor actor, Consumable consumable) {
        this.actor = actor;
        this.consumable = consumable;
    }

    /**
     * Executes the consumption action.
     * Triggers the consume behavior of the consumable object, affecting the actor performing the action.
     *
     * @param actor the actor performing the action
     * @param map the game map where the action takes place
     * @return a string description of the result of consuming the item or object
     */
    @Override
    public String execute(Actor actor, GameMap map)
    {
        return consumable.consume(actor, map);
    }

    /**
     * Returns a description of this action for the menu.
     * Provides a simple string describing the consumption action in the game menu.
     *
     * @param actor the actor performing the action
     * @return a string that describes the consumption action
     */
    @Override
    public String menuDescription(Actor actor)
    {
        return actor + " consumes " + consumable;
    }
}

package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.consumerables.ConsumableItem;

/**
 * Class representing an action where an actor consumes a consumable item.
 * This action will trigger the item's specific consume behavior.
 *
 * @author Gurgobind Singh
 */
public class ConsumeAction extends Action
{
    /**
     * The consumable item to be consumed.
     */
    private ConsumableItem consumable;

    /**
     * The actor performing the action.
     */
    private Actor actor;

    /**
     * Constructor.
     *
     * @param actor the actor performing the action
     * @param consumable the consumable item to be consumed
     */
    public ConsumeAction(Actor actor, ConsumableItem consumable)
    {
        this.actor = actor;
        this.consumable = consumable;
    }

    /**
     * Executes the action of consuming the consumable item.
     *
     * @param actor the actor performing the action
     * @param map the map the actor is on
     * @return a description of the result of consuming the item
     */
    @Override
    public String execute (Actor actor, GameMap map)
    {
        return consumable.consume(actor, consumable);
    }

    /**
     * Returns a description of the action for display in the menu.
     *
     * @param actor the actor performing the action
     * @return a string describing the consumption action
     */
    @Override
    public String menuDescription (Actor actor){
        return actor + " consumes " + consumable;
    }
}

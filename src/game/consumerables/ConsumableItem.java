package game.consumerables;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.items.*;
import edu.monash.fit2099.engine.actors.Actor;
import game.actions.ConsumeAction;

/**
 * Abstract class representing a consumable item in the game world.
 *
 * This class extends the Item class to provide a base for items that can be consumed by actors.
 * Consumable items have a defined behavior when they are consumed, which is specified by subclasses.
 * The Consumable class ensures that any item that can be consumed has a name, a display character,
 * and is portable, adhering to the structure and behavior expected from any item in the game world.
 *
 * @author Gurgobind Singh
 */
public abstract class ConsumableItem extends Item
{

    /**
     * Constructor.
     *
     * Initializes a new Consumable item with the specified name, display character, and portability.
     * This constructor calls the superclass constructor to set the common attributes of all items,
     * including the consumable items. Consumable items are intended to be items that can be picked up,
     * carried, and used by actors in the game.
     *
     *
     * @param name the name of this Consumable item
     * @param displayChar the character to use to represent this item if it is on the ground
     * @param portable true if and only if the Item can be picked up
     */
    public ConsumableItem(String name, char displayChar, boolean portable)
    {
        super(name, displayChar, portable);
    }

    /**
     * Abstract method to consume the item.
     *
     * Subclasses of Consumable must implement this method to define their specific consumption behavior.
     * When an item is consumed, it performs an action that affects the actor consuming it, such as restoring health
     * or mana, or applying a status effect. The exact behavior of the consume method will depend on the subclass's
     * implementation and the item type.
     *
     *
     * @param actor the actor consuming the item
     * @param item the item being consumed
     * @return a description of what happens when the item is consumed
     */
    public abstract String consume(Actor actor, Item item);

    /**
     * Provides the allowable actions for this item.
     *
     * This method overrides the default behavior to allow actors to consume the item by adding a ConsumeAction
     * to the action list. If the item is portable and can be consumed by the actor, it will appear as an available
     * action for the actor to perform.
     *
     * @param actor the actor that may perform actions on this item
     * @return an action list containing the available actions for this item
     */
    @Override
    public ActionList allowableActions (Actor actor)
    {
        ActionList action = new ActionList(new ConsumeAction(actor, this));
        return action;
    }

}

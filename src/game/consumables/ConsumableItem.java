package game.consumables;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.items.*;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.actions.ConsumeAction;

/**
 * Abstract class representing a consumable item in the game world.
 * This class extends the Item class to provide a base for items that can be consumed by actors.
 * Consumable items have a defined behavior when they are consumed, which is specified by subclasses.
 * The Consumable class ensures that any item that can be consumed has a name, a display character,
 * and is portable, adhering to the structure and behavior expected from any item in the game world.
 *
 * @author Gurgobind Singh
 * Modified by: Rawad El Nemr
 */

public abstract class ConsumableItem extends Item implements Consumable
{

    /**
     * Constructor for a consumable item.
     * Initializes a consumable item with the specified name, display character, and portability.
     * This constructor is used by subclasses to create specific types of consumable items.
     *
     * @param name        the name of the consumable item
     * @param displayChar the character used to represent the item on the game map
     * @param portable    whether the item can be picked up and carried by actors
     */
    public ConsumableItem(String name, char displayChar, boolean portable)
    {
        super(name, displayChar, portable);
    }

    /**
     * Returns an ActionList of allowable actions for the consumable item.
     * This method specifies the actions that can be performed on the consumable item by a given actor.
     * By default, the only allowable action for consumable items is the ConsumeAction,
     * which allows an actor to consume the item.
     *
     * @param actor the actor interacting with the consumable item
     * @return an ActionList containing the ConsumeAction for the consumable item
     */
    @Override
    public ActionList allowableActions(Actor actor)
    {
        ActionList actions = new ActionList();
        actions.add(new ConsumeAction(actor, this)); // Adds a consume action for the item
        return actions;
    }

    /**
     * Abstract method that defines the consumption behavior of the consumable item.
     * Implementing classes must define what happens when an actor consumes the item.
     * The implementation should specify the effects of the item on the actor, such as
     * healing, mana restoration, or any other effect.
     *
     * @param actor the actor consuming the item
     * @param map the game map where the consumption takes place
     * @return a string describing the result of the consumption
     */
    @Override
    public abstract String consume(Actor actor, GameMap map);

}
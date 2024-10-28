package edu.monash.fit2099.engine.actors.equipment;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

/**
 * Represents an action for unequipping an equippable item from an actor.
 * This action allows an actor to unequip an item that implements the {@link Equippable} interface.
 */
public class UnequipAction extends Action {

    /**
     * The item to be unequipped by the actor.
     */
    private final Equippable equippable;

    /**
     * Constructor for UnequipAction.
     *
     * @param equippable the item to be unequipped by the actor
     */
    public UnequipAction(Equippable equippable) {
        this.equippable = equippable;
    }

    /**
     * Executes the unequip action, causing the actor to remove the equipped item.
     * Calls the onUnequip method on the equippable item, passing in the actor and game map.
     *
     * @param actor the actor performing the action
     * @param map the game map where the action is being performed
     * @return a descriptive string indicating that the actor has unequipped the item
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        equippable.onUnequip(actor, map);
        return actor + " unequipped " + equippable;
    }

    /**
     * Returns a description of this unequip action to be displayed in the menu.
     *
     * @param actor the actor performing the action
     * @return a string describing the action for the menu
     */
    @Override
    public String menuDescription(Actor actor) {
        return actor + " unequips " + equippable;
    }
}

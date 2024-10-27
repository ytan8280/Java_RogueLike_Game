package edu.monash.fit2099.engine.actors.equipment;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

/**
 * Represents an action for equipping an equippable item to an actor.
 * This action allows an actor to equip an item that implements the {@link Equippable} interface.
 */
public class EquipAction extends Action {

    /**
     * The item to be equipped by the actor.
     */
    private final Equippable equippable;

    /**
     * Constructor for EquipAction.
     *
     * @param equippable the item to be equipped by the actor
     */
    public EquipAction(Equippable equippable) {
        this.equippable = equippable;
    }

    /**
     * Executes the equip action, causing the actor to equip the item.
     * Calls the onEquip method on the equippable item, passing in the actor and game map.
     *
     * @param actor the actor performing the action
     * @param map the game map where the action is being performed
     * @return a descriptive string indicating that the actor has equipped the item
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        equippable.onEquip(actor, map);
        return actor + " equipped " + equippable;
    }

    /**
     * Returns a description of this equip action to be displayed in the menu.
     *
     * @param actor the actor performing the action
     * @return a string describing the action for the menu
     */
    @Override
    public String menuDescription(Actor actor) {
        return actor + " equips " + equippable;
    }
}

package game.equipment;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.equipment.EquipAction;
import edu.monash.fit2099.engine.actors.equipment.Equippable;
import edu.monash.fit2099.engine.actors.equipment.UnequipAction;
import edu.monash.fit2099.engine.items.DropAction;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;

/**
 * Abstract class representing a chestplate that can be equipped by an actor.
 * This class extends the Item class and implements the Equippable interface.
 * It provides methods for equipping and unequipping the chestplate as well as managing allowable actions.
 */
public abstract class Chestplate extends Item implements Equippable {

    /**
     * Constructor.
     * Initializes the chestplate item with a name, display character, and portability.
     *
     * @param name         the name of this Item
     * @param displayChar  the character to use to represent this item if it is on the ground
     * @param portable     true if and only if the Item can be picked up
     */
    public Chestplate(String name, char displayChar, boolean portable) {
        super(name, displayChar, portable);
    }

    /**
     * Called when the chestplate is equipped by an actor.
     * It sets the chestplate in the actor's equipment.
     *
     * @param actor the actor equipping this chestplate
     * @param map   the map where the actor is located
     */
    @Override
    public void onEquip(Actor actor, GameMap map) {
        actor.getEquipment().setChestplate(this);
    }

    /**
     * Called when the chestplate is unequipped by an actor.
     * It removes the chestplate from the actor's equipment.
     *
     * @param actor the actor unequipping this chestplate
     * @param map   the map where the actor is located
     */
    @Override
    public void onUnequip(Actor actor, GameMap map) {
        actor.getEquipment().setChestplate(null);
    }

    /**
     * Returns a list of allowable actions for the actor owning this chestplate.
     * It includes options to equip or unequip the chestplate based on the current state.
     *
     * @param owner the actor that owns this chestplate
     * @return an ActionList containing the actions that can be performed with this chestplate
     */
    @Override
    public ActionList allowableActions(Actor owner) {
        ActionList actions = super.allowableActions(owner);
        if (owner.getEquipment().getChestplate() == this) {
            actions.add(new UnequipAction(this));
        } else {
            actions.add(new EquipAction(this));
        }
        return actions;
    }

    /**
     * Returns the drop action for this chestplate.
     * If the chestplate is currently equipped, it returns null, indicating that it cannot be dropped.
     *
     * @param actor the actor attempting to drop this chestplate
     * @return the DropAction if the chestplate can be dropped, or null if it is equipped
     */
    @Override
    public DropAction getDropAction(Actor actor) {
        if (actor.getEquipment().getChestplate() == this) {
            return null; // Cannot drop equipped chestplate
        }
        return super.getDropAction(actor);
    }
}

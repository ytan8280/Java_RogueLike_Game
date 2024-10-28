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
 * Abstract class representing an accessory item that can be equipped by an actor.
 * This class extends the Item class and implements the Equippable interface.
 * It provides methods for equipping and unequipping the accessory as well as managing allowable actions.
 */
public abstract class Accessory extends Item implements Equippable {

    /**
     * Constructor.
     * Initializes the accessory item with a name, display character, and portability.
     *
     * @param name         the name of this Item
     * @param displayChar  the character to use to represent this item if it is on the ground
     * @param portable     true if and only if the Item can be picked up
     */
    public Accessory(String name, char displayChar, boolean portable) {
        super(name, displayChar, portable);
    }

    /**
     * Called when the accessory is equipped by an actor.
     * It adds the accessory to the actor's equipment.
     *
     * @param actor the actor equipping this accessory
     * @param map   the map where the actor is located
     */
    @Override
    public void onEquip(Actor actor, GameMap map) {
        actor.getEquipment().addAccessory(this);
    }

    /**
     * Called when the accessory is unequipped by an actor.
     * It removes the accessory from the actor's equipment.
     *
     * @param actor the actor unequipping this accessory
     * @param map   the map where the actor is located
     */
    @Override
    public void onUnequip(Actor actor, GameMap map) {
        actor.getEquipment().removeAccessory(this);
    }

    /**
     * Returns a list of allowable actions for the actor owning this accessory.
     * It includes options to equip or unequip the accessory based on the current state.
     *
     * @param owner the actor that owns this accessory
     * @return an ActionList containing the actions that can be performed with this accessory
     */
    @Override
    public ActionList allowableActions(Actor owner) {
        ActionList actions = super.allowableActions(owner);
        if (owner.getEquipment().getAccessories().contains(this)) {
            actions.add(new UnequipAction(this));
        } else {
            actions.add(new EquipAction(this));
        }
        return actions;
    }

    /**
     * Returns the drop action for this accessory.
     * If the accessory is currently equipped, it returns null, indicating that it cannot be dropped.
     *
     * @param actor the actor attempting to drop this accessory
     * @return the DropAction if the accessory can be dropped, or null if it is equipped
     */
    @Override
    public DropAction getDropAction(Actor actor) {
        if (actor.getEquipment().getAccessories().contains(this)) {
            return null; // Cannot drop equipped accessories
        }
        return super.getDropAction(actor);
    }
}

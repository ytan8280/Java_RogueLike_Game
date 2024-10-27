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
 * Abstract class representing a pair of boots that can be equipped by an actor.
 * This class extends the Item class and implements the Equippable interface.
 * It provides methods for equipping and unequipping the boots as well as managing allowable actions.
 */
public abstract class Boots extends Item implements Equippable {

    /**
     * Constructor.
     * Initializes the boots item with a name, display character, and portability.
     *
     * @param name         the name of this Item
     * @param displayChar  the character to use to represent this item if it is on the ground
     * @param portable     true if and only if the Item can be picked up
     */
    public Boots(String name, char displayChar, boolean portable) {
        super(name, displayChar, portable);
    }

    /**
     * Called when the boots are equipped by an actor.
     * It sets the boots in the actor's equipment.
     *
     * @param actor the actor equipping these boots
     * @param map   the map where the actor is located
     */
    @Override
    public void onEquip(Actor actor, GameMap map) {
        actor.getEquipment().setBoots(this);
    }

    /**
     * Called when the boots are unequipped by an actor.
     * It removes the boots from the actor's equipment.
     *
     * @param actor the actor unequipping these boots
     * @param map   the map where the actor is located
     */
    @Override
    public void onUnequip(Actor actor, GameMap map) {
        actor.getEquipment().setBoots(null);
    }

    /**
     * Returns a list of allowable actions for the actor owning these boots.
     * It includes options to equip or unequip the boots based on the current state.
     *
     * @param owner the actor that owns these boots
     * @return an ActionList containing the actions that can be performed with these boots
     */
    @Override
    public ActionList allowableActions(Actor owner) {
        ActionList actions = super.allowableActions(owner);
        if (owner.getEquipment().getBoots() == this) {
            actions.add(new UnequipAction(this));
        } else {
            actions.add(new EquipAction(this));
        }
        return actions;
    }

    /**
     * Returns the drop action for these boots.
     * If the boots are currently equipped, it returns null, indicating that they cannot be dropped.
     *
     * @param actor the actor attempting to drop these boots
     * @return the DropAction if the boots can be dropped, or null if they are equipped
     */
    @Override
    public DropAction getDropAction(Actor actor) {
        if (actor.getEquipment().getBoots() == this) {
            return null; // Cannot drop equipped boots
        }
        return super.getDropAction(actor);
    }
}

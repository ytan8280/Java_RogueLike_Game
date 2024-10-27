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
 * Abstract class representing leggings that can be equipped by an actor.
 * This class extends the Item class and implements the Equippable interface.
 * It provides methods for equipping and unequipping the leggings as well as managing allowable actions.
 */
public abstract class Leggings extends Item implements Equippable {

    /**
     * Constructor.
     * Initializes the leggings item with a name, display character, and portability.
     *
     * @param name         the name of this Item
     * @param displayChar  the character to use to represent this item if it is on the ground
     * @param portable     true if and only if the Item can be picked up
     */
    public Leggings(String name, char displayChar, boolean portable) {
        super(name, displayChar, portable);
    }

    /**
     * Called when the leggings are equipped by an actor.
     * It sets the leggings in the actor's equipment.
     *
     * @param actor the actor equipping these leggings
     * @param map   the map where the actor is located
     */
    @Override
    public void onEquip(Actor actor, GameMap map) {
        actor.getEquipment().setLeggings(this);
    }

    /**
     * Called when the leggings are unequipped by an actor.
     * It removes the leggings from the actor's equipment.
     *
     * @param actor the actor unequipping these leggings
     * @param map   the map where the actor is located
     */
    @Override
    public void onUnequip(Actor actor, GameMap map) {
        actor.getEquipment().setLeggings(null);
    }

    /**
     * Returns a list of allowable actions for the actor owning these leggings.
     * It includes options to equip or unequip the leggings based on the current state.
     *
     * @param owner the actor that owns these leggings
     * @return an ActionList containing the actions that can be performed with these leggings
     */
    @Override
    public ActionList allowableActions(Actor owner) {
        ActionList actions = super.allowableActions(owner);
        if (owner.getEquipment().getLeggings() == this) {
            actions.add(new UnequipAction(this));
        } else {
            actions.add(new EquipAction(this));
        }
        return actions;
    }

    /**
     * Returns the drop action for these leggings.
     * If the leggings are currently equipped, it returns null, indicating that they cannot be dropped.
     *
     * @param actor the actor attempting to drop these leggings
     * @return the DropAction if the leggings can be dropped, or null if they are equipped
     */
    @Override
    public DropAction getDropAction(Actor actor) {
        if (actor.getEquipment().getLeggings() == this) {
            return null; // Cannot drop equipped leggings
        }
        return super.getDropAction(actor);
    }
}

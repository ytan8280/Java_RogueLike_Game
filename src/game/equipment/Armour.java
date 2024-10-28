package game.equipment;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.equipment.EquipAction;
import edu.monash.fit2099.engine.actors.equipment.EquipmentSlot;
import edu.monash.fit2099.engine.actors.equipment.Equippable;
import edu.monash.fit2099.engine.actors.equipment.UnequipAction;
import edu.monash.fit2099.engine.items.DropAction;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import game.attributes.ExtendedBaseActorAttributes;

public abstract class Armour extends Item implements Equippable {
    private final EquipmentSlot equipmentSlot;
    private final int defence;

    /**
     * Constructor.
     * Initializes the armour item with a name, display character, portability, equipment slot, and defence.
     *
     * @param name         the name of this Item
     * @param displayChar  the character to use to represent this item if it is on the ground
     * @param portable     true if and only if the Item can be picked up
     */
    public Armour(String name, char displayChar, boolean portable, EquipmentSlot equipmentSlot, int defence) {
        super(name, displayChar, portable);
        this.equipmentSlot = equipmentSlot;
        this.defence = defence;
    }

    @Override
    public void onEquip(Actor actor, GameMap map) {
        actor.getEquipment().setArmour(equipmentSlot, this);
        actor.modifyAttributeMaximum(ExtendedBaseActorAttributes.DEFENCE, ActorAttributeOperations.INCREASE, defence);
    }

    @Override
    public void onUnequip(Actor actor, GameMap map) {
        actor.getEquipment().removeArmour(equipmentSlot);
        actor.modifyAttributeMaximum(ExtendedBaseActorAttributes.DEFENCE, ActorAttributeOperations.DECREASE, defence);
    }

    /**
     * Returns a list of allowable actions for the actor owning this armour item.
     * It includes options to equip or unequip the armour item based on the current state.
     *
     * @param owner the actor that owns this armour item
     * @return an ActionList containing the actions that can be performed with this armour item
     */
    @Override
    public ActionList allowableActions(Actor owner) {
        ActionList actions = super.allowableActions(owner);
        if (owner.getEquipment().getArmour(equipmentSlot) == this) {
            actions.add(new UnequipAction(this));
        } else {
            actions.add(new EquipAction(this));
        }
        return actions;
    }

    /**
     * Returns the drop action for this armour item.
     * If the armour item are currently equipped, it returns null, indicating that they cannot be dropped.
     *
     * @param actor the actor attempting to drop this armour item
     * @return the DropAction if the armour item can be dropped, or null if they are equipped
     */
    @Override
    public DropAction getDropAction(Actor actor) {
        if (actor.getEquipment().getArmour(equipmentSlot) == this) {
            return null;
        }
        return super.getDropAction(actor);
    }
}

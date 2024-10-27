package game.equipment;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.equipment.EquipAction;
import edu.monash.fit2099.engine.actors.equipment.Equippable;
import edu.monash.fit2099.engine.actors.equipment.UnequipAction;
import edu.monash.fit2099.engine.items.DropAction;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;

public abstract class Accessory extends Item implements Equippable {
    /***
     * Constructor.
     *  @param name the name of this Item
     * @param displayChar the character to use to represent this item if it is on the ground
     * @param portable true if and only if the Item can be picked up
     */
    public Accessory(String name, char displayChar, boolean portable) {
        super(name, displayChar, portable);
    }

    @Override
    public void onEquip(Actor actor, GameMap map) {
        actor.getEquipment().addAccessory(this);
    }

    @Override
    public void onUnequip(Actor actor, GameMap map) {
        actor.getEquipment().removeAccessory(this);
    }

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

    @Override
    public DropAction getDropAction(Actor actor) {
        if (actor.getEquipment().getAccessories().contains(this)) {
            return null;
        }
        return super.getDropAction(actor);
    }
}

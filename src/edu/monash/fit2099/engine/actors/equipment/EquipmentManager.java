package edu.monash.fit2099.engine.actors.equipment;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

import java.util.*;

/**
 * Manages an actor's equipped items, including armor pieces and accessories.
 * Provides methods to equip, unequip, and handle actions for each item on a game tick.
 */
public class EquipmentManager {

    /**
     * Equipped armour.
     */
    private final Map<EquipmentSlot, Equippable> armour = new HashMap<>();

    /**
     * List of additional equipped accessories.
     */
    private final List<Equippable> accessories = new ArrayList<>();

    /**
     * Calls the tickEquipped method on each equipped item.
     * This allows each equipped item to perform continuous actions or effects.
     *
     * @param actor the actor owning the equipment
     * @param map the game map where the action occurs
     */
    public void tickEquipped(Actor actor, GameMap map) {
        for (Equippable equippable : armour.values()) {
            equippable.tickEquipped(actor, map);
        }
        for (Equippable accessory : accessories) {
            accessory.tickEquipped(actor, map);
        }
    }

    /**
     * Gets the equipped armour in the armour slot.
     *
     * @param equipmentSlot equipment slot of the armour to get
     * @return the equipped armour in the equipment slot, or null if none is equipped
     */
    public Equippable getArmour(EquipmentSlot equipmentSlot) {
        return armour.get(equipmentSlot);
    }

    /**
     * Returns an unmodifiable list of equipped accessories.
     *
     * @return an unmodifiable list of equipped accessories
     */
    public List<Equippable> getAccessories() {
        return Collections.unmodifiableList(accessories);
    }

    /**
     * Sets the equipped armour in the armour slot.
     *
     * @param equipmentSlot equipment slot of the armour to equip
     * @param equippable the equippable to equip
     */
    public void setArmour(EquipmentSlot equipmentSlot, Equippable equippable) {
        armour.put(equipmentSlot, equippable);
    }

    /**
     * Adds an accessory to the equipped accessories list.
     *
     * @param accessory the accessory item to add
     */
    public void addAccessory(Equippable accessory) {
        accessories.add(accessory);
    }

    /**
     * Sets the equipped armour in the armour slot to null.
     *
     * @param equipmentSlot equipment slot of the armour to unequip
     */
    public void removeArmour(EquipmentSlot equipmentSlot) {
        armour.remove(equipmentSlot);
    }

    /**
     * Removes an accessory from the equipped accessories list.
     *
     * @param accessory the accessory item to remove
     */
    public void removeAccessory(Equippable accessory) {
        accessories.remove(accessory);
    }
}

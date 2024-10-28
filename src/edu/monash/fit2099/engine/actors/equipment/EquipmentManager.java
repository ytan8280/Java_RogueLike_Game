package edu.monash.fit2099.engine.actors.equipment;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Manages an actor's equipped items, including armor pieces and accessories.
 * Provides methods to equip, unequip, and handle actions for each item on a game tick.
 */
public class EquipmentManager {

    /**
     * Equipped helmet item.
     */
    private Equippable helmet;

    /**
     * Equipped chestplate item.
     */
    private Equippable chestplate;

    /**
     * Equipped leggings item.
     */
    private Equippable leggings;

    /**
     * Equipped boots item.
     */
    private Equippable boots;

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
        if (helmet != null) {
            helmet.tickEquipped(actor, map);
        }
        if (chestplate != null) {
            chestplate.tickEquipped(actor, map);
        }
        if (leggings != null) {
            leggings.tickEquipped(actor, map);
        }
        if (boots != null) {
            boots.tickEquipped(actor, map);
        }
        for (Equippable accessory : accessories) {
            accessory.tickEquipped(actor, map);
        }
    }

    /**
     * Gets the equipped helmet.
     *
     * @return the equipped helmet item, or null if none is equipped
     */
    public Equippable getHelmet() {
        return helmet;
    }

    /**
     * Gets the equipped chestplate.
     *
     * @return the equipped chestplate item, or null if none is equipped
     */
    public Equippable getChestplate() {
        return chestplate;
    }

    /**
     * Gets the equipped leggings.
     *
     * @return the equipped leggings item, or null if none is equipped
     */
    public Equippable getLeggings() {
        return leggings;
    }

    /**
     * Gets the equipped boots.
     *
     * @return the equipped boots item, or null if none is equipped
     */
    public Equippable getBoots() {
        return boots;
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
     * Sets the equipped helmet.
     *
     * @param helmet the helmet item to equip
     */
    public void setHelmet(Equippable helmet) {
        this.helmet = helmet;
    }

    /**
     * Sets the equipped chestplate.
     *
     * @param chestplate the chestplate item to equip
     */
    public void setChestplate(Equippable chestplate) {
        this.chestplate = chestplate;
    }

    /**
     * Sets the equipped leggings.
     *
     * @param leggings the leggings item to equip
     */
    public void setLeggings(Equippable leggings) {
        this.leggings = leggings;
    }

    /**
     * Sets the equipped boots.
     *
     * @param boots the boots item to equip
     */
    public void setBoots(Equippable boots) {
        this.boots = boots;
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
     * Removes an accessory from the equipped accessories list.
     *
     * @param accessory the accessory item to remove
     */
    public void removeAccessory(Equippable accessory) {
        accessories.remove(accessory);
    }
}

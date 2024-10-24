package edu.monash.fit2099.engine.actors.equipment;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

import java.util.Collections;
import java.util.List;

public class EquipmentManager {
    private Equippable helmet;
    private Equippable chestplate;
    private Equippable leggings;
    private Equippable boots;
    private List<Equippable> accessories;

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
        if (accessories != null) {
            for (Equippable accessory : accessories) {
                accessory.tickEquipped(actor, map);
            }
        }
    }

    public Equippable getHelmet() {
        return helmet;
    }

    public Equippable getChestplate() {
        return chestplate;
    }

    public Equippable getLeggings() {
        return leggings;
    }

    public Equippable getBoots() {
        return boots;
    }

    public List<Equippable> getAccessories() {
        return Collections.unmodifiableList(accessories);
    }

    public void setHelmet(Equippable helmet) {
        this.helmet = helmet;
    }

    public void setChestplate(Equippable chestplate) {
        this.chestplate = chestplate;
    }

    public void setLeggings(Equippable leggings) {
        this.leggings = leggings;
    }

    public void setBoots(Equippable boots) {
        this.boots = boots;
    }

    public void addAccessory(Equippable accessory) {
        accessories.add(accessory);
    }

    public void removeAccessory(Equippable accessory) {
        accessories.remove(accessory);
    }
}

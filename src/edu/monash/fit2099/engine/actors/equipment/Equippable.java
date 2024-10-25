package edu.monash.fit2099.engine.actors.equipment;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

public interface Equippable {
    void onEquip(Actor actor, GameMap map);
    void onUnequip(Actor actor, GameMap map);
    default void tickEquipped(Actor actor, GameMap map) {
    };
}

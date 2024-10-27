package edu.monash.fit2099.engine.actors.equipment;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

/**
 * Interface representing an item that can be equipped and unequipped by an actor.
 * Classes implementing this interface define behavior when the item is equipped, unequipped,
 * and any continuous effects or actions while equipped.
 */
public interface Equippable {

    /**
     * Defines the behavior when this item is equipped by the actor.
     *
     * @param actor the actor equipping the item
     * @param map the game map where the action occurs
     */
    void onEquip(Actor actor, GameMap map);

    /**
     * Defines the behavior when this item is unequipped by the actor.
     *
     * @param actor the actor unequipping the item
     * @param map the game map where the action occurs
     */
    void onUnequip(Actor actor, GameMap map);

    /**
     * Optional method defining behavior for each game tick while this item is equipped.
     * This method is called automatically if the item is equipped and allows continuous
     * effects to occur as long as the item remains equipped.
     *
     * @param actor the actor with the equipped item
     * @param map the game map where the action occurs
     */
    default void tickEquipped(Actor actor, GameMap map) {
    }
}

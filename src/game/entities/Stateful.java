package game.entities;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;


/**
 * Stateful is an interface that defines the contract for entities
 * that can save and restore their state. Implementing classes must provide
 * concrete implementations for saving and restoring their state.
 *
 * @author: Bryan Ong
 *
 */
public interface Stateful {

    /**
     * Saves the current state of the specified actor.
     *
     * @param attacker the actor whose state is to be saved
     * @param target the target actor or entity involved in the action
     * @param map the current game map, which may be necessary for state management
     * @return a message indicating the result of the save operation
     */
    String saveState(Actor attacker, Actor target, GameMap map);

    /**
     * Restores the state of the specified actor to the most recently saved state.
     *
     * @param attacker the actor whose state is to be restored
     * @param target the target actor or entity involved in the action
     * @param map the current game map, which may be necessary for state management
     * @return a message indicating the result of the restore operation
     */
    String restoreState(Actor attacker, Actor target, GameMap map);
}


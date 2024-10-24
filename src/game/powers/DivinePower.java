package game.powers;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.GameMap;

/**
 * The DivinePower interface defines the behaviors for entities that possess divine powers.
 * These powers allow entities to perform special attacks and transition between different powers.
 * Each divine power has a name and can apply a unique special attack when invoked.
 *
 * @author: Gurgobind Singh
 */
public interface DivinePower {

    /**
     * Applies a special attack using the current divine power.
     *
     * @param actor the actor using the divine power
     * @param target the target actor being attacked by the divine power
     * @param map the current game map, which may affect the outcome of the special attack
     * @return a description of the special attack's outcome, providing feedback on its effect
     */
    String applySpecialAttack(Actor actor, Actor target, GameMap map);

    /**
     * Transitions to the next divine power. The next power may be based on conditions
     * such as the current game state, actor's status, or random chance.
     *
     * @param display the display object used to output text and notify the player of changes
     * @param actor the actor invoking the transition to the next divine power
     * @return the next divine power to be used by the actor, which may be the same or different from the current power
     */
    DivinePower nextPower(Display display, Actor actor);

    /**
     * Retrieves the name of the current divine power.
     *
     * @return the name of the divine power as a string
     */
    String getName();

}

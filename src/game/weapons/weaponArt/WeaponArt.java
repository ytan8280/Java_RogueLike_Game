package game.weapons.weaponArt;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

/**
 * Interface representing weapon arts that can modify an attack.
 *
 * @author: Bryan Ong
 *
 */
public interface WeaponArt {
    /**
     * Execute the weapon art effect during an attack.
     *
     * @param attacker the actor performing the attack
     * @param target the actor being attacked
     * @param map the location of the actor
     * @return a String describing the outcome of the weapon art execution
     */
    String execute(Actor attacker, Actor target, GameMap map);
}

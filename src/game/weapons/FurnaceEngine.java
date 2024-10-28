package game.weapons;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.behaviours.StompBehaviour;
import game.weapons.weaponArt.WeaponArt;

/**
 * Represents the Furnace Engine weapon, a powerful item in the game
 * designed for stomping attacks. This weapon can inflict significant
 * damage on targets.
 *
 * The Furnace Engine extends the abstract `WeaponItem` class and
 * is characterized by its name, display character, damage, attack verb,
 * hit rate, and the associated weapon art.
 *
 * @author Tan Yan Yi
 */
public class FurnaceEngine extends WeaponItem {

    /**
     * Constructor for the Furnace Engine.
     *
     * @param weaponArt the {@link WeaponArt} associated with the weapon
     */
    public FurnaceEngine(WeaponArt weaponArt) {
        super("Furnace Engine", 'E', 100, "stomps", 5, weaponArt);
    }

    /**
     * Executes an attack using the Furnace Engine against a target actor.
     * This attack employs a stomp behavior to perform the action,
     * dealing damage to the target.
     *
     * @param attacker the {@link Actor} performing the attack
     * @param target the {@link Actor} being attacked
     * @param map the {@link GameMap} where the attack occurs
     * @return a string detailing the result of the stomp attack,
     *         including any damage dealt or effects triggered
     */
    @Override
    public String attack(Actor attacker, Actor target, GameMap map) {
        // Create a StompBehaviour instance with the target
        StompBehaviour stompBehaviour = new StompBehaviour(target);

        // Execute the stomp action
        String result = stompBehaviour.execute(attacker, map);

        // Return the result from the stomp action
        return result;
    }
}

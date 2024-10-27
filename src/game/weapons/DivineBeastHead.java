package game.weapons;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.behaviours.BiteBehaviour;
import game.powers.DivinePowerManager;
import game.weapons.weaponArt.WeaponArt;

/**
 * Represents the Divine Beast Head weapon, a unique item in the game
 * that embodies the powers of a divine beast. This weapon can be used
 * to perform attacks that incorporate special divine powers.
 *
 * The Divine Beast Head extends the abstract `WeaponItem` class and
 * is characterized by its name, display character, damage, attack verb,
 * hit rate, and the associated divine power manager.
 *
 * @author Tan Yan Yi
 */
public class DivineBeastHead extends WeaponItem {
    private DivinePowerManager divinePowerManager;

    /**
     * Constructor for the Divine Beast Head.
     *
     * @param weaponArt the {@link WeaponArt} associated with the weapon
     * @param divinePowerManager the {@link DivinePowerManager} managing the divine powers
     */
    public DivineBeastHead(WeaponArt weaponArt, DivinePowerManager divinePowerManager) {
        super("Divine Beast Head", '$', 15, "chomps", 30, weaponArt);
        this.divinePowerManager = divinePowerManager;
    }

    /**
     * Executes an attack using the Divine Beast Head against a target actor.
     * This attack leverages the current divine power managed by the DivinePowerManager,
     * utilizing a bite behavior to perform the action.
     *
     * @param attacker the {@link Actor} performing the attack
     * @param target the {@link Actor} being attacked
     * @param map the {@link GameMap} where the attack occurs
     * @return a string detailing the result of the attack, including any effects
     *         from the divine power used during the attack
     */
    @Override
    public String attack(Actor attacker, Actor target, GameMap map) {
        // Use the current divine power during the bite attack
        BiteBehaviour biteBehaviour = new BiteBehaviour(target, divinePowerManager);

        // Execute the bite action with the current divine power
        String result = biteBehaviour.execute(attacker, map);

        return result;
    }
}




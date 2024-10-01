package game.weapons.weaponArt;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.GameMap;

/**
 * Class representing the Lifesteal weapon art that heals the attacker when attacking.
 * This class implements the WeaponArt interface.
 *
 * When the attacker successfully lands a hit on the target, they heal for a fixed amount of health,
 * provided they have sufficient mana to perform the lifesteal attack. Mana is consumed in exchange for the healing effect.
 *
 * @author: Bryan Ong
 *
 */
public class Lifesteal implements WeaponArt {
    /**
     * The amount of health the attacker heals when using the lifesteal ability.
     */
    private static final int HEAL_AMOUNT = 20;

    /**
     * The amount of mana required to perform the lifesteal ability.
     */
    private static final int MANA_COST = 10;

    /**
     * Executes the Lifesteal weapon art, healing the attacker by a fixed amount while reducing
     * their mana.
     *
     * If the attacker has enough mana, they will be healed for {@value HEAL_AMOUNT}, and {@value MANA_COST}
     * mana will be deducted. If the attacker does not have sufficient mana, no healing occurs.
     *
     * @param attacker the actor performing the lifesteal attack
     * @param target the actor being attacked
     * @param map the current game map where the attack occurs
     * @return a string describing the outcome of the lifesteal attack
     */
    @Override
    public String execute(Actor attacker, Actor target, GameMap map) {
        if (attacker.getAttribute(BaseActorAttributes.MANA) >= MANA_COST) {
            attacker.heal(HEAL_AMOUNT);
            attacker.modifyAttribute(BaseActorAttributes.MANA, ActorAttributeOperations.DECREASE, MANA_COST);
            return ("Attacking " + target + " heals " + attacker);
        }
        return "";
    }
}

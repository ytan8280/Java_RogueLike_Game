package game.weapons.weaponArt;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.GameMap;
import game.entities.Stateful;

import java.util.Random;

/**
 * Memento weapon art that saves and restores the wielder's state.
 */
public class Memento implements WeaponArt {

    private static final int HEALTH_DAMAGE = 5;
    private final Random RANDOM = new Random();

    @Override
    public String execute(Actor attacker, Actor target, GameMap map) {

        if (attacker.getAttribute(BaseActorAttributes.HEALTH) <= HEALTH_DAMAGE) {
            return attacker + " is too weak to use Memento.";
        }

        attacker.hurt(HEALTH_DAMAGE);

        Stateful state = (Stateful) attacker;

        if (RANDOM.nextBoolean()) {
            // Save the current state (snapshot)
            return state.saveState(target, map);
        }
        // Restore the last saved state
        return state.restoreState(target, map);
    }
}

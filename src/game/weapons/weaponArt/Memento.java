package game.weapons.weaponArt;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.GameMap;
import game.attributes.Status;
import game.entities.player.PlayerSnapshot;
import game.entities.Stateful;

import java.util.Random;

/**
 * Memento weapon art that saves and restores the wielder's state.
 */
public class Memento implements WeaponArt {

    private static final int HEALTH_DAMAGE = 5;
    private final Random RANDOM = new Random();
    private final PlayerSnapshot playerSnapshot = new PlayerSnapshot();

    @Override
    public String execute(Actor attacker, Actor target, GameMap map) {

        if (attacker.getAttribute(BaseActorAttributes.HEALTH) <= HEALTH_DAMAGE) {
            return attacker + " is too weak to use Memento.";
        }

        String res = "";

        attacker.hurt(HEALTH_DAMAGE);

        Stateful snapshot = null;

        if (attacker.hasCapability(Status.MAIN_PLAYER)) {
            snapshot = playerSnapshot;
        }

        if (snapshot != null) {
            return "";
        }

        if (RANDOM.nextBoolean()) {
            // Save the current state (snapshot)
            res += snapshot.saveState(attacker, target, map);
        } else {
            // Restore the last saved state
            res += snapshot.restoreState(attacker, target, map);
        }
        return res;
    }
}

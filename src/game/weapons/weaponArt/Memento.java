package game.weapons.weaponArt;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.GameMap;
import game.attributes.Status;
import game.entities.player.PlayerSnapshot;
import game.entities.Stateful;

import java.util.Random;

/**
 * The Memento class implements the weapon art that enables the wielder to save or restore their state.
 * This class uses a PlayerSnapshot to handle the state saving and restoring operations for eligible actors.
 *
 * When executed, if the actor meets the health requirement, this weapon art will either:
 * Save the actor's current state or restore the actor's last saved state.
 *
 * @author: Bryan Ong
 *
 */
public class Memento implements WeaponArt {

    /**
     * The amount of health damage inflicted on the attacker when using this weapon art.
     */
    private static final int HEALTH_DAMAGE = 5;

    /**
     * An instance of PlayerSnapshot that manages the saving and restoring of player states.
     */
    private final PlayerSnapshot playerSnapshot = new PlayerSnapshot();


    /**
     * Executes the Memento weapon art on the attacking actor, allowing them to save or restore their state.
     * This art checks if the attacker has sufficient health to use the art and verifies if they have the Status MAIN_PLAYER
     * capability before proceeding with saving or restoring the state.
     *
     * @param attacker the Actor executing the weapon art
     * @param target   the Actor targeted by this weapon art
     * @param map      the GameMap where the actors are located
     * @return a string indicating the result of the weapon art execution:
     * Actor's state saved
     * Actor's state restored
     * Message if the actor is too weak to use the art
     */
    @Override
    public String execute(Actor attacker, Actor target, GameMap map) {

        if (attacker.getAttribute(BaseActorAttributes.HEALTH) <= HEALTH_DAMAGE) {
            return attacker + " is too weak to use Memento.";
        }

        Random rand = new Random();

        String res = "";

        attacker.hurt(HEALTH_DAMAGE);

        Stateful snapshot = null;

        if (attacker.hasCapability(Status.MAIN_PLAYER)) {
            snapshot = playerSnapshot;
        }
        else {
            return "";
        }


        if (rand.nextBoolean()) {
            // Save the current state (snapshot)
            res += snapshot.saveState(attacker, target, map);
        } else {
            // Restore the last saved state
            res += snapshot.restoreState(attacker, target, map);
        }
        return res;
    }
}

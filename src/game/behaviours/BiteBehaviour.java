package game.behaviours;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.GameMap;
import game.powers.DivinePower;
import game.powers.DivinePowerManager;

import java.util.Random;

/**
 * The BiteBehaviour class controls the behaviour of an actor performing a bite attack on a target.
 * This behaviour also allows for the actor's divine power to change with a certain chance, and the power's
 * special attack is applied during the bite.
 *
 * @author: Gurgobind Singh
 */
public class BiteBehaviour extends Action implements Behaviour {

    /**
     * The target actor for the bite attack.
     */
    private final Actor TARGET;

    /**
     * Manages the divine powers of the actor using this behaviour.
     */
    private final DivinePowerManager divinePowerManager;

    /**
     * The chance for the actor to land a bite attack, represented as a percentage.
     */
    private static final int BITE_CHANCE = 30;

    /**
     * The damage dealt by a successful bite attack.
     */
    private static final int BITE_DAMAGE = 15;

    /**
     * The chance for the actor to change their divine power during this behaviour, represented as a percentage.
     */
    private static final int POWER_CHANGE_CHANCE = 25;

    /**
     * The boundary for random number generation (used for calculating chances).
     */
    private static final int BOUNDARY = 100;

    /**
     * Random number generator used to determine chance-based outcomes.
     */
    private final Random RANDOM = new Random();

    /**
     * Constructor for BiteBehaviour. Initializes the target and divine power manager for the actor using this behaviour.
     *
     * @param target the actor to be targeted by the bite attack
     * @param divinePowerManager the manager for controlling the actor's divine powers
     */
    public BiteBehaviour(Actor target, DivinePowerManager divinePowerManager) {
        this.TARGET = target;
        this.divinePowerManager = divinePowerManager;
    }

    /**
     * Determines if an event occurs based on a given chance.
     *
     * @param chance the chance (in percentage) for the event to occur
     * @return true if the event occurs, false otherwise
     */
    private boolean happens(int chance) {
        return RANDOM.nextInt(BOUNDARY) < chance; // Returns true if the random number is less than the chance.
    }

    /**
     * Executes the bite attack behaviour. The actor has a chance to change their divine power, and they also attempt to bite the target.
     * The target may receive damage from the bite, and the actor's divine power applies its special attack.
     *
     * @param actor the actor performing the bite
     * @param map the game map where the actor and target are located
     * @return a string describing the outcome of the bite and divine power actions
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        String result = "";
        Display display = new Display();

        // Chance to change the current divine power
        if (happens(POWER_CHANGE_CHANCE)) {
            DivinePower newPower = divinePowerManager.getCurrentDivinePower().nextPower(display, actor);
            divinePowerManager.setCurrentDivinePower(newPower);  // Update the current divine power
        }

        // Apply the current divine power's special attack
        String specialAttackResult = divinePowerManager.getCurrentDivinePower().applySpecialAttack(actor, TARGET, map);
        result += specialAttackResult + "\n";

        // Chance to bite the target
        if (happens(BITE_CHANCE)) {
            TARGET.hurt(BITE_DAMAGE);
            result += actor + " chomps " + TARGET + " for " + BITE_DAMAGE + " damage ";
        } else {
            result += actor + " misses " + TARGET;
        }

        // If the target is unconscious, handle the result
        if (!TARGET.isConscious()) {
            result += "\n" + TARGET.unconscious(actor, map);
        }

        return result;
    }

    /**
     * Returns the Action associated with this behaviour if the target is adjacent to the actor.
     * If the target is not adjacent, this method returns null.
     *
     * @param actor the actor enacting the behaviour
     * @param map the map where the actor is located
     * @return this Action if the target is adjacent, or null otherwise
     */
    @Override
    public Action getAction(Actor actor, GameMap map) {
        if (map.locationOf(actor).getExits().stream().anyMatch(exit -> exit.getDestination() == map.locationOf(TARGET))) {
            return this;
        }
        return null;
    }

    /**
     * Returns an empty string for the menu description as this behaviour does not require a menu option.
     *
     * @param actor the actor performing the behaviour
     * @return an empty string
     */
    @Override
    public String menuDescription(Actor actor) {
        return "";
    }
}

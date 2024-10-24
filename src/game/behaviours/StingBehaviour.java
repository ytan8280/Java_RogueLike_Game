package game.behaviours;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.GameMap;
import game.attributes.Ability;
import game.effects.PoisonEffect;

import java.util.Random;

/**
 * Class representing a Sting Action where the Man-Fly stings the target.
 * The sting deals damage and has a chance to poison the target if they are not resistant.
 *
 * @author: Gurgobind Singh
 */
public class StingBehaviour extends Action implements Behaviour
{

    /**
     * The target of the sting attack.
     */
    private final Actor TARGET;

    /**
     * The boundary for random number generation (used for calculating chances).
     */
    private static final int BOUNDARY = 100;

    /**
     * The chance to hit with the sting attack (25%).
     */
    private static final int HIT_CHANCE = 25;

    /**
     * The amount of damage dealt by the sting attack (20 damage).
     */
    private static final int DAMAGE = 20;

    /**
     * The chance to apply poison on a successful sting (30%).
     */
    private static final int POISON_CHANCE = 30;

    /**
     * The amount of damage dealt by poison per turn (10 damage).
     */
    private static final int POISON_DAMAGE = 10;

    /**
     * The duration of the poison effect in turns (2 turns).
     */
    private static final int POISON_DURATION = 2;

    /**
     * Random number generator used to determine the outcome of the sting action.
     */
    private final Random RANDOM = new Random();

    /**
     * Constructor for the StingAction.
     * Initializes the sting action with the target actor.
     *
     * @param target    The actor to be stung by the Man-Fly.
     */
    public StingBehaviour(Actor target) {
        this.TARGET = target;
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
     * Executes the sting action.
     * Attempts to hit the target with the sting, dealing damage and potentially applying a poison effect.
     *
     * @param actor The actor performing the action (the Man-Fly).
     * @param map   The current map the actor is on.
     * @return A string describing the result of the sting action.
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        String result = "";
        // Check if the attack hits
        if (happens(HIT_CHANCE)) {
            TARGET.hurt(DAMAGE);
            result += actor + " stings " + TARGET;

            // Check if poison is applied
            if (happens(POISON_CHANCE))
            {
                if (!TARGET.hasCapability(Ability.POISON_RESISTANT))
                {
                    TARGET.addStatusEffect(new PoisonEffect(POISON_DAMAGE, POISON_DURATION, actor));
                    result += "\n" + actor + " poisons " + TARGET;
                }
            }

            // Check if the target is unconscious after the sting
            if (!TARGET.isConscious()) {
                result += "\n" + TARGET.unconscious(actor, map);
            }

        } else {
            result += actor + " misses " + TARGET;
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
     * Provides a description of the action for menu display.
     * Not implemented in this case.
     *
     * @param actor The actor performing the action.
     * @return A string describing the action for the menu.
     */
    @Override
    public String menuDescription(Actor actor) {
        return "";
    }

}

package game.behaviours;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.ExplodeAction;
import game.attributes.Ability;
import game.attributes.Status;
import game.items.Fire;

import java.util.Random;

/**
 * StompBehaviour represents a stomping attack behaviour that can be performed by an Actor.
 * The stomp attack targets another Actor and has a small chance of success (based on the STOMP_RATE).
 * If the stomp is successful, it deals significant damage to the target. In addition, there is a chance of an explosion
 * occurring, which causes collateral damage to adjacent actors and burns the ground around the stomping actor.
 * This behaviour is typically used by other actors like NPCs (Furnace Golem).
 * @author Gurgobind Singh/ Bryan Ong
 */
public class StompBehaviour extends Action implements Behaviour {

    /**
     * The target Actor to be stomped.
     */
    private final Actor TARGET;

    /**
     * Random number generator used to determine the success of the stomp and explosion.
     */
    private final Random RANDOM = new Random();

    /**
     * The boundary for random number generation (used for calculating chances).
     */
    private static final int BOUNDARY = 100;

    /**
     * The percentage chance of successfully stomping the target.
     */
    private static final int STOMP_RATE = 5;

    /**
     * The amount of damage dealt by a successful stomp.
     */
    private static final int STOMP_DAMAGE = 100;

    /**
     * The percentage chance of an explosion occurring after a stomp.
     */
    private static final int EXPLOSION_RATE = 10;

    /**
     * The amount of damage dealt by a successful explosion.
     */
    private static final int EXPLOSION_DAMAGE = 50;

    /**
     * The duration for which the ground will burn.
     */
    private static final int BURN_DURATION = 5;

    /**
     * The amount of damage the fire deals per turn.
     */
    private static final int FIRE_DAMAGE = 5;

    /**
     * The explosion action triggered if the explosion chance occurs.
     * This handles collateral damage and potential environmental effects.
     */
    private final ExplodeAction EXPLOSION = new ExplodeAction(EXPLOSION_DAMAGE);

    /**
     * Constructor.
     *
     * Initializes a new StompBehaviour with a specified target Actor.
     *
     * @param target the target Actor to stomp
     */
    public StompBehaviour(Actor target) {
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
     * Executes the stomp action. If the stomp succeeds, it deals damage to the target.
     * Additionally, there is a chance that an explosion occurs, dealing collateral damage to nearby actors
     * and turning the ground into fire.
     * If the target is no longer conscious after the stomp, the unconscious method is called on the target.
     *
     * @param actor the Actor performing the stomp
     * @param map the map where the actor and target are located
     * @return a descriptive String of the results of the action
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        String result = "";

        if (happens(STOMP_RATE)) {
            TARGET.hurt(STOMP_DAMAGE);
            result += actor + " successfully stomps " + TARGET;
        } else {
            result += actor + " misses " + TARGET + ".";
        }

        if (happens(EXPLOSION_RATE)) {
            EXPLOSION.execute(actor, map);
            result += "\n" + actor + "'s stomp attack causes a shockwave!";
            igniteGround(actor, map);
        }

        if (!TARGET.isConscious() && !actor.hasCapability(Status.HOSTILE_TO_ENEMY))
        {
            result+= "\n" + TARGET.unconscious(actor, map);
        }

        return result;
    }

    /**
     * Ignites the ground around the actor after a successful stomp.
     *
     * @param actor the actor performing the stomp
     * @param map the game map where the actor is located
     */
    private void igniteGround(Actor actor, GameMap map) {
        Location location = map.locationOf(actor);
        for (Exit exit : location.getExits()) {
            Location adjacentLocation = exit.getDestination();
            Ground ground = adjacentLocation.getGround();

            // Ignite the ground if it is not fire-resistant
            if (!ground.hasCapability(Ability.FIRE_RESISTANT)) {
                adjacentLocation.addItem(new Fire(BURN_DURATION, FIRE_DAMAGE, actor, map));
            }
        }
    }

    /**
     * Returns the Action associated with this behaviour if the target is adjacent to the actor.
     * If the target is not adjacent, this method returns null.
     *
     * @param actor the Actor enacting the behaviour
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
     * Returns a menu description for the stomp action.
     *
     * @param actor the Actor performing the stomp
     * @return an empty string, as no specific menu description is provided
     */
    @Override
    public String menuDescription(Actor actor) {
        return "";
    }
}

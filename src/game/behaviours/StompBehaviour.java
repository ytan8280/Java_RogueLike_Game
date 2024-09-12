package game.behaviours;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.*;
import game.attributes.Ability;
import game.ground.Fire;

import java.util.Random;

/**
 * StompBehaviour represents a stomping attack behaviour that can be performed by an Actor.
 * The stomp attack targets another Actor and has a small chance of success (based on the STOMP_RATE).
 * If the stomp is successful, it deals significant damage to the target. In addition, there is a chance of an explosion
 * occurring, which causes collateral damage to adjacent actors and burns the ground around the stomping actor.
 * This behaviour is typically used by other actors like NPCs (Furnace Golem).
 * @author Gurgobind Singh
 */
public class StompBehaviour extends Action implements Behaviour
{

    /**
     * The target Actor to be stomped.
     */
    private final Actor TARGET;

    /**
     * Random number generator used to determine the success of the stomp and explosion.
     */
    private final Random RANDOM = new Random();

    /**
     * The percentage chance of successfully stomping the target.
     */
    private final int STOMP_RATE = 5;

    /**
     * The amount of damage dealt by a successful stomp.
     */
    private final int STOMP_DAMAGE = 100;

    /**
     * The percentage chance of an explosion occurring after a stomp.
     */
    private final int EXPLOSION_RATE = 10;

    /**
     * The amount of collateral damage dealt to adjacent actors during an explosion.
     */
    private final int COLLATERAL_DAMAGE = 50;

    /**
     * The duration for which the ground will burn when set on fire by the explosion.
     */
    private final int BURN_DURATION = 5;

    /**
     * The amount of damage dealt by fire during each turn.
     */
    private final int FIRE_DAMAGE = 5;

    /**
     * Constructor.
     *
     * Initializes a new StompBehaviour with a target Actor.
     *
     * @param target the target Actor to stomp
     */
    public StompBehaviour(Actor target)
    {
        this.TARGET = target;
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
    public String execute(Actor actor, GameMap map)
    {
        String result = "";
        boolean stompOccurred = RANDOM.nextInt(100) < STOMP_RATE;
        boolean explosionOccurred = RANDOM.nextInt(100) < EXPLOSION_RATE;

            if (stompOccurred)
            {
                TARGET.hurt(STOMP_DAMAGE);
                result += actor + " successfully stomps " + TARGET;

            } else {
                result += actor + " misses " + TARGET + ".";
            }

            if (explosionOccurred)
            {
                applyExplosionEffects(actor, TARGET, map);
                result += "\n" + actor + "'s stomp attack results in shockwave in the surrounding areas.";
            }

        result = checkTargetStatus(actor, TARGET, map, result);
        return result;
    }

    /**
     * Applies explosion effects when the stomp results in an explosion.
     * This includes dealing collateral damage to nearby actors who are not fire-resistant
     * and setting the ground on fire for a duration.
     *
     * @param actor the Actor performing the stomp
     * @param otherActor the Actor receiving collateral damage
     * @param map the map where the actor is located
     */
    private void applyExplosionEffects(Actor actor, Actor otherActor ,GameMap map)
    {
        Location actorLocation = map.locationOf(actor);
        for (Exit exit : actorLocation.getExits())
        {
            Location adjacentLocation = exit.getDestination();
            Actor adjacentActor = adjacentLocation.getActor();
            if (adjacentActor != null && !adjacentActor.hasCapability(Ability.FIRE_RESISTANT))
            {
                otherActor.hurt(COLLATERAL_DAMAGE);
            }

            Location destination = exit.getDestination();
            Ground originalGround = destination.getGround();

            if (!originalGround.hasCapability(Ability.FIRE_RESISTANT))
            {
                destination.setGround(new Fire(originalGround, BURN_DURATION, FIRE_DAMAGE, actor, map));
            }
        }
    }

    /**
     * Checks the status of the target after the stomp. If the target is unconscious, the unconscious method is called.
     *
     * @param actor the Actor performing the stomp
     * @param otherActor the target Actor
     * @param map the map where the actors are located
     * @param result the result string to append the target's status
     * @return the updated result string
     */
    private String checkTargetStatus(Actor actor, Actor otherActor, GameMap map, String result)
    {
        if (!otherActor.isConscious())
        {
            result += "\n" + otherActor.unconscious(actor, map);
        }
        return result;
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
    public Action getAction(Actor actor, GameMap map)
    {
        for (Exit exit : map.locationOf(actor).getExits())
        {
            if (exit.getDestination() == map.locationOf(TARGET))
            {
                return this;
            }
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
    public String menuDescription(Actor actor)
    {
        return "";
    }

}

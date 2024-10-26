package game.actions;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import edu.monash.fit2099.engine.actions.Action;

/**
 * The Explosion class handles the logic for causing an explosion, dealing collateral damage to adjacent actors
 * and setting the ground on fire.
 * @author Bryan Ong, Gurgobind Singh
 */
public class ExplodeAction extends Action{

    /**
     * The damage dealt to adjacent actors.
     */
    private final int COLLATERAL_DAMAGE;

    /**
     * Constructor.
     *
     * Initializes a new ExplodeAction with collateralDamage, burnDuration and fireDamage.
     *
     * @param collateralDamage The damage dealt to adjacent actors.
     */
    public ExplodeAction(int collateralDamage) {
        this.COLLATERAL_DAMAGE = collateralDamage;
    }

    /**
     * Triggers the explosion at the specified location, damaging nearby actors and setting the ground on fire.
     *
     * @param actor The actor causing the explosion.
     * @param map   The game map where the explosion occurs.
     * @return an empty String of the results of the action.
     */

    @Override
    public String execute(Actor actor, GameMap map)
    {
        String result = "";

        Location actorLocation = map.locationOf(actor);
        if (actorLocation != null) {
            for (Exit exit : actorLocation.getExits()) {
                Location adjacentLocation = exit.getDestination();
                Actor adjacentActor = adjacentLocation.getActor();
                if (adjacentActor != null && adjacentActor.isConscious()) {
                    adjacentActor.hurt(COLLATERAL_DAMAGE);
                    if (!adjacentActor.isConscious())
                    {
                        adjacentActor.unconscious(actor, map);
                    }
                } else {
                    result += "";
                }
            }
        }

        return result;
    }

    /**
     * Returns a menu description for the explode action.
     *
     * @param actor the Actor performing the stomp
     * @return an empty string, as no specific menu description is provided
     */
    @Override
    public String menuDescription(Actor actor) {
        return "";
    }
}

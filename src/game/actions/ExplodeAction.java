package game.actions;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.attributes.Ability;
import game.fire.Fire;
import edu.monash.fit2099.engine.actions.Action;

/**
 * The Explosion class handles the logic for causing an explosion, dealing collateral damage to adjacent actors
 * and setting the ground on fire.
 * @author Bryan Ong
 */
public class ExplodeAction extends Action{

    /**
     * The damage dealt to adjacent actors.
     */
    private final int collateralDamage;

    /**
     * The duration for which the ground will burn.
     */
    private final int burnDuration;

    /**
     * The amount of damage the fire deals per turn.
     */
    private final int fireDamage;

    /**
     * Constructor.
     *
     * Initializes a new ExplodeAction with collateralDamage, burnDuration and fireDamage.
     *
     * @param collateralDamage The damage dealt to adjacent actors.
     * @param burnDuration     The duration for which the ground will burn.
     * @param fireDamage       The amount of damage the fire deals per turn.
     */
    public ExplodeAction(int collateralDamage, int burnDuration, int fireDamage) {
        this.collateralDamage = collateralDamage;
        this.burnDuration = burnDuration;
        this.fireDamage = fireDamage;
    }

    /**
     * Triggers the explosion at the specified location, damaging nearby actors and setting the ground on fire.
     *
     * @param actor The actor causing the explosion.
     * @param map   The game map where the explosion occurs.
     * @return a descriptive String of the results of the action.
     */

    @Override
    public String execute(Actor actor, GameMap map) {
        Location actorLocation = map.locationOf(actor);
        for (Exit exit : actorLocation.getExits()) {
            Location adjacentLocation = exit.getDestination();
            Actor adjacentActor = adjacentLocation.getActor();
            if (adjacentActor != null && !adjacentActor.hasCapability(Ability.FIRE_RESISTANT)) {
                adjacentActor.hurt(collateralDamage);
            }

            Location destination = exit.getDestination();
            Ground originalGround = destination.getGround();

            if (!originalGround.hasCapability(Ability.FIRE_RESISTANT))
            {
                destination.addItem(new Fire(burnDuration, fireDamage, actor, map));
            }
        }
        return "";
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

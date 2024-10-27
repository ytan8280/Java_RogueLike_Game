package game.entities.enemies;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.AttackAction;
import game.behaviours.WanderBehaviour;
import game.weapons.BareFist;
import game.attributes.Status;

/**
 * Represents a Spirit, a durable wandering entity with high hit points.
 * Spirits roam the map using WanderBehaviour and attack hostile actors with their intrinsic "BareFist" weapon.
 * When a hostile actor is nearby, the Spirit will prioritize attacking.
 * Spirits are passive wanderers until they detect a threat, making them unpredictable adversaries.
 *
 * @author: Gurgobind Singh
 */
public class Spirit extends Enemy
{

    /**
     * Constructor.
     * Initializes a Spirit with a name, display character, hit points, and coins dropped.
     * The Spirit wanders the map and can attack enemies with an intrinsic weapon.
     */
    public Spirit() {
        super("Spirit", '&', 100, 10);
        this.addBehaviour(999, new WanderBehaviour());
        this.setIntrinsicWeapon(new BareFist());
    }

    /**
     * This method handles the Spirit's actions per turn.
     * The Spirit will check exits around it and if it finds a hostile actor,
     * it will attack with its intrinsic weapon.
     *
     * @param actions     list of possible actions
     * @param lastAction  the last action performed
     * @param map         the current map the Spirit is on
     * @param display     the display for showing messages
     * @return the action to perform this turn
     */
    @Override
    public Action playTurn(ActionList actions, Action lastAction, GameMap map, Display display) {
        for (Exit exit : map.locationOf(this).getExits()) {
            Location destination = exit.getDestination();
            Actor target = map.getActorAt(destination);

            if (target != null && target.hasCapability(Status.HOSTILE_TO_ENEMY)) {
                return new AttackAction(target, exit.getName());
            }
        }
        return super.playTurn(actions, lastAction, map, display);
    }

}

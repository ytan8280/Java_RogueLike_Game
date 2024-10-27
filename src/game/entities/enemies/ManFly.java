package game.entities.enemies;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.attributes.Ability;
import game.behaviours.FollowBehaviour;
import game.behaviours.WanderBehaviour;
import game.actions.StingAction;
import game.attributes.Status;

/**
 * Class representing a Man-Fly, an enemy entity capable of following and stinging hostile actors.
 * Man-Flies have moderate hit points and a wandering behavior, attacking hostile targets they encounter.
 * They possess poison resistance and can poison enemies with their sting.
 *
 * @author: Gurgobind Singh
 */
public class ManFly extends Enemy
{

    /**
     * Constructor.
     * Initializes a Man-Fly with a name, display character, hit points, and coins dropped.
     * The Man-Fly has default wandering behavior and poison resistance.
     */
    public ManFly() {
        super("Man-Fly", '%', 50, 5);
        this.addBehaviour(999, new WanderBehaviour());
        this.addCapability(Ability.POISON_RESISTANT);
    }

    /**
     * This method handles the Man-Fly's actions per turn.
     * The Man-Fly will check exits around it and if it finds a hostile actor nearby,
     * it will attempt to sting them.
     *
     * @param actions     list of possible actions
     * @param lastAction  the last action performed
     * @param map         the current map the Man-Fly is on
     * @param display     the display for showing messages
     * @return the action to perform this turn
     */
    @Override
    public Action playTurn(ActionList actions, Action lastAction, GameMap map, Display display) {
        for (Exit exit : map.locationOf(this).getExits()) {
            Location destination = exit.getDestination();
            Actor target = map.getActorAt(destination);

            if (target != null && target.hasCapability(Status.HOSTILE_TO_ENEMY)) {
                return new StingAction(target, exit.getName());
            }
        }
        return super.playTurn(actions, lastAction, map, display);
    }

    /**
     * Overrides the allowableActions method to enable the Man-Fly to follow hostile actors.
     * When a hostile actor is detected, the Man-Fly will add a follow behavior.
     *
     * @param otherActor the actor interacting with the Man-Fly
     * @param direction  the direction of the other actor relative to the Man-Fly
     * @param map        the current map the Man-Fly is on
     * @return the list of allowable actions
     */
    @Override
    public ActionList allowableActions(Actor otherActor, String direction, GameMap map) {
        ActionList actions = super.allowableActions(otherActor, direction, map);

        if (otherActor.hasCapability(Status.HOSTILE_TO_ENEMY)) {
            this.addBehaviour(998, new FollowBehaviour(otherActor));
        }
        return actions;
    }

}

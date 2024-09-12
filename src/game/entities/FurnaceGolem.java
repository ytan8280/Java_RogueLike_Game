package game.entities;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actions.DoNothingAction;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.GameMap;
import game.actions.AttackAction;
import game.attributes.Ability;
import game.attributes.Status;
import game.behaviours.FollowBehaviour;
import game.behaviours.StompBehaviour;
import game.behaviours.WanderBehaviour;

import java.util.HashMap;
import java.util.Map;

/**
 * Class representing the Furnace Golem a powerful enemy entity that can wander around the map,
 * follow and stomp hostile actors. The Furnace Golem is resistant to fire attacks and has a large pool of hit points.
 * The Golem's behaviour is dynamic, allowing it to adapt to the presence of enemies by switching from wandering
 * to attacking or following its target.
 * For now, it can only wander around the map.
 * @author Adrian Kristanto
 * Modified by: Gurgobind Singh
 */
public class FurnaceGolem extends Actor
{
    /**
     * A map holding the behaviours for the Furnace Golem.
     * The key is an integer priority, where lower numbers have higher priority.
     */
    private Map<Integer, Behaviour> behaviours = new HashMap<>();

    /**
     * Constructor.
     *
     * Initializes the Furnace Golem with a name, display character, and hit points.
     * The Golem starts with the FIRE_RESISTANT ability and a default behaviour of wandering the map.
     */
    public FurnaceGolem()
    {
        super("Furnace Golem", 'A', 1000);
        this.addCapability(Ability.FIRE_RESISTANT);
        this.behaviours.put(999, new WanderBehaviour());
    }

    /**
     * Determines the action to be performed by the Furnace Golem on its turn.
     *
     * The Golem cycles through its list of behaviours in priority order, and enacts the first valid behaviour it finds.
     * If no valid action is found, the Golem does nothing for that turn.
     *
     * @param actions the list of possible actions
     * @param lastAction the last action performed
     * @param map the current GameMap
     * @param display the Display used to output messages
     * @return the Action to be performed, or DoNothingAction if no behaviour can be enacted
     */
    @Override
    public Action playTurn(ActionList actions, Action lastAction, GameMap map, Display display)
    {
        for (Behaviour behaviour : behaviours.values())
        {
            Action action = behaviour.getAction(this, map);
            if(action != null)
                return action;
        }
        return new DoNothingAction();
    }

    /**
     * Returns the list of actions that other actors can perform on this Golem.
     *
     * If the other actor has the capability of being hostile to enemies, the Golem will add a follow and stomp
     * behaviour to follow and attack the enemy. It also allows other actors to attack the Golem directly.
     *
     * @param otherActor the actor interacting with the Golem
     * @param direction the direction of the other actor relative to the Golem
     * @param map the current GameMap
     * @return a list of allowable actions for the other actor
     */
    @Override
    public ActionList allowableActions(Actor otherActor, String direction, GameMap map)
    {
        ActionList actions = new ActionList();
        if (otherActor.hasCapability(Status.HOSTILE_TO_ENEMY))
        {
            actions.add(new AttackAction(this, direction));

            this.behaviours.put(997, new StompBehaviour(otherActor));
            this.behaviours.put(998, new FollowBehaviour(otherActor));
        }
        return actions;
    }
}

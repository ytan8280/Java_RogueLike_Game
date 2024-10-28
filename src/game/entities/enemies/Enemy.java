package game.entities.enemies;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actions.DoNothingAction;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.GameMap;
import game.attributes.Status;
import game.actions.AttackAction;

import java.util.Map;
import java.util.TreeMap;

/**
 * Abstract class representing a generic enemy in the game.
 * All enemies share common attributes such as behaviours and capabilities.
 * Concrete enemy types should extend this class and add their specific behaviours.
 * Extends Actor class.
 *
 * @author: Gurgobind Singh
 */
public abstract class Enemy extends Actor
{
    private final int coinsDropped;

    /**
     * A map holding the behaviours for the enemy.
     * The key is an integer priority, where lower numbers have higher priority.
     */
    protected Map<Integer, Behaviour> behaviours = new TreeMap<>();

    /**
     * Constructor for Enemy.
     *
     * @param name the name of the enemy
     * @param displayChar the character to represent the enemy on the map
     * @param hitPoints the starting hit points of the enemy
     * @param coinsDropped the number of coins the enemy drops when killed
     */
    public Enemy(String name, char displayChar, int hitPoints, int coinsDropped) {
        super(name, displayChar, hitPoints);
        this.coinsDropped = coinsDropped;
    }

    /**
     * Determines the action to be performed by the enemy on its turn.
     * Cycles through its list of behaviours in priority order, and enacts the first valid behaviour it finds.
     * If no valid action is found, the enemy does nothing for that turn.
     *
     * @param actions the list of possible actions
     * @param lastAction the last action performed
     * @param map the current GameMap
     * @param display the Display used to output messages
     * @return the Action to be performed, or DoNothingAction if no behaviour can be enacted
     */
    @Override
    public Action playTurn(ActionList actions, Action lastAction, GameMap map, Display display) {
        for (Behaviour behaviour : behaviours.values()) {
            Action action = behaviour.getAction(this, map);
            if (action != null)
                return action;
        }
        return new DoNothingAction();
    }

    /**
     * Returns the list of actions that other actors can perform on this enemy.
     *
     * If the other actor has the capability of being hostile to enemies, it can attack the enemy.
     *
     * @param otherActor the actor interacting with the enemy
     * @param direction the direction of the other actor relative to the enemy
     * @param map the current GameMap
     * @return a list of allowable actions for the other actor
     */
    @Override
    public ActionList allowableActions(Actor otherActor, String direction, GameMap map) {
        ActionList actions = new ActionList();
        if (otherActor.hasCapability(Status.HOSTILE_TO_ENEMY)) {
            actions.add(new AttackAction(this, direction));
        }
        return actions;
    }

    /**
     * Method that is executed when the enemy is killed by another actor.
     * Gives the perpetrator the amount of coins specified by the coinsDropped attribute.
     *
     * @param actor the perpetrator
     * @param map   where the actor fell unconscious
     * @return a string describing what happened when the actor is unconscious
     */
    @Override
    public String unconscious(Actor actor, GameMap map) {
        String result = super.unconscious(actor, map);
        actor.addBalance(coinsDropped);
        return result + ". " + this + " dropped " + coinsDropped + " coins";
    }

    /**
     * Adds a behaviour with a given priority to the enemy.
     *
     * @param priority the priority of the behaviour (lower number means higher priority)
     * @param behaviour the behaviour to be added
     */
    public void addBehaviour(int priority, Behaviour behaviour) {
        behaviours.put(priority, behaviour);
    }
}

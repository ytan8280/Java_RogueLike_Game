package game.powers;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;

import java.util.ArrayList;
import java.util.Random;

/**
 * The Wind class represents a divine power associated with wind.
 * This power allows an actor to displace a target, moving them to a random adjacent location.
 * It can transition to either the Frost or Lightning power.
 *
 * @author: Gurgobind Singh
 */
public class Wind implements DivinePower {
    /**
     * Random number generator used for determining next power and selecting movement options.
     */
    private final Random RANDOM = new Random();

    /**
     * A constant representing the boundary for random number generation (used for probability-based decisions).
     */
    private static final int BOUNDARY = 100;

    /**
     * The chance (in percentage) for the next power transition to be Frost.
     */
    private static final int FROST_CHANCE = 30;

    /**
     * Applies the Wind special attack, which displaces the target by moving them to a random adjacent location.
     *
     * @param actor the actor using the Wind power
     * @param target the target actor being moved by the power
     * @param map the current game map, which is used to find adjacent locations for the target
     * @return a description of the special attack's outcome, indicating the wind's effect
     */
    @Override
    public String applySpecialAttack(Actor actor, Actor target, GameMap map) {
        Location currentLocation = map.locationOf(actor);
        ArrayList<Action> moveActions = new ArrayList<>();

        // Check all adjacent locations and add valid movement actions for the target
        for (Exit exit : currentLocation.getExits()) {
            Location destination = exit.getDestination();
            if (destination.canActorEnter(target)) {
                moveActions.add(destination.getMoveAction(target, destination.toString(), exit.getHotKey()));
            }
        }

        // Randomly select a movement action and execute it if available
        if (!moveActions.isEmpty()) {
            Action moveAction = moveActions.get(RANDOM.nextInt(moveActions.size()));
            moveAction.execute(target, map);
        }

        return "The winds howl and rage, lifting you like a leaf in the storm.";
    }

    /**
     * Retrieves the name of the divine power, "Wind".
     *
     * @return the name of the divine power
     */
    @Override
    public String getName() {
        return "Wind";
    }

    /**
     * Transitions to the next divine power based on a random chance.
     * There is a 30% chance to switch to the Frost power, otherwise, it switches to the Lightning power.
     *
     * @param display the display used to notify the player of the power change
     * @param actor the actor transitioning to the next power
     * @return the next divine power, which could be Frost or Lightning
     */
    @Override
    public DivinePower nextPower(Display display, Actor actor) {
        DivinePower nextPower;
        if (RANDOM.nextInt(BOUNDARY) < FROST_CHANCE) {
            nextPower = new Frost();
        } else {
            nextPower = new Lightning();
        }

        display.println(nextPower.toString());
        return nextPower;
    }

    /**
     * Returns a description of the Wind power, highlighting its chaotic and untamed nature.
     *
     * @return a string representation of the Wind power
     */
    @Override
    public String toString() {
        return "The winds howl like a forgotten storm, swirling with untamed power. The sky shifts, and the tempest awakens.";
    }

}

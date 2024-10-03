package game.weapons.weaponArt;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;

import java.util.ArrayList;
import java.util.Random;

/**
 * The Quickstep class represents a weapon art that allows
 * the attacker to move to a random adjacent location after an attack.
 *
 * Upon execution, the attacker moves to a valid adjacent location on the map.
 * If no valid locations are available, no movement is made.
 *
 * @author: Bryan Ong
 *
 */
public class Quickstep implements WeaponArt {

    /**
     * A random number generator used to select a random adjacent location.
     */
    private final Random random = new Random();

    /**
     * Executes the Quickstep weapon art.
     *
     * After the attacker successfully attacks the target, the attacker will attempt
     * to move to a random adjacent location on the map.
     * If there are no valid adjacent locations, no movement is made.
     *
     * @param attacker the actor performing the attack and the Quickstep
     * @param target the actor being attacked
     * @param map the current game map, where both the attacker and target are located
     * @return a string describing the result of the Quickstep action, such as whether
     * the attacker successfully escaped or failed to move
     */
    @Override
    public String execute(Actor attacker, Actor target, GameMap map) {
        // Get the current location of the attacker on the map
        Location currentLocation = map.locationOf(attacker);

        ArrayList<Action> moveActions = new ArrayList<>();


        // Get all valid exits and check if the actor can move to those locations
        for (Exit exit : currentLocation.getExits()) {
            Location destination = exit.getDestination();
            if (destination.canActorEnter(attacker)) {
                // Add the move action for each valid adjacent location
                moveActions.add(destination.getMoveAction(attacker, destination.toString() , exit.getHotKey()));
            }
        }

        if (!moveActions.isEmpty()) {
            // Select a random valid move action and execute it
            Action moveAction = moveActions.get(random.nextInt(moveActions.size()));
            moveAction.execute(attacker, map);
            Location space = map.locationOf(attacker);
            return (attacker + " escapes to " + space);
        }
        return attacker + " fails to escape";
    }
}

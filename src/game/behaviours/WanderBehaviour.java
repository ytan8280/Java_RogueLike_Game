package game.behaviours;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;

import java.util.ArrayList;
import java.util.Random;

/**
 * WanderBehaviour is a behaviour that allows an Actor to randomly wander to adjacent locations on the map.
 * The actor will move to any valid adjacent location that it can enter, chosen randomly from the available options.
 * If no movement is possible, no action will be returned.
 * This behaviour is typically used for non-player characters or creatures that move around the map
 * without a specific goal, providing unpredictability and natural movement patterns.
 * Created by:
 * @author Riordan D. Alfredo
 * Modified by: Gurgobind Singh
 *
 */
public class WanderBehaviour implements Behaviour {

    /**
     * Random number generator used to select a random valid move from the available options.
     */
    private final Random random = new Random();

    /**
     * Returns a MoveAction to wander to a random location, if possible.
     * If no movement is possible, returns null.
     *
     * @param actor the Actor enacting the behaviour
     * @param map the map that actor is currently on
     * @return an Action, or null if no MoveAction is possible
     */
    @Override
    public Action getAction(Actor actor, GameMap map) {
        ArrayList<Action> actions = new ArrayList<>();

        for (Exit exit : map.locationOf(actor).getExits()) {
            Location destination = exit.getDestination();
            if (destination.canActorEnter(actor)) {
                actions.add(exit.getDestination().getMoveAction(actor, "around", exit.getHotKey()));
            }
        }

        if (!actions.isEmpty()) {
            return actions.get(random.nextInt(actions.size()));
        }
        else {
            return null;
        }
    }
}


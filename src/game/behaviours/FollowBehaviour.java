package game.behaviours;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.MoveActorAction;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;

/**
 * FollowBehaviour represents a behaviour where an Actor follows a target Actor.
 * The following Actor will attempt to move closer to the target by selecting the move
 * that decreases the Manhattan distance between them.
 * @author Gurgobind Singh
 */
public class FollowBehaviour implements Behaviour
{
    /**
     * The target Actor that the following Actor will pursue.
     */
    private final Actor TARGET;

    /**
     * Constructor.
     * Initializes a FollowBehaviour with the specified target Actor.
     *
     * @param player the Actor to follow
     */
    public FollowBehaviour(Actor player)
    {
        this.TARGET = player;
    }

    /**
     * Determines the next action for the following Actor.
     * The actor will attempt to move to an adjacent location that brings it closer to the target Actor.
     * If no such location is available or if the target is not on the map, it returns null.
     *
     * @param actor the Actor enacting the behaviour
     * @param map the GameMap containing the actor and the target
     * @return a MoveActorAction to move closer to the target, or null if no move is possible
     */
    @Override
    public Action getAction(Actor actor, GameMap map)
    {
        Display display = new Display();

        if(!map.contains(TARGET) || !map.contains(actor))
            return null;

        Location here = map.locationOf(actor);
        Location there = map.locationOf(TARGET);

        int currentDistance = distance(here, there);
        for (Exit exit : here.getExits())
        {
            Location destination = exit.getDestination();
            if (destination.canActorEnter(actor))
            {
                int newDistance = distance(destination, there);
                if (newDistance < currentDistance) {
                    display.println(actor + " is following " + TARGET);
                    return new MoveActorAction(destination, exit.getName());
                }
            }
        }

        return null;
    }

    /**
     * Compute the Manhattan distance between two locations.
     * The Manhattan distance is the number of steps required to move from one location to another
     * if movement is restricted to the four cardinal directions (up, down, left, right).
     *
     * @param a the first location
     * @param b the second location
     * @return the Manhattan distance between location a and location b
     */
    private int distance(Location a, Location b)
    {
        return Math.abs(a.x() - b.x()) + Math.abs(a.y() - b.y());
    }

}
